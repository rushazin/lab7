<<<<<<< HEAD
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
=======
package org.example.commands;

import org.example.managers.CollectionManager;
import org.example.managers.InputManager;
import org.example.models.*;
import org.example.models.enums.*;

import java.time.ZonedDateTime;
import java.util.Date;

/**
 * Adds a new Worker to the collection.
 */
public class AddCommand {
    private final CollectionManager collectionManager;
    private final InputManager inputManager;

    public AddCommand(CollectionManager collectionManager, InputManager inputManager) {
        this.collectionManager = collectionManager;
        this.inputManager = inputManager;
    }

    public String execute(String argument) {
        try {
            System.out.print("Enter name:\n> ");
            String name = inputManager.nextLine();

            System.out.print("Enter coordinates X (int <= 612):\n> ");
            int x = Integer.parseInt(inputManager.nextLine());

            System.out.print("Enter coordinates Y (double):\n> ");
            double y = Double.parseDouble(inputManager.nextLine());
            Coordinates coordinates = new Coordinates(x, y);

            System.out.print("Enter salary (leave blank for null):\n> ");
            String salaryStr = inputManager.nextLine();
            Long salary = salaryStr.isBlank() ? null : Long.parseLong(salaryStr);

            System.out.print("Enter start date (yyyy-MM-dd):\n> ");
            Date startDate = Date.from(java.time.LocalDate
                    .parse(inputManager.nextLine())
                    .atStartOfDay(java.time.ZoneId.systemDefault())
                    .toInstant());

            System.out.print("Enter end date (yyyy-MM-ddTHH:mm:ss±hh:mm or leave blank for null):\n> ");
            String endStr = inputManager.nextLine();
            ZonedDateTime endDate = endStr.isBlank() ? null : ZonedDateTime.parse(endStr);

            System.out.print("Enter status (FIRED, HIRED, REGULAR, PROBATION):\n> ");
            Status status = Status.valueOf(inputManager.nextLine());

            System.out.print("Enter organization turnover (float):\n> ");
            float turnover = Float.parseFloat(inputManager.nextLine());

            System.out.print("Enter organization type (GOVERNMENT, PRIVATE_LIMITED_COMPANY, OPEN_JOINT_STOCK_COMPANY or leave blank for null):\n> ");
            String typeStr = inputManager.nextLine();
            OrganizationType type = typeStr.isBlank() ? null : OrganizationType.valueOf(typeStr);

            System.out.print("Enter address street (can be empty):\n> ");
            String street = inputManager.nextLine();
            street = street.isBlank() ? null : street;

            System.out.print("Enter location X (long):\n> ");
            long lx = Long.parseLong(inputManager.nextLine());

            System.out.print("Enter location Y (double):\n> ");
            double ly = Double.parseDouble(inputManager.nextLine());

            System.out.print("Enter location Z (long):\n> ");
            Long lz = Long.parseLong(inputManager.nextLine());

            System.out.print("Enter location name (can be empty):\n> ");
            String lname = inputManager.nextLine();
            lname = lname.isBlank() ? null : lname;

            Location town = new Location(lx, ly, lz, lname);
            Address address = new Address(street, town);
            Organization organization = new Organization(turnover, type, address);

            Worker worker = Worker.create(name, coordinates, salary, startDate, endDate, status, organization);
            collectionManager.addWorker(worker);
            return "Worker added.";
        } catch (Exception e) {
            return "Error adding worker: " + e.getMessage();
        }
    }
}
>>>>>>> be02c84d75bfe39fae5d05cae60c2a72262cf893
