package org.example.server;

<<<<<<< HEAD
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
=======
import java.io.IOException;
import java.io.Serializable;
import java.util.logging.Logger;

import java.io.Serializable;
import java.util.Collection;

import java.io.ObjectOutputStream;
import java.nio.channels.SocketChannel;

public class ResponseSender {
    private final SocketChannel clientChannel;

    public ResponseSender(SocketChannel clientChannel) {
        this.clientChannel = clientChannel;
    }

    public void sendResponse(Object response) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(clientChannel.socket().getOutputStream())) {
            oos.writeObject(response);
>>>>>>> be02c84d75bfe39fae5d05cae60c2a72262cf893
        }
    }
}