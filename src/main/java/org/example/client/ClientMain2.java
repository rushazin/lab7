package org.example.client;

<<<<<<< HEAD
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.client.ClientMain;
import org.example.collectionClasses.app.managers.CommandRequest;
import org.example.collectionClasses.app.managers.CommandResult;
import org.example.collectionClasses.app.managers.AppController;
import org.example.collectionClasses.models.Worker;

import java.io.*;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.SocketChannel;
import java.sql.SQLException;
import java.util.*;
import java.util.concurrent.*;

public class ClientMain2 {
    private static final String SERVER_HOST = "localhost";
    private static final int SERVER_PORT = 12345;
    private static final Logger logger = LogManager.getLogger(ClientMain.class);
    private static final int MAX_RETRIES = 3;
    private static final int RECONNECT_DELAY_SEC = 5;

    private static SocketChannel channel;
    private static boolean isRunning = true;
    private static final BlockingQueue<CommandRequest> commandQueue = new LinkedBlockingQueue<>();
    private static final ScheduledExecutorService executor = Executors.newScheduledThreadPool(2);

    public static void main(String[] args) throws IOException, SQLException {
        Scanner scanner = new Scanner(System.in);
        // установка соединения с сервером
        connectToServer();
        //старт обработчика серверных команд
        startCommandProcessingThread();
        //старт обработчика клиентских команд
        processUserCommands(scanner);

        shutdown();
        scanner.close();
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
            logger.info("\n" + result.getMessage());
            logger.info("> ");
        } catch (IOException e) {
            logger.error("Ошибка при выполнении команды '{}': {}", request.getCommandLine(), e.getMessage());
            commandQueue.add(request);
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

    private static void processUserCommands(Scanner scanner) throws IOException, SQLException {
        while (isRunning) {
            String inputLine = scanner.nextLine().trim();
            if ("help".equalsIgnoreCase(inputLine)) {
                AppController appController = new AppController();
                CommandRequest request = new CommandRequest(inputLine);
                CommandResult result = appController.processCommand(request);
                System.out.println(result.getMessage());
                continue;
            }
            if ("exit".equalsIgnoreCase(inputLine)) {
                isRunning = false;
                continue;
            }
            if ("save".equalsIgnoreCase(inputLine)) {
                logger.warn("Команда 'save' недоступна на клиенте");
                continue;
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
                    commandQueue.add(new CommandRequest("add_worker " + workerData));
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
                    CommandRequest updateRequest = new CommandRequest("update_id " + id);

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
            commandQueue.add(new CommandRequest(inputLine));
        }

    }
}
=======
public class ClientMain2 {
}
>>>>>>> be02c84d75bfe39fae5d05cae60c2a72262cf893
