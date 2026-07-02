package org.example.server;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.example.collectionClasses.app.managers.DbManager;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.*;


public class AuthenticationManager {
    private static final Logger logger = LogManager.getLogger(AuthenticationManager.class);
    private final DbManager dbManager;
    public AuthenticationManager(DbManager dbManager) {
        this.dbManager = dbManager;
    }

    public String hashPassword(String password) {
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

    public boolean register(String login, String password) {
        String hashedPassword = hashPassword(password);
        String sql = "INSERT INTO users (login, password_md5) VALUES (?, ?)";
        try (Connection conn = dbManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, login);
            stmt.setString(2, hashedPassword);

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            if (e.getSQLState().equals("23505")) {
                System.out.println("Пользователь уже существует");
            }
            return false;
        }
    }

    public boolean authenticate(String login, String passwordHash) {
        String sql = "SELECT password_md5 FROM users WHERE login = ?";

        try (Connection conn = dbManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, login);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    String storedHash = rs.getString("password_md5");
                    return storedHash.equals(passwordHash);
                }
            }
            return false;

        } catch (SQLException e) {
            System.out.println("Ошибка аутентификации: " + e.getMessage());
            return false;
        }
    }

    public Integer getUserId(String login) {
        String sql = "SELECT id FROM users WHERE login = ?";

        try (Connection conn = dbManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, login);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("id");
                }
            }
            return null;

        } catch (SQLException e) {
            System.out.println("Ошибка получения ID пользователя: " + e.getMessage());
            return null;
        }
    }

}