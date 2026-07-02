package org.example.collectionClasses.commands;

import org.example.collectionClasses.app.managers.CollectionManager;
import org.example.collectionClasses.app.managers.CommandResult;
import org.example.collectionClasses.models.Worker;

import java.io.ByteArrayInputStream;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Base64;

/**
 * Добавляет нового работника в коллекцию.
 */
public class AddCommand implements Serializable {
    private final CollectionManager collectionManager;

    public AddCommand(CollectionManager collectionManager) {

        this.collectionManager = collectionManager;
    }


    public CommandResult execute(String[] args) {
        if (args.length == 0) {
            return new CommandResult("Ошибка: не указаны данные работника", false);
        }

        try {
            Worker worker = deserializeWorker(args[0]);
            collectionManager.addWorker(worker);
            return new CommandResult("Работник успешно добавлен");
        } catch (Exception e) {
            return new CommandResult("Ошибка добавления: " + e.getMessage(), false);
        }
    }

    private Worker deserializeWorker(String data) throws Exception {
        // Реализация десериализации из строки
        // Например, через Base64 и ObjectInputStream
        byte[] bytes = Base64.getDecoder().decode(data);
        try (ObjectInputStream ois = new ObjectInputStream(new ByteArrayInputStream(bytes))) {
            return (Worker) ois.readObject();
        }
    }

    public CommandResult execute(Worker worker, String currentUsername, String currentPasswordHash) {
        return null;
    }
}
//
//    private Worker parseWorker() throws Exception {
//        String name = readInput("Введите имя:");
//        int x = Integer.parseInt(readInput("Введите координату X (целое число <= 612):"));
//        double y = Double.parseDouble(readInput("Введите координату Y (дробное число):"));
//        Coordinates coordinates = new Coordinates(x, y);
//
//        String salaryStr = readInput("Введите зарплату (оставьте пустым для null):");
//        Long salary = salaryStr.isEmpty() ? null : Long.parseLong(salaryStr);
//
//        String startDateStr = readInput("Введите дату начала (yyyy-MM-dd):");
//        Date startDate = Date.from(java.time.LocalDate.parse(startDateStr)
//                .atStartOfDay(java.time.ZoneId.systemDefault())
//                .toInstant());
//
//        String endDateStr = readInput("Введите дату окончания (yyyy-MM-ddTHH:mm:ss±hh:mm или оставьте пустым для null):");
//        ZonedDateTime endDate = endDateStr.isEmpty() ? null : ZonedDateTime.parse(endDateStr);
//
//        Status status = Status.valueOf(readInput("Введите статус (FIRED, HIRED, REGULAR, PROBATION):"));
//
//        float turnover = Float.parseFloat(readInput("Введите годовой оборот организации (дробное число):"));
//
//        String typeStr = readInput("Введите тип организации (GOVERNMENT, PRIVATE_LIMITED_COMPANY, OPEN_JOINT_STOCK_COMPANY или оставьте пустым для null):");
//        OrganizationType type = typeStr.isEmpty() ? null : OrganizationType.valueOf(typeStr);
//
//        String street = readInput("Введите улицу (может быть пустой):");
//        street = street.isEmpty() ? null : street;
//
//        long lx = Long.parseLong(readInput("Введите координату X местоположения (целое число):"));
//        double ly = Double.parseDouble(readInput("Введите координату Y местоположения (дробное число):"));
//        Long lz = Long.parseLong(readInput("Введите координату Z местоположения (целое число):"));
//        String lname = readInput("Введите название местоположения (может быть пустым):");
//        lname = lname.isEmpty() ? null : lname;
//
//        Location town = new Location(lx, ly, lz, lname);
//        Address address = new Address(street, town);
//        Organization organization = new Organization(turnover, type, address);
//
//        return Worker.create(name, coordinates, salary, startDate, endDate, status, organization);
//    }
//
//    private String readInput(String prompt) {
//        if (!prompt.isEmpty()) {
//            System.out.println(prompt);
//        }
//        return inputManager.nextLine();
//    }
