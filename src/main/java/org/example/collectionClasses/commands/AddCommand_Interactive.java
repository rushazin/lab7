package org.example.collectionClasses.commands;
<<<<<<< HEAD
import org.example.collectionClasses.app.managers.InputManager;
import org.example.collectionClasses.models.*;
import org.example.collectionClasses.models.enums.OrganizationType;
import org.example.collectionClasses.models.enums.Status;

import java.io.Serializable;
import java.time.ZonedDateTime;
import java.util.Date;
public class AddCommand_Interactive implements Serializable {
    private static final long serialVersionUID = 1L;
    private final InputManager inputManager;

    public AddCommand_Interactive(InputManager inputManager) {
        this.inputManager = inputManager;
    }

    public Worker execute() throws Exception {
        return parseWorker();
    }
    private Worker parseWorker() throws Exception {
        String name = readInput("Введите имя:");
        int x = Integer.parseInt(readInput("Введите координату X (целое число <= 612):"));
        double y = Double.parseDouble(readInput("Введите координату Y (дробное число):"));
        Coordinates coordinates = new Coordinates(x, y);

        String salaryStr = readInput("Введите зарплату (оставьте пустым для null):");
        Long salary = salaryStr.isEmpty() ? null : Long.parseLong(salaryStr);

        String startDateStr = readInput("Введите дату начала (yyyy-MM-dd):");
        Date startDate = Date.from(java.time.LocalDate.parse(startDateStr)
                .atStartOfDay(java.time.ZoneId.systemDefault())
                .toInstant());

        String endDateStr = readInput("Введите дату окончания (yyyy-MM-ddTHH:mm:ss±hh:mm или оставьте пустым для null):");
        ZonedDateTime endDate = endDateStr.isEmpty() ? null : ZonedDateTime.parse(endDateStr);

        Status status = Status.valueOf(readInput("Введите статус (FIRED, HIRED, REGULAR, PROBATION):"));

        float turnover = Float.parseFloat(readInput("Введите годовой оборот организации (дробное число):"));

        String typeStr = readInput("Введите тип организации (GOVERNMENT, PRIVATE_LIMITED_COMPANY, OPEN_JOINT_STOCK_COMPANY или оставьте пустым для null):");
        OrganizationType type = typeStr.isEmpty() ? null : OrganizationType.valueOf(typeStr);

        String street = readInput("Введите улицу (может быть пустой):");
        street = street.isEmpty() ? null : street;

        long lx = Long.parseLong(readInput("Введите координату X местоположения (целое число):"));
        double ly = Double.parseDouble(readInput("Введите координату Y местоположения (дробное число):"));
        Long lz = Long.parseLong(readInput("Введите координату Z местоположения (целое число):"));
        String lname = readInput("Введите название местоположения (может быть пустым):");
        lname = lname.isEmpty() ? null : lname;

        Location town = new Location(lx, ly, lz, lname);
        Address address = new Address(street, town);
        Organization organization = new Organization(turnover, type, address);

        return Worker.create(name, coordinates, salary, startDate, endDate, status, organization);
    }

    private String readInput(String prompt) {
        if (!prompt.isEmpty()) {
            System.out.println(prompt);
        }
        return inputManager.nextLine();
    }
=======

public class AddCommand_Interactive {
>>>>>>> be02c84d75bfe39fae5d05cae60c2a72262cf893
}
