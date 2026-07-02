package org.example.collectionClasses.app.managers;

import org.example.collectionClasses.models.Worker;

import java.sql.*;
import java.util.Stack;

/**
 * Handles reading and writing Worker data from DB
 */
public class DbLoad {
    private final DbManager dbManager;
    private Stack<Worker> currentStack;
    public DbLoad(DbManager dbManager) {
        this.dbManager = dbManager;
        this.currentStack = new Stack<>();
        this.currentStack = load();
    }

    /**
     * Загружает Workers из БД в Stack
     */
    public Stack<Worker> load() {
        Stack<Worker> stack = new Stack<>();

        String sql = """
    SELECT 
        w.id, 
        w.name, 
        c.x, 
        c.y,
        w.creation_date,
        w.salary,
        w.start_date,
        w.end_date,
        w.status,
        o.annual_turnover,
        o.type,
        l.x as loc_x, 
        l.y as loc_y, 
        l.z as loc_z,
        l.name as loc_name,
        a.street
    FROM worker w
    JOIN coordinates c ON w.coordinates_id = c.id
    JOIN organization o ON w.organization_id = o.id
    JOIN address a ON o.official_address_id = a.id
    JOIN location l ON a.town_id = l.id
    """;

        try (Connection conn = dbManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                try {
                    String[] data = new String[16];
                    int index = 0;

                    data[index++] = String.valueOf(rs.getInt("id"));
                    data[index++] = rs.getString("name");
                    data[index++] = String.valueOf(rs.getInt("x"));
                    data[index++] = String.valueOf(rs.getDouble("y"));

                    // Преобразуем Timestamp в миллисекунды
                    Timestamp creationTs = rs.getTimestamp("creation_date");
                    data[index++] = String.valueOf(creationTs.getTime());

                    // salary может быть null
                    Long salary = rs.getLong("salary");
                    if (rs.wasNull()) {
                        data[index++] = "";
                    } else {
                        data[index++] = String.valueOf(salary);
                    }

                    // start_date в миллисекунды
                    Timestamp startTs = rs.getTimestamp("start_date");
                    data[index++] = String.valueOf(startTs.getTime());

                    // end_date может быть null
                    Timestamp endTs = rs.getTimestamp("end_date");
                    if (endTs == null) {
                        data[index++] = "";
                    } else {
                        data[index++] = String.valueOf(endTs.getTime());
                    }

                    data[index++] = rs.getString("status");
                    data[index++] = String.valueOf(rs.getFloat("annual_turnover"));

                    // type может быть null
                    String orgType = rs.getString("type");
                    data[index++] = orgType != null ? orgType : "";

                    data[index++] = String.valueOf(rs.getLong("loc_x"));
                    data[index++] = String.valueOf(rs.getDouble("loc_y"));
                    data[index++] = String.valueOf(rs.getLong("loc_z"));

                    // loc_name может быть null
                    String locName = rs.getString("loc_name");
                    data[index++] = locName != null ? locName : "";

                    // street может быть null
                    String street = rs.getString("street");
                    data[index++] = street != null ? street : "";

                    Worker worker = Worker.fromDataArray(data);
                    stack.push(worker);

                } catch (Exception e) {
                    System.err.println("Ошибка создания Worker: " + e.getMessage());
                    e.printStackTrace();
                }
            }

        } catch (SQLException e) {
            System.err.println("Ошибка загрузки из БД: " + e.getMessage());
            e.printStackTrace();
        }

        return stack;
    }

    public boolean removeFromDatabase(long id) throws SQLException {
        String sql = "DELETE FROM worker WHERE id = ?";

        try (Connection conn = dbManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, id);
            int affectedRows = stmt.executeUpdate();
            return affectedRows > 0;
        }
    }
    public boolean removeLastFromDatabase() throws SQLException {
        // Находим и удаляем последнего работника в одном запросе
        String sql = "DELETE FROM worker WHERE id = (SELECT id FROM worker ORDER BY id DESC LIMIT 1)";

        try (Connection conn = dbManager.getConnection();
             Statement stmt = conn.createStatement()) {

            int affectedRows = stmt.executeUpdate(sql);
            return affectedRows > 0;
        }
    }
    public Long findLastIdInDatabase() throws SQLException {
        String sql = "SELECT id FROM worker ORDER BY id DESC LIMIT 1";

        try (Connection conn = dbManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            if (rs.next()) {
                return rs.getLong("id");
            }
            return null;
        }
    }
}
