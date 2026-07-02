<<<<<<< HEAD
package org.example.collectionClasses.commands;

import org.example.collectionClasses.app.managers.CommandManager;
import org.example.collectionClasses.app.managers.InputManager;
import org.example.collectionClasses.app.managers.CommandResult;
import org.example.collectionClasses.models.Address;
import org.example.collectionClasses.models.Coordinates;
import org.example.collectionClasses.models.Location;
import org.example.collectionClasses.models.Organization;
import org.example.collectionClasses.models.enums.OrganizationType;
import org.example.collectionClasses.models.enums.Status;

import java.io.File;
import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;
import java.io.Serializable;
public class ExecuteScriptCommand implements Serializable {
    private final CommandManager commandManager;
    private final InputManager inputManager;
    private static final long serialVersionUID = 1L;
    public ExecuteScriptCommand(CommandManager commandManager, InputManager inputManager) {
        this.commandManager = commandManager;
        this.inputManager = inputManager;
    }
    public CommandResult execute(String argument) {
        File scriptFile = new File(argument.trim());
        if (!scriptFile.exists() || !scriptFile.isFile()) {
            return new CommandResult("Script file not found.", false);
        }

        List<String> results = new ArrayList<>();
        Scanner originalScanner = inputManager.getScanner();

        try (Scanner scriptScanner = new Scanner(scriptFile)) {
            inputManager.setScanner(scriptScanner);
            commandManager.setScriptMode(true);

            while (scriptScanner.hasNextLine()) {
                String commandLine = scriptScanner.nextLine().trim();
                if (commandLine.isEmpty() || commandLine.startsWith("#")) {
                    continue; // Пропускаем пустые строки и комментарии
                }

                // Обработка команды add в скрипте
                if (commandLine.startsWith("add")) {
                    results.add(processAddCommand(scriptScanner));
                    continue;
                }

                // Выполнение других команд
                CommandResult result = commandManager.execute(commandLine);
                results.add(formatResult(commandLine, result));
            }

            return new CommandResult("Script executed successfully.\n" +
                    String.join("\n", results));
        } catch (FileNotFoundException e) {
            return new CommandResult("Error reading script file: " + e.getMessage(), false);
        } finally {
            inputManager.setScanner(originalScanner);
            commandManager.setScriptMode(false);
        }
    }

    private String processAddCommand(Scanner scriptScanner) {
        StringBuilder output = new StringBuilder();
        try {
            // Чтение основных полей Worker
            String name = readNextNonEmptyLine(scriptScanner, "name", output);
            int x = Integer.parseInt(readNextNonEmptyLine(scriptScanner, "coordinates.x", output));
            double y = Double.parseDouble(readNextNonEmptyLine(scriptScanner, "coordinates.y", output));

            // Чтение зарплаты (может быть null)
            String salaryStr = readNextNonEmptyLine(scriptScanner, "salary", output);
            Long salary = salaryStr.equalsIgnoreCase("null") ? null : Long.parseLong(salaryStr);

            // Чтение даты начала
            String startDateStr = readNextNonEmptyLine(scriptScanner, "start_date", output);
            Date startDate = Date.from(LocalDate.parse(startDateStr)
                    .atStartOfDay(ZoneId.systemDefault())
                    .toInstant());

            // Чтение даты окончания (может быть null)
            String endDateStr = readNextNonEmptyLine(scriptScanner, "end_date", output);
            ZonedDateTime endDate = endDateStr.equalsIgnoreCase("null") ? null : ZonedDateTime.parse(endDateStr);

            // Чтение статуса
            String statusStr = readNextNonEmptyLine(scriptScanner, "status", output);
            Status status = Status.valueOf(statusStr);

            // Чтение данных организации
            String turnoverStr = readNextNonEmptyLine(scriptScanner, "turnover", output);
            float turnover = Float.parseFloat(turnoverStr);

            String orgTypeStr = readNextNonEmptyLine(scriptScanner, "organization_type", output);
            OrganizationType orgType = orgTypeStr.equalsIgnoreCase("null") ? null : OrganizationType.valueOf(orgTypeStr);

            // Чтение адреса
            String street = readNextNonEmptyLine(scriptScanner, "street", output);
            street = street.equalsIgnoreCase("null") ? null : street;

            // Чтение местоположения
            long lx = Long.parseLong(readNextNonEmptyLine(scriptScanner, "location.x", output));
            double ly = Double.parseDouble(readNextNonEmptyLine(scriptScanner, "location.y", output));
            Long lz = Long.parseLong(readNextNonEmptyLine(scriptScanner, "location.z", output));
            String locName = readNextNonEmptyLine(scriptScanner, "location_name", output);
            locName = locName.equalsIgnoreCase("null") ? null : locName;

            // Создание объектов
            Coordinates coordinates = new Coordinates(x, y);
           Location location = new Location(lx, ly, lz, locName);
           Address address = new Address(street, location);
           Organization organization = new Organization(turnover, orgType, address);

            // Формирование команды add
            String addCommand = String.format(
                    "add %s %d %.2f %s %s %s %s %.2f %s %s %d %.2f %d %s",
                    name, x, y,
                    salary != null ? salary : "null",
                    startDateStr,
                    endDate != null ? endDate.toString() : "null",
                    status,
                    turnover,
                    orgType != null ? orgType : "null",
                    street != null ? street : "null",
                    lx, ly, lz,
                    locName != null ? locName : "null"
            );

            CommandResult result = commandManager.execute(addCommand);
            return output.toString() + formatResult(addCommand, result);
        } catch (Exception e) {
            return output.toString() + "Error in add command: " + e.getMessage();
        }
    }
    private String readNextNonEmptyLine(Scanner scanner, String fieldName, StringBuilder output) {
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (!line.isEmpty()) {
                output.append(fieldName).append(": ").append(line).append("\n");
                return line;
            }
        }
        throw new RuntimeException("Unexpected end of file while reading " + fieldName);
    }

    private String formatResult(String command, CommandResult result) {
        return "> " + command + "\n" +
                (result.isSuccess() ? "[SUCCESS] " : "[ERROR] ") +
                result.getMessage() + "\n";
    }
=======
package org.example.commands;

import org.example.managers.CommandManager;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ExecuteScriptCommand  {
    private final CommandManager commandManager;

    public ExecuteScriptCommand(CommandManager commandManager) {
        this.commandManager = commandManager;
    }

    public String execute(String argument) {
        File scriptFile = new File(argument.trim());
        if (!scriptFile.exists() || !scriptFile.isFile()) {
            return "Script file not found.";
        }

        try (Scanner scanner = new Scanner(scriptFile)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                if (!line.isEmpty()) {
                    commandManager.execute(line);
                }
            }
            return "Script executed successfully.";
        } catch (FileNotFoundException e) {
            return "Error reading script file.";
        }
    }
>>>>>>> be02c84d75bfe39fae5d05cae60c2a72262cf893
}