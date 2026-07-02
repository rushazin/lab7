package org.example.server;

<<<<<<< HEAD
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Scanner;
import java.util.function.Consumer;

/**
 * Класс прослушивания команд с консоли сервера
 * получает метод handleServerCommand в котором прописаны команды и их реализация
 */
public class ConsoleListener implements Runnable {
    private static final Logger logger = LogManager.getLogger(ConsoleListener.class);
    private final Consumer<String> commandHandler;

    public ConsoleListener(Consumer<String> commandHandler) {
        this.commandHandler = commandHandler;
    }

    @Override
    public void run() {
        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                if (scanner.hasNextLine()) {
                    String input = scanner.nextLine().trim();
                    logger.info("Получена серверная команда: {}", input);
                    commandHandler.accept(input);
                }
            }
        } catch (Exception e) {
            logger.error("Ошибка в потоке чтения консоли: {}", e.getMessage());
        }
    }
}
=======
public class ConsoleListener {
}
>>>>>>> be02c84d75bfe39fae5d05cae60c2a72262cf893
