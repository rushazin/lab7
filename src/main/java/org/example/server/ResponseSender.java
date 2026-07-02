package org.example.server;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.collectionClasses.app.managers.AppController;
import org.example.collectionClasses.app.managers.CommandRequest;
import org.example.collectionClasses.app.managers.CommandResult;

import java.io.*;
import java.nio.ByteBuffer;
import java.nio.channels.SocketChannel;

/**
 * Класс для отправки результата выполнения команды клиенту
 */
public class ResponseSender {
    private static final Logger logger = LogManager.getLogger(ResponseSender.class);

    public static void sendResponse(SocketChannel channel, CommandResult result) throws IOException {

        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        try (ObjectOutputStream oos = new ObjectOutputStream(bos)) {
            oos.writeObject(result);
            channel.write(ByteBuffer.wrap(bos.toByteArray()));
            logger.debug("Отправлен ответ клиенту: {}", result.getMessage());
        }
    }
}