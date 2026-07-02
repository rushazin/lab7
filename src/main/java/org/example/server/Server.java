package org.example.server;

<<<<<<< HEAD
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.collectionClasses.app.managers.AppController;
import org.example.collectionClasses.app.managers.CommandRequest;
import org.example.collectionClasses.app.managers.DbManager;
import org.example.server.AuthenticationManager;
import org.example.server.ConnectionHandler;
import org.example.server.ConsoleListener;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.*;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Iterator;
import java.util.Set;

/**
 * Головной класс нашего сервера
 * Запускает: одно-поточный неблокирующий TCP сервер
 *            модуль приема подключений
 *            модуль прослушивания серверных команд и их выполнение
 */
public class Server {
    private static final Logger logger = LogManager.getLogger(Server.class);
    private final int port;
    private final AppController appController;
    private final org.example.server.ConnectionHandler connectionHandler;
    private ServerSocketChannel serverSocketChannel;
    private boolean isRunning;

    public Server(int port) throws SQLException {
        this.port = port;
        this.isRunning = true;

        DbManager dbManager = new DbManager(
                "jdbc:postgresql://localhost:5432/postgres",
                "postgres",
                "12345"
        );
        try (Connection conn = dbManager.getConnection()) {
            logger.info("Подключение к БД успешно.");
        } catch (SQLException e) {
           System.out.println("Ошибка подключения: " + e.getMessage());
        }
        org.example.server.AuthenticationManager authManager = new AuthenticationManager(dbManager);
        this.connectionHandler = new ConnectionHandler(authManager, dbManager);
        this.appController = new AppController();
    }
    public void start() {
        try {
            logger.info("Начало работы сервера...");
            //initializeApplication();
            setupNetwork();
        } catch (Exception e) {
            logger.error("Фатальная ошибка сервера: ", e);
            System.exit(1);
        }
    }
    private void setupNetwork() throws IOException {
        logger.info("Настройка соединения...");
        // Создаем неблокирующий серверный канал
        serverSocketChannel = ServerSocketChannel.open();
        // Неблокирующий режим
        serverSocketChannel.configureBlocking(false);
        // Привязываем к порту
        serverSocketChannel.bind(new InetSocketAddress(port));
        logger.info("Сервер запущен на порту {}", port);
        System.out.println("Вы можете ввести команду (список команд вы можете посмотреть, написав help)\n");
        System.out.println("> ");
        runServerLoop();
    }

    private void runServerLoop() throws IOException {
        Selector selector = Selector.open();
        serverSocketChannel.register(selector, SelectionKey.OP_ACCEPT);

        // Запуск консольного обработчика в отдельном потоке
        new Thread(new ConsoleListener(this::handleServerCommand)).start();

        while (isRunning) {
            try {
                // Ожидание событий с таймаутом 500мс
                int readyChannels = selector.select(500);
                if (readyChannels == 0) {
                    continue;
                }
                // Обработка готовых каналов
                processReadyChannels(selector);
            } catch (IOException e) {
                logger.error("Ошибка в основном цикле: {}", e.getMessage());
                if (!isRunning) {
                    break; // Запланированное завершение работы
                }
                // При неожиданной ошибке - пауза перед повторной попыткой
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }

        gracefulShutdown(selector);
    }

    private void processReadyChannels(Selector selector) throws IOException {
        Set<SelectionKey> readyKeys = selector.selectedKeys();
        Iterator<SelectionKey> keyIterator = readyKeys.iterator();

        while (keyIterator.hasNext()) {
            SelectionKey key = keyIterator.next();
            keyIterator.remove();
            if (!key.isValid()) {
                continue;
            }
            try {
                if (key.isAcceptable()) {
                    acceptNewConnection(key, selector);
                } else if (key.isReadable()) {
                    processClientRequest(key);
                }
            } catch (IOException e) {
                logger.warn("Ошибка обработки соединения: {}", e.getMessage());
                cancelKey(key);
            }
        }
    }

    private void acceptNewConnection(SelectionKey key, Selector selector) throws IOException {
        ServerSocketChannel serverChannel = (ServerSocketChannel) key.channel();
        SocketChannel clientChannel = serverChannel.accept();
        clientChannel.configureBlocking(false);
        clientChannel.register(selector, SelectionKey.OP_READ);
        logger.info("Принято новое подключение: {}", clientChannel.getRemoteAddress());
    }

    private void processClientRequest(SelectionKey key) throws IOException {
        SocketChannel clientChannel = (SocketChannel) key.channel();
        if (!clientChannel.isOpen()) {
            cancelKey(key);
            return;
        }

        ByteBuffer buffer = ByteBuffer.allocate(4096);
        int bytesRead;

        try {
            bytesRead = clientChannel.read(buffer);
        } catch (IOException e) {
            throw new IOException("Ошибка чтения данных", e);
        }

        if (bytesRead == -1) {
            throw new IOException("Клиент закрыл соединение");
        }

        // Обработка полученных данных
        byte[] requestData = new byte[bytesRead];
        buffer.flip();
        buffer.get(requestData);

        // Передача данных обработчику
        connectionHandler.handle(clientChannel, appController, requestData);
    }

    private void cancelKey(SelectionKey key) {
        try {
            if (key != null) {
                key.cancel();
                Channel channel = key.channel();
                if (channel != null && channel instanceof SocketChannel && channel.isOpen()) {
                    ((SocketChannel) channel).close();
                    logger.debug("Соединение закрыто");
                }
            }
        } catch (IOException e) {
            logger.warn("Ошибка при закрытии соединения: {}", e.getMessage());
        }
    }

    private void cleanupResources(Selector selector) throws IOException {
        try {
            if (selector != null && selector.isOpen()) {
                selector.close();
            }
            if (serverSocketChannel != null && serverSocketChannel.isOpen()) {
                serverSocketChannel.close();
            }
        } catch (IOException e) {
            logger.error("Ошибка при освобождении ресурсов: {}", e.getMessage());
            throw e;
        }
    }

    private void gracefulShutdown(Selector selector) {
        try {
            logger.info("Начинаем завершение работы сервера...");

            // 1. Устанавливаем флаг остановки
            isRunning = false;

            // 2. Закрываем все активные подключения
            if (selector != null && selector.isOpen()) {
                for (SelectionKey key : selector.keys()) {
                    if (key.channel() instanceof SocketChannel) {
                        SocketChannel clientChannel = (SocketChannel) key.channel();
                        closeClientConnection(clientChannel);
                    }
                }
            }

            // 3. Закрываем ресурсы
            cleanupResources(selector);

            logger.info("Сервер успешно остановлен");
        } catch (IOException e) {
            logger.error("Ошибка при завершении работы: {}", e.getMessage());
        } finally {
            System.exit(0);
        }
    }
    private void closeClientConnection(SocketChannel clientChannel) {
        try {
            if (clientChannel != null && clientChannel.isOpen()) {
                clientChannel.close();
                logger.info("Клиентское соединение закрыто: {}", clientChannel.getRemoteAddress());
            }
        } catch (IOException e) {
            logger.warn("Ошибка при закрытии клиентского соединения: {}", e.getMessage());
        }
    }

    private void handleServerCommand(String command) {
        switch (command.toLowerCase()) {
            case "exit":
                isRunning = false;
                logger.info("Инициировано завершение работы сервера");
                break;

            case "help":
                logger.info("""
                       
                        help - вывод доступных команд для сервера
                        exit - принудительное завершение работы сервера с сохранением
                        sort - сортировка коллекции по имени
                        ...продолжение следует...
                       """);
                break;

            case "sort":
                logger.info("Сортировка коллекции...");
                appController.processCommand(new CommandRequest("sort"));
                break;

            default:
                logger.warn("Неизвестная серверная команда: {}", command);
                System.out.println("> Неизвестная команда. Доступно: exit, help, sort");
        }
    }
}
=======
public class Server {
}
>>>>>>> be02c84d75bfe39fae5d05cae60c2a72262cf893
