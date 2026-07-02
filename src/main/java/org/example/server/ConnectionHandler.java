package org.example.server;

<<<<<<< HEAD
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.collectionClasses.app.managers.AppController;
import org.example.collectionClasses.app.managers.CommandRequest;
import org.example.collectionClasses.app.managers.CommandResult;
import org.example.collectionClasses.app.managers.DbManager;
import org.example.server.AuthenticationManager;
import org.example.server.ResponseSender;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.nio.ByteBuffer;
import java.nio.channels.SocketChannel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Objects;

/**
* Центральный класс работы с данными от пользователя.
 * Получает необработанные данные rawData
 * Запускает: модуль чтения запроса (получает rawData, десериализует команду request и возвращает ее для выполнения)
 *            модуль обработки полученной команды (получает request, возвращает результат result)
 *            модуль отправки команды клиенту (получает result)
 * */
public class ConnectionHandler {
    private static final Logger logger = LogManager.getLogger(ConnectionHandler.class);
    private final org.example.server.AuthenticationManager authManager;
    private final DbManager dbManager;
    public ConnectionHandler(AuthenticationManager authManager, DbManager dbManager) {
        this.authManager = authManager;
        this.dbManager = dbManager;
    }
    public void handle(SocketChannel clientChannel, AppController appController, byte[] rawData) {
        try {
            //Десериализация CommandRequest
            CommandRequest request = deserializeRequest(rawData);
            logger.info("Получена команда: {}, от клиента {}", request.getCommandLine(), clientChannel.getRemoteAddress());

            // Проверяем аутентификацию для всех команд кроме register/login
            if (!isAuthCommand(request) && !authenticate(request)) {
                sendError(clientChannel, "Требуется аутентификация. Используйте register или login");
                return;
            }

            // Обработка команд аутентификации
            if (isAuthCommand(request)) {
                handleAuthCommand(clientChannel, request);
                return;
            }

            // Обработка команды
            CommandResult result;
            if (isModificationCommand(request)) {
                result = handleModificationCommand(request, appController);
            }
            else {
                result = appController.processCommand(request);
            }
            logger.info("Выполнена команда: {}, от клиента {}", request, clientChannel.getRemoteAddress());
            logger.debug("Результат: {}", result.getMessage());
            logger.info("> ");

            // Отправка результата
            org.example.server.ResponseSender.sendResponse(clientChannel, result);

        } catch (IOException e) {
            logger.error("Ошибка обработки: {}", e.getMessage());
            sendError(clientChannel, "Ошибка выполнения команды: " + e.getMessage());
        } catch (Exception e) {
            logger.error("Критическая ошибка: {}", e.getMessage());
            sendError(clientChannel, "Внутренняя ошибка сервера");
        }
    }
    private CommandRequest deserializeRequest(byte[] data) throws IOException {
        try (ObjectInputStream ois = new ObjectInputStream(new ByteArrayInputStream(data))) {
            return (CommandRequest) ois.readObject();
        } catch (ClassNotFoundException e) {
            throw new IOException("Некорректный формат запроса", e);
        }
    }

    private void sendError(SocketChannel channel, String error) {
        try {
            channel.write(ByteBuffer.wrap(("ERROR: " + error).getBytes()));
        } catch (IOException e) {
            logger.error("Не удалось отправить ошибку клиенту", e);
        }
    }
    // Аутентификация пользователя
    private boolean authenticate(CommandRequest request) {
        if (request.getUsername() == null || request.getPasswordHash() == null) {
            return false;
        }
        return authManager.authenticate(request.getUsername(), request.getPasswordHash());
    }
    private void handleAuthCommand(SocketChannel channel, CommandRequest request) throws IOException {
        String[] parts = request.getCommandLine().split(" ");
        if (parts.length < 3) {
            sendError(channel, "Неверный формат. Используйте: register username password или login username password");
            return;
        }

        String command = parts[0];
        String username = parts[1];
        String password = parts[2];
        String passwordHash = authManager.hashPassword(password);

        boolean success;
        String message;

        if ("register".equals(command)) {
            success = authManager.register(username, password);
            message = success ? "Регистрация успешна" : "Ошибка регистрации: пользователь уже существует";
        } else if ("login".equals(command)) {
            success = authManager.authenticate(username, passwordHash);
            message = success ? "Аутентификация успешна" : "Ошибка аутентификации: неверный логин или пароль";
        } else {
            success = false;
            message = "Неизвестная команда аутентификации";
        }

        CommandResult result = new CommandResult(message, success);
        ResponseSender.sendResponse(channel, result);
    }
    // Обработка команд модификации с проверкой прав доступа
    private CommandResult handleModificationCommand(CommandRequest request, AppController appController) {
        try {
            // Получаем ID пользователя
            Integer userId = authManager.getUserId(request.getUsername());
            if (userId == null) {
                return new CommandResult("Ошибка: пользователь не найден", false);
            }

            // Для команды add - всегда разрешаем (новый объект будет принадлежать пользователю)
            if (request.getCommandLine().toLowerCase().startsWith("add")) {
                return appController.processCommand(request);
            }

            // Для команды clear - проверяем все объекты
            if (request.getCommandLine().equalsIgnoreCase("clear")) {
                return handleClearCommand(userId, appController);
            }

            // Для команд update/remove - извлекаем ID и проверяем права
            String[] parts = request.getCommandLine().split(" ");
            if (parts.length < 2) {
                return new CommandResult("Не указан ID", false);
            }

            try {
                int objectId = Integer.parseInt(parts[1]);

                // Проверяем права доступа к объекту
                if (!checkOwnership(objectId, userId)) {
                    return new CommandResult("Недостаточно прав для модификации объекта ID: " + objectId, false);
                }

                // Если права есть - выполняем команду
                return appController.processCommand(request);

            } catch (NumberFormatException e) {
                return new CommandResult("Неверный формат ID", false);
            }

        } catch (Exception e) {
            logger.error("Ошибка проверки прав доступа: {}", e.getMessage());
            return new CommandResult("Ошибка проверки прав доступа", false);
        }
    }
    // Обработка команды clear с проверкой прав
    private CommandResult handleClearCommand(int userId, AppController appController) {
        try (Connection conn = dbManager.getConnection()) {
            // Получаем только ID работников, принадлежащих пользователю
            String sql = "SELECT id FROM worker WHERE owner_id = ?";
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setInt(1, userId);
                try (ResultSet rs = stmt.executeQuery()) {
                    StringBuilder resultMessage = new StringBuilder();
                    int deletedCount = 0;

                    while (rs.next()) {
                        int workerId = rs.getInt("id");
                        // Вызываем remove для каждого работника
                        CommandRequest removeRequest = new CommandRequest("remove_by_id " + workerId);
                        CommandResult removeResult = appController.processCommand(removeRequest);

                        if (removeResult.isSuccess()) {
                            deletedCount++;
                        } else {
                            resultMessage.append("Удалось удалить ID ").append(workerId).append(": ")
                                    .append(removeResult.getMessage()).append("\n");
                        }
                    }

                    if (deletedCount > 0) {
                        resultMessage.insert(0, "Удалено работников: " + deletedCount + "\n");
                    }

                    return new CommandResult(resultMessage.toString(), deletedCount > 0);
                }
            }
        } catch (SQLException e) {
            logger.error("Ошибка при clear: {}", e.getMessage());
            return new CommandResult("Ошибка при очистке коллекции", false);
        }
    }
    // Проверяем принадлежность объекта пользователю
    private boolean checkOwnership(int objectId, int userId) throws SQLException {
        try (Connection conn = dbManager.getConnection()) {
            String sql = "SELECT owner_id FROM worker WHERE id = ?";
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setInt(1, objectId);
                try (ResultSet rs = stmt.executeQuery()) {
                    if (rs.next()) {
                        int ownerId = rs.getInt("owner_id");
                        return ownerId == userId;
                    }
                    return false; // Объект не найден
                }
            }
        }
    }
    // Проверяем является ли команда аутентификационной
    private boolean isAuthCommand(CommandRequest request) {
        if (request.getCommandLine() == null) return false;
        String command = request.getCommandLine().toLowerCase();
        return command.startsWith("register") || command.startsWith("login");
    }
    // Проверяем является ли команда командой модификации
    private boolean isModificationCommand(CommandRequest request) {
        if (request.getCommandLine() == null) return false;
        String command = request.getCommandLine().toLowerCase();
        return command.startsWith("update_id") ||
                command.startsWith("remove_by_id") ||
                command.startsWith("clear");
        //+ execute
        //+ add
    }
}
=======

import java.io.IOException;


import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.channels.SocketChannel;

public class ConnectionHandler{

}
>>>>>>> be02c84d75bfe39fae5d05cae60c2a72262cf893
