package org.example.server;

<<<<<<< HEAD
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.server.Server;

/**
 * Главный класс сервера, задает порт, получает файл коллекции и запускает класс Server
 **/
public class ServerMain {
    public static final int PORT = 12345;
    private static final Logger logger = LogManager.getLogger(ServerMain.class);

    public static void main(String[] args) {
        try {
            logger.info("Запуск сервера...\n");
            org.example.server.Server server = new Server(PORT);

            //начало работы сервера
            server.start();
        } catch (Exception e) {
            logger.error("Ошибка при запуске сервера: ", e);
            System.exit(1);
        }
    }
=======
public class ServerMain {
>>>>>>> be02c84d75bfe39fae5d05cae60c2a72262cf893
}
