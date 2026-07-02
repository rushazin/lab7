<<<<<<< HEAD
package org.example.collectionClasses.commands;
import java.io.Serializable;
import org.example.collectionClasses.app.managers.CommandManager;
import org.example.collectionClasses.app.managers.CommandResult;
import org.example.collectionClasses.models.*;
import org.example.collectionClasses.app.managers.CollectionManager;
import org.example.collectionClasses.app.managers.InputManager;
import org.example.collectionClasses.models.enums.OrganizationType;
import org.example.collectionClasses.models.enums.Status;

import java.text.SimpleDateFormat;
=======
package org.example.commands;

import org.example.managers.CollectionManager;
import org.example.managers.InputManager;
import org.example.models.Worker;
import org.example.models.*;
import org.example.models.enums.OrganizationType;
import org.example.models.enums.Status;

>>>>>>> be02c84d75bfe39fae5d05cae60c2a72262cf893
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Arrays;
import java.util.Date;

<<<<<<< HEAD
public class UpdateIdCommand implements Serializable {
    private final CollectionManager collectionManager;
    private final InputManager inputManager;
    private static final long serialVersionUID = 1L;
=======
public class UpdateIdCommand {
    private final CollectionManager collectionManager;
    private final InputManager inputManager;

>>>>>>> be02c84d75bfe39fae5d05cae60c2a72262cf893
    public UpdateIdCommand(CollectionManager collectionManager, InputManager inputManager) {
        this.collectionManager = collectionManager;
        this.inputManager = inputManager;
    }

<<<<<<< HEAD
    public CommandResult execute(String argument) {
        try {
            if (argument == null || argument.isBlank()) {
                return new CommandResult("Error: ID not provided.");
=======
    public String execute(String argument) {
        try {
            if (argument == null || argument.isBlank()) {
                return "Error: ID not provided.";
>>>>>>> be02c84d75bfe39fae5d05cae60c2a72262cf893
            }

            int id = Integer.parseInt(argument);
            Worker oldWorker = collectionManager.getById(id);

            if (oldWorker == null) {
<<<<<<< HEAD
                return new CommandResult("Error: No worker with ID " + id + " found.");
            }

            System.out.println("Updating worker ID=" + id + ". Press Enter to keep current values:");

            // 1. Собираем новые данные (сохраняем текущие значения, если ввод пустой)
            String name = promptForUpdate("name", oldWorker.getName(), false);

            // Координаты
            int x = promptForIntUpdate("coordinates X", oldWorker.getCoordinates().getX());
            double y = promptForDoubleUpdate("coordinates Y", oldWorker.getCoordinates().getY());
            Coordinates newCoordinates = new Coordinates(x, y);

            // Зарплата (может быть null)
            Long newSalary = promptForLongUpdate("salary", oldWorker.getSalary(), true);

            // Дата начала
            Date newStartDate = promptForDateUpdate("start date", oldWorker.getStartDate());

            // Дата окончания (может быть null)
            ZonedDateTime newEndDate = promptForZonedDateTimeUpdate("end date", oldWorker.getEndDate());

            // Статус
            Status newStatus = promptForEnumUpdate("status", Status.values(), oldWorker.getStatus());

            // Организация
            System.out.println("\nOrganization details:");
            float newTurnover = promptForFloatUpdate("turnover", oldWorker.getOrganization().getAnnualTurnover());
            OrganizationType newType = promptForEnumUpdate("type", OrganizationType.values(), oldWorker.getOrganization().getType());

            // Адрес
            System.out.println("\nAddress details:");
            String street = promptForUpdate("street", oldWorker.getOrganization().getOfficialAddress().getStreet(), true);
            long lx = promptForLongUpdate("location X", oldWorker.getOrganization().getOfficialAddress().getTown().getX(), false);
            double ly = promptForDoubleUpdate("location Y", oldWorker.getOrganization().getOfficialAddress().getTown().getY());
            Long lz = promptForLongUpdate("location Z", oldWorker.getOrganization().getOfficialAddress().getTown().getZ(), false);
            String locName = promptForUpdate("location name", oldWorker.getOrganization().getOfficialAddress().getTown().getName(), true);
=======
                return "Error: No worker with ID " + id + " found.";
            }


            // 1. Собираем новые данные (с сохранением текущих значений по умолчанию)
            System.out.println("Updating worker ID=" + id + ". Enter new values (leave blank to keep current):");

// Имя
            System.out.print("Enter name (current: " + oldWorker.getName() + "):\n> ");
            String name = inputManager.nextLine();
            name = name.isBlank() ? oldWorker.getName() : name;

// Координаты
            System.out.print("Enter coordinates X (current: " + oldWorker.getCoordinates().getX() + "):\n> ");
            String xStr = inputManager.nextLine();
            int x = xStr.isBlank() ? oldWorker.getCoordinates().getX() : Integer.parseInt(xStr);

            System.out.print("Enter coordinates Y (current: " + oldWorker.getCoordinates().getY() + "):\n> ");
            String yStr = inputManager.nextLine();
            double y = yStr.isBlank() ? oldWorker.getCoordinates().getY() : Double.parseDouble(yStr);
            Coordinates newCoordinates = new Coordinates(x, y);

// Зарплата
            System.out.print("Enter salary (current: " + oldWorker.getSalary() + "):\n> ");
            String salaryStr = inputManager.nextLine();
            Long newSalary = salaryStr.isBlank() ? oldWorker.getSalary() : Long.parseLong(salaryStr);

// Дата начала
            System.out.print("Enter start date (yyyy-MM-dd, current: " + oldWorker.getStartDate() + "):\n> ");
            String startDateStr = inputManager.nextLine();
            Date newStartDate = startDateStr.isBlank() ? oldWorker.getStartDate() :
                    Date.from(LocalDate.parse(startDateStr).atStartOfDay(ZoneId.systemDefault()).toInstant());

// Дата окончания
            System.out.print("Enter end date (yyyy-MM-ddTHH:mm:ss±hh:mm, current: " + oldWorker.getEndDate() + "):\n> ");
            String endDateStr = inputManager.nextLine();
            ZonedDateTime newEndDate = endDateStr.isBlank() ? oldWorker.getEndDate() : ZonedDateTime.parse(endDateStr);

// Статус
            System.out.print("Enter status (" + Arrays.toString(Status.values()) +
                    ", current: " + oldWorker.getStatus() + "):\n> ");
            String statusStr = inputManager.nextLine();
            Status newStatus = statusStr.isBlank() ? oldWorker.getStatus() : Status.valueOf(statusStr);

// Организация
            System.out.println("\nOrganization details:");
            System.out.print("Enter turnover (current: " + oldWorker.getOrganization().getAnnualTurnover() + "):\n> ");
            String turnoverStr = inputManager.nextLine();
            float newTurnover = turnoverStr.isBlank() ? oldWorker.getOrganization().getAnnualTurnover() : Float.parseFloat(turnoverStr);

            System.out.print("Enter type (" + Arrays.toString(OrganizationType.values()) +
                    ", current: " + oldWorker.getOrganization().getType() + "):\n> ");
            String typeStr = inputManager.nextLine();
            OrganizationType newType = typeStr.isBlank() ? oldWorker.getOrganization().getType() : OrganizationType.valueOf(typeStr);

// Адрес
            System.out.println("\nAddress details:");
            System.out.print("Enter street (current: " + oldWorker.getOrganization().getOfficialAddress().getStreet() + "):\n> ");
            String street = inputManager.nextLine();
            street = street.isBlank() ? oldWorker.getOrganization().getOfficialAddress().getStreet() : street;

            System.out.print("Enter location X (current: " + oldWorker.getOrganization().getOfficialAddress().getTown().getX() + "):\n> ");
            String lxStr = inputManager.nextLine();
            long lx = lxStr.isBlank() ? oldWorker.getOrganization().getOfficialAddress().getTown().getX() : Long.parseLong(lxStr);

            System.out.print("Enter location Y (current: " + oldWorker.getOrganization().getOfficialAddress().getTown().getY() + "):\n> ");
            String lyStr = inputManager.nextLine();
            double ly = lyStr.isBlank() ? oldWorker.getOrganization().getOfficialAddress().getTown().getY() : Double.parseDouble(lyStr);

            System.out.print("Enter location Z (current: " + oldWorker.getOrganization().getOfficialAddress().getTown().getZ() + "):\n> ");
            String lzStr = inputManager.nextLine();
            Long lz = lzStr.isBlank() ? oldWorker.getOrganization().getOfficialAddress().getTown().getZ() : Long.parseLong(lzStr);

            System.out.print("Enter location name (current: " + oldWorker.getOrganization().getOfficialAddress().getTown().getName() + "):\n> ");
            String locName = inputManager.nextLine();
            locName = locName.isBlank() ? oldWorker.getOrganization().getOfficialAddress().getTown().getName() : locName;
>>>>>>> be02c84d75bfe39fae5d05cae60c2a72262cf893

            Location newTown = new Location(lx, ly, lz, locName);
            Address newAddress = new Address(street, newTown);
            Organization newOrganization = new Organization(newTurnover, newType, newAddress);

<<<<<<< HEAD
            // 2. Создаем обновленного работника
=======
            // 2. Создаем обновленного работника с сохранением исходного ID
>>>>>>> be02c84d75bfe39fae5d05cae60c2a72262cf893
            Worker updatedWorker = Worker.create(
                    name,
                    newCoordinates,
                    newSalary,
                    newStartDate,
                    newEndDate,
                    newStatus,
                    newOrganization
            );
<<<<<<< HEAD
            updatedWorker.setId(id); // Сохраняем исходный ID
=======
            updatedWorker.setId(id); // Важно сохранить исходный ID
>>>>>>> be02c84d75bfe39fae5d05cae60c2a72262cf893

            // 3. Заменяем в коллекции
            collectionManager.removeById(id);
            collectionManager.addWorker(updatedWorker);

<<<<<<< HEAD
            return new CommandResult ("Worker ID=" + id + " updated successfully.");

        } catch (NumberFormatException e) {
            return new CommandResult ("Error: Invalid ID format.", false);
        } catch (IllegalArgumentException e) {
            return new CommandResult ("Error: " + e.getMessage(), false);
        } catch (Exception e) {
            return new CommandResult ("Error during update: " + e.getMessage(), false);
        }
    }

    // Вспомогательные методы для ввода данных
    private String promptForUpdate(String fieldName, String currentValue, boolean canBeNull) {
        System.out.printf("Enter %s (current: %s):%n> ", fieldName, currentValue);
        String input = inputManager.nextLine();
        if (input.isBlank()) {
            return currentValue;
        }
        if (input.equalsIgnoreCase("null") && canBeNull) {
            return null;
        }
        return input;
    }

    private int promptForIntUpdate(String fieldName, int currentValue) {
        System.out.printf("Enter %s (current: %d):%n> ", fieldName, currentValue);
        String input = inputManager.nextLine();
        return input.isBlank() ? currentValue : Integer.parseInt(input);
    }

    private double promptForDoubleUpdate(String fieldName, double currentValue) {
        System.out.printf("Enter %s (current: %.2f):%n> ", fieldName, currentValue);
        String input = inputManager.nextLine();
        return input.isBlank() ? currentValue : Double.parseDouble(input);
    }

    private Long promptForLongUpdate(String fieldName, Long currentValue, boolean canBeNull) {
        System.out.printf("Enter %s (current: %s):%n> ", fieldName, currentValue);
        String input = inputManager.nextLine();
        if (input.isBlank()) {
            return currentValue;
        }
        if (input.equalsIgnoreCase("null") && canBeNull) {
            return null;
        }
        return Long.parseLong(input);
    }

    private Date promptForDateUpdate(String fieldName, Date currentValue) {
        System.out.printf("Enter %s (yyyy-MM-dd, current: %s):%n> ",
                fieldName, new SimpleDateFormat("yyyy-MM-dd").format(currentValue));
        String input = inputManager.nextLine();
        return input.isBlank() ? currentValue :
                Date.from(LocalDate.parse(input).atStartOfDay(ZoneId.systemDefault()).toInstant());
    }

    private ZonedDateTime promptForZonedDateTimeUpdate(String fieldName, ZonedDateTime currentValue) {
        System.out.printf("Enter %s (yyyy-MM-ddTHH:mm:ss±hh:mm, current: %s):%n> ",
                fieldName, currentValue != null ? currentValue.toString() : "null");
        String input = inputManager.nextLine();
        return input.isBlank() ? currentValue :
                input.equalsIgnoreCase("null") ? null : ZonedDateTime.parse(input);
    }

    private float promptForFloatUpdate(String fieldName, float currentValue) {
        System.out.printf("Enter %s (current: %.2f):%n> ", fieldName, currentValue);
        String input = inputManager.nextLine();
        return input.isBlank() ? currentValue : Float.parseFloat(input);
    }

    @SuppressWarnings("unchecked")
    private <T extends Enum<T>> T promptForEnumUpdate(String fieldName, T[] values, T currentValue) {
        System.out.printf("Enter %s (%s, current: %s):%n> ",
                fieldName, Arrays.toString(values), currentValue);
        String input = inputManager.nextLine();
        return input.isBlank() ? currentValue : (T) Enum.valueOf(currentValue.getDeclaringClass(), input);
    }
    public CommandResult execute(String argument, Worker newWorker) {
        try {
            if (argument == null || argument.isBlank()) {
                return new CommandResult("Error: ID not provided.", false);
            }

            int id = Integer.parseInt(argument);
            Worker oldWorker = collectionManager.getById(id);

            if (oldWorker == null) {
                return new CommandResult("Error: No worker with ID " + id + " found.", false);
            }

            // Заменяем работника
            collectionManager.removeById(id);
            collectionManager.addWorker(newWorker);

            return new CommandResult("Worker ID=" + id + " updated successfully.", true);
        } catch (Exception e) {
            return new CommandResult("Error during update: " + e.getMessage(), false);
=======
            return "Worker ID=" + id + " updated successfully.";

        } catch (NumberFormatException e) {
            return "Error: Invalid ID format.";
        } catch (Exception e) {
            return "Error during update: " + e.getMessage();
>>>>>>> be02c84d75bfe39fae5d05cae60c2a72262cf893
        }
    }
}