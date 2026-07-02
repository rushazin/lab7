<<<<<<< HEAD
package org.example.collectionClasses.app.managers;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.collectionClasses.models.Worker;
import org.example.server.AuthenticationManager;

import java.sql.*;
=======
package org.example.managers;

import org.example.collectionClasses.models.Worker;

>>>>>>> be02c84d75bfe39fae5d05cae60c2a72262cf893
import java.time.ZonedDateTime;
import java.util.*;

/**
 * Manages the collection of Worker objects.
<<<<<<< HEAD
 */public class CollectionManager {
    private Stack<Worker> workerStack;
    private final ZonedDateTime initializationDate;
    private static final Logger logger = LogManager.getLogger(CollectionManager.class);
    private final DbManager dbManager = new DbManager(
            "jdbc:postgresql://localhost:5432/postgres",
                    "postgres",
                    "12345");
    private final DbLoad dbLoad = new DbLoad(dbManager);
    private  final AuthenticationManager authManager = new AuthenticationManager(dbManager);
=======
 */
public class CollectionManager {
    private final Stack<Worker> workerStack;
    private final ZonedDateTime initializationDate;
>>>>>>> be02c84d75bfe39fae5d05cae60c2a72262cf893

    public CollectionManager(Stack<Worker> loadedStack) {
        this.workerStack = loadedStack;
        this.initializationDate = ZonedDateTime.now();
<<<<<<< HEAD
        updateWorkerIdCounter();
    }
    private void updateWorkerIdCounter() {
        if (!workerStack.isEmpty()) {
            long maxId = workerStack.stream()
                    .mapToLong(Worker::getId)
                    .max()
                    .orElse(0);
            Worker.updateIdCounter(maxId);
        }
    }

    public void sort() {
        if (workerStack.isEmpty()) {
            return;
        }

        // Создаем временный список для сортировки
        List<Worker> tempList = new ArrayList<>(workerStack);

        // Сортируем по ID
        tempList.sort(Comparator.comparingLong(Worker::getId));

        // Очищаем и перезаполняем Stack
        workerStack.clear();
        workerStack.addAll(tempList);
    }
=======
    }

>>>>>>> be02c84d75bfe39fae5d05cae60c2a72262cf893
    public void addWorker(Worker worker) {
        workerStack.push(worker);
    }

    public Stack<Worker> getCollection() {
        return workerStack;
    }
<<<<<<< HEAD
    public void reloadCollectionFromDatabase() {
        this.workerStack = dbLoad.load();
    }
=======

>>>>>>> be02c84d75bfe39fae5d05cae60c2a72262cf893
    public String getInfo() {
        return "Collection type: " + workerStack.getClass().getName() + "\n" +
                "Initialization date: " + initializationDate + "\n" +
                "Number of elements: " + workerStack.size();
    }

<<<<<<< HEAD

=======
>>>>>>> be02c84d75bfe39fae5d05cae60c2a72262cf893
    public void clear() {
        workerStack.clear();
    }

    public String show() {
<<<<<<< HEAD

=======
        if (workerStack.isEmpty()) {
            return "The collection is empty.";
        }
>>>>>>> be02c84d75bfe39fae5d05cae60c2a72262cf893
        StringBuilder sb = new StringBuilder();
        for (Worker w : workerStack) {
            sb.append(w).append("\n");
        }
        return sb.toString();
    }

    public boolean removeById(long id) {
<<<<<<< HEAD
        try {
            // Удаляем из БД
            boolean removed = dbLoad.removeFromDatabase(id);
            if (removed) {
                // Полностью перезагружаем коллекцию из БД
                this.workerStack = dbLoad.load();
                return true;
            }
            return false;
        } catch (SQLException e) {
            System.err.println("Ошибка удаления из БД: " + e.getMessage());
            return false;
        }
    }

    public boolean removeLast() {
        try {
            // Используем SQL который сразу находит и удаляет последнюю запись
            String sql = "DELETE FROM worker WHERE id = (SELECT MAX(id) FROM worker)";

            try (Connection conn = dbManager.getConnection();
                 Statement stmt = conn.createStatement()) {

                int affectedRows = stmt.executeUpdate(sql);

                if (affectedRows > 0) {
                    // Обновляем коллекцию из БД
                    this.workerStack = dbLoad.load();
                    return true;
                }
            }

            return false;

        } catch (SQLException e) {
            System.err.println("Ошибка удаления последнего работника: " + e.getMessage());
            return false;
        }
    }

    private Long findLastOwnedIdInDatabase(int userId) throws SQLException {
        String sql = "SELECT id FROM worker WHERE owner_id = ? ORDER BY id DESC LIMIT 1";

        try (Connection conn = dbManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, userId);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getLong("id");
                }
            }
            return null;
        }
=======
        return workerStack.removeIf(worker -> worker.getId() == id);
>>>>>>> be02c84d75bfe39fae5d05cae60c2a72262cf893
    }

    public void reorder() {
        Collections.reverse(workerStack);
    }

    public long sumOfSalary() {
        return workerStack.stream()
                .filter(w -> w.getSalary() != null)
                .mapToLong(Worker::getSalary)
                .sum();
    }

    public List<Worker> filterLessThanEndDate(ZonedDateTime date) {
        return workerStack.stream()
                .filter(w -> w.getEndDate() != null && w.getEndDate().isBefore(date))
                .toList();
    }

    public Worker getById(int id) {
        for (Worker worker : workerStack) {
            if (worker.getId() == id) {
                return worker;
            }
        }
        return null;
    }
<<<<<<< HEAD
}
=======
}
>>>>>>> be02c84d75bfe39fae5d05cae60c2a72262cf893
