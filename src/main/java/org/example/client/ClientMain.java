package org.example.client;

<<<<<<< HEAD
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.collectionClasses.app.managers.CommandRequest;
import org.example.collectionClasses.app.managers.CommandResult;
import org.example.collectionClasses.app.managers.AppController;
import org.example.collectionClasses.models.Worker;
=======
import org.example.collectionClasses.commands.*;
import org.example.collectionClasses.models.*;
import org.example.collectionClasses.models.enums.OrganizationType;
import org.example.collectionClasses.models.enums.Status;
>>>>>>> be02c84d75bfe39fae5d05cae60c2a72262cf893

import java.io.*;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.SocketChannel;
<<<<<<< HEAD
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.SQLException;
import java.util.*;
import java.util.concurrent.*;
=======
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Date;
import java.util.Scanner;
>>>>>>> be02c84d75bfe39fae5d05cae60c2a72262cf893

public class ClientMain {
    private static final String SERVER_HOST = "localhost";
    private static final int SERVER_PORT = 12345;
<<<<<<< HEAD
    private static final Logger logger = LogManager.getLogger(ClientMain.class);
    private static final int MAX_RETRIES = 3;
    private static final int RECONNECT_DELAY_SEC = 5;

    private static boolean isAuthenticated = false;
    private static String currentUsername = null;
    private static String currentPasswordHash = null;

    private static SocketChannel channel;
    private static boolean isRunning = true;
    private static final BlockingQueue<CommandRequest> commandQueue = new LinkedBlockingQueue<>();
    private static final ScheduledExecutorService executor = Executors.newScheduledThreadPool(2);

    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);
        // установка соединения с сервером
        connectToServer();
        logger.info("Здравствуйте, без аутентификации вам доступны команды register, login и exit");
        //старт обработчика серверных команд
        startCommandProcessingThread();
        //старт обработчика клиентских команд
        processUserCommands(scanner);

        shutdown();
        scanner.close();
    }

    // Метод для хеширования пароля MD5
    private static String hashPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] hash = md.digest(password.getBytes());
            StringBuilder hexString = new StringBuilder();
            for (byte b : hash) {
                hexString.append(String.format("%02x", b));
            }
            return hexString.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("MD5 algorithm not found", e);
        }
    }

    private static void startCommandProcessingThread() {
        executor.submit(() -> {
            while (isRunning) {
                try {
                    CommandRequest request = commandQueue.take();
                    processCommand(request);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    logger.warn("Поток обработки команд прерван");
                }
            }
        });
    }
    private static String serializeWorker(Worker worker) throws IOException {
        try (ByteArrayOutputStream bos = new ByteArrayOutputStream();
             ObjectOutputStream oos = new ObjectOutputStream(bos)) {
            oos.writeObject(worker);
            return Base64.getEncoder().encodeToString(bos.toByteArray());
        }
    }
    private static void processCommand(CommandRequest request) {
        if (channel == null || !channel.isConnected()) {
            logger.warn("Нет соединения. Команда '{}' будет отправлена после подключения", request.getCommandLine());
            commandQueue.add(request);
            connectToServer();
            return;
        }
        try {
            sendCommand(request);
            CommandResult result = receiveResponse();

            // Обработка ответов от команд аутентификации
            if (request.getCommandLine().startsWith("register") || request.getCommandLine().startsWith("login")) {
                if (!isAuthenticated){
                    logger.info("Вы уже авторизованы, для выхода воспользуйтесь командой logout");
                }
                if (result.isSuccess()) {
                    isAuthenticated = true;
                    // Сохраняем учетные данные для будущих команд
                    String[] parts = request.getCommandLine().split(" ");
                    if (parts.length >= 3) {
                        currentUsername = parts[1];
                        currentPasswordHash = hashPassword(parts[2]);
                    }
                    logger.info("Аутентификация успешна! Теперь доступны все команды.");
                } else {
                    logger.info("Ошибка аутентификации: {}", result.getMessage());
                }
            }
            logger.info("\n" + result.getMessage());
            logger.info("> ");
        } catch (IOException e) {
            logger.error("Ошибка при выполнении команды '{}': {}", request.getCommandLine(), e.getMessage());
            logger.info("попробуйте снова!");
            //commandQueue.add(request);
            connectToServer();
        }
    }
    private static void connectToServer() {
        int attempt = 0;
        while (attempt < MAX_RETRIES && isRunning) {
            attempt++;
            try {
                closeChannel();
                channel = SocketChannel.open();
                channel.configureBlocking(true);
                channel.connect(new InetSocketAddress(SERVER_HOST, SERVER_PORT));
                logger.info("Успешно подключено к серверу");
                return;
            } catch (IOException e) {
                logger.warn("Попытка подключения {}/{} не удалась: {}", attempt, MAX_RETRIES, e.getMessage());
                if (attempt < MAX_RETRIES) {
                    try {
                        TimeUnit.SECONDS.sleep(RECONNECT_DELAY_SEC);
                    } catch (InterruptedException ie) {
                        Thread.currentThread().interrupt();
                        logger.warn("Поток прерван во время ожидания переподключения");
                    }
                }
            }
        }
        logger.error("Не удалось подключиться после {} попыток", MAX_RETRIES);
    }
    private static void sendCommand(CommandRequest request) throws IOException {
        try (ByteArrayOutputStream bos = new ByteArrayOutputStream();
             ObjectOutputStream oos = new ObjectOutputStream(bos)) {
            oos.writeObject(request);
            channel.write(ByteBuffer.wrap(bos.toByteArray()));
            logger.debug("Команда '{}' отправлена на сервер", request.getCommandLine());
        }
    }

    private static CommandResult receiveResponse() throws IOException {
        ByteBuffer buffer = ByteBuffer.allocate(4096);
        channel.read(buffer);

        try (ObjectInputStream ois = new ObjectInputStream(
                new ByteArrayInputStream(buffer.array()))) {
            CommandResult result = (CommandResult) ois.readObject();
            logger.debug("Получен ответ от сервера: {}", result.getMessage());
            return result;
        } catch (ClassNotFoundException e) {
            throw new IOException("Неизвестный тип ответа", e);
        }
    }

    private static void closeChannel() {
        try {
            if (channel != null && channel.isOpen()) {
                channel.close();
                logger.debug("Соединение с сервером закрыто");
            }
        } catch (IOException e) {
            logger.warn("Ошибка при закрытии соединения: {}", e.getMessage());
        }
    }

    private static void shutdown() {
        executor.shutdownNow();
        closeChannel();
        logger.info("Клиент завершил работу");
    }

    private static void processUserCommands(Scanner scanner) throws IOException {
        while (isRunning) {
            String inputLine = scanner.nextLine().trim();
            if ("exit".equalsIgnoreCase(inputLine)) {
                isRunning = false;
                continue;
            }
            if ("save".equalsIgnoreCase(inputLine)) {
                logger.warn("Команда 'save' недоступна на клиенте");
                continue;
            }
            if (inputLine.startsWith("register ") || inputLine.startsWith("login ")) {
                commandQueue.add(new CommandRequest(inputLine));
                continue;
            }
            if(!isAuthenticated){
                System.out.println("""
                    Требуется аутентификация!
                    Используйте:
                    - register <username> <password>
                    - login <username> <password>
                    - exit
                    """);
            }
            // Обработка команды logout
            if ("logout".equalsIgnoreCase(inputLine)) {

                isAuthenticated = false;
                currentUsername = null;
                currentPasswordHash = null;

                logger.info("Выход выполнен. Требуется повторная аутентификация.");
            }
            if ("add".equalsIgnoreCase(inputLine)) {
                // 1. Создаем временного работника
                AppController appController = new AppController();
                CommandRequest createRequest = new CommandRequest("add");
                CommandResult createResult = appController.processCommand(createRequest);
                    if (createResult.isSuccess() && createResult.hasData() && createResult.getData() instanceof Worker) {
                        Worker worker = (Worker) createResult.getData();
                        System.out.println("Создан работник: " + worker.getName());

                        // 2. Сериализуем Worker в строку (JSON или base64)
                        String workerData = serializeWorker(worker);

                        // 3. Отправляем как обычную команду
                        commandQueue.add(new CommandRequest("add_worker " + workerData, currentUsername, currentPasswordHash));
                    } else {
                        System.out.println("Ошибка создания: " + createResult.getMessage());
                    }
                    continue;
                }
            if ("update_id".equalsIgnoreCase(inputLine.split(" ")[0])) {
                    try {
                        String[] parts = inputLine.split(" ", 2);
                        if (parts.length < 2) {
                            System.out.println("Не указан ID работника для обновления");
                            continue;
                        }
                        int id = Integer.parseInt(parts[1]);

                        // Создаем запрос с командой и ID
                        CommandRequest updateRequest = new CommandRequest("update_id " + id,  currentUsername, currentPasswordHash);
                        // Передаем запрос в контроллер
                        AppController appController = new AppController();
                        CommandResult result = appController.processCommand(updateRequest);

                        if (!result.isSuccess()) {
                            System.out.println("Ошибка обновления работника: " + result.getMessage());
                        }
                        continue;

                    } catch (NumberFormatException e) {
                        System.out.println("Неверный формат ID");
                        continue;
                    }
                }
            commandQueue.add(new CommandRequest(inputLine, currentUsername, currentPasswordHash));
        }
=======
    private SocketChannel socketChannel;

    public static void main(String[] args) {
        ClientMain client = new ClientMain();
        client.start();
    }

    public void start() {
        try (Scanner scanner = new Scanner(System.in)) {
            connectToServer();
            System.out.println("Connected to server. Type commands or 'exit' to quit");

            while (true) {
                System.out.print("> ");
                String input = scanner.nextLine().trim();

                if (input.equalsIgnoreCase("exit")) {
                    break;
                }

                try {
                    String response = sendCommandAndGetResponse(input);
                    System.out.println("Server response:\n" + response);
                } catch (IOException e) {
                    System.err.println("Connection error: " + e.getMessage());
                    reconnect();
                }
            }
        } catch (Exception e) {
            System.err.println("Client error: " + e.getMessage());
        } finally {
            disconnect();
        }
    }

    private void connectToServer() throws IOException {
        socketChannel = SocketChannel.open();
        socketChannel.configureBlocking(true);
        socketChannel.connect(new InetSocketAddress(SERVER_HOST, SERVER_PORT));
    }

    private void reconnect() {
        disconnect();
        try {
            connectToServer();
            System.out.println("Reconnected to server");
        } catch (IOException e) {
            System.err.println("Failed to reconnect: " + e.getMessage());
        }
    }

    private void disconnect() {
        try {
            if (socketChannel != null && socketChannel.isConnected()) {
                socketChannel.close();
            }
        } catch (IOException e) {
            System.err.println("Error while disconnecting: " + e.getMessage());
        }
    }

    private String sendCommandAndGetResponse(String command) throws IOException {
        // Отправка команды
        ByteBuffer buffer = ByteBuffer.wrap((command + "\n").getBytes());
        socketChannel.write(buffer);

        // Получение ответа
        ByteBuffer responseBuffer = ByteBuffer.allocate(8192);
        int bytesRead = socketChannel.read(responseBuffer);

        if (bytesRead == -1) {
            throw new IOException("Connection closed by server");
        }

        return new String(responseBuffer.array(), 0, bytesRead).trim();
>>>>>>> be02c84d75bfe39fae5d05cae60c2a72262cf893
    }
}