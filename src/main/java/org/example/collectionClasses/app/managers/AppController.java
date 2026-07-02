package org.example.collectionClasses.app.managers;

<<<<<<< HEAD
import org.example.collectionClasses.commands.*;
import org.example.collectionClasses.models.Worker;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Scanner;

public class AppController {
    private final CommandManager commandManager;
    private final CollectionManager collectionManager;
    private final InputManager inputManager;
    private final DbLoad dbLoad;
    public DbManager dbManager;
    private String currentUsername;
    private String currentPasswordHash;

    public AppController() {
        try {
            this.dbManager = new DbManager(
                    "jdbc:postgresql://localhost:5432/postgres",
                    "postgres",
                    "12345"
            );

            try (Connection conn = dbManager.getConnection()) {
            }
        } catch (SQLException e) {
            System.out.println("Ошибка подключения: " + e.getMessage());
        }

        this.dbLoad = new DbLoad(dbManager);
        this.collectionManager = new CollectionManager(dbLoad.load());
        this.inputManager = new InputManager(new Scanner(System.in));
        this.commandManager = new CommandManager();
        this.currentUsername = null;
        this.currentPasswordHash = null;
        initializeCommands();
    }

    // Метод для установки текущего пользователя
    public void setCurrentUser(String username) {
        this.currentUsername = username;
    }

    public String getCurrentUsername() {
        return currentUsername;
    }
    public String getCurrentPasswordHash() {
        return currentPasswordHash;
    }
    public void initializeCommands() {
        // Создаем команды
        AddCommand addCommand = new AddCommand(collectionManager);
        AddCommand_Interactive addCommandInteractive = new AddCommand_Interactive(inputManager);
        ClearCommand clearCommand = new ClearCommand(collectionManager);
        HelpCommand helpCommand = new HelpCommand();
        SortCommand sortCommand = new SortCommand(collectionManager);
        InfoCommand infoCommand = new InfoCommand(collectionManager);
        ShowCommand showCommand = new ShowCommand(collectionManager);
        ExecuteScriptCommand executeScriptCommand = new ExecuteScriptCommand(commandManager, inputManager);
        FilterLessThanEndDateCommand filter = new FilterLessThanEndDateCommand(collectionManager);
        HistoryCommand historyCommand = new HistoryCommand(commandManager);
        PrintFieldDescendingStatusCommand print = new PrintFieldDescendingStatusCommand(collectionManager);
        RemoveByIdCommand removeByIdCommand = new RemoveByIdCommand(collectionManager);
        ReorderCommand reorderCommand = new ReorderCommand(collectionManager);
        SumOfSalaryCommand sumOfSalaryCommand = new SumOfSalaryCommand(collectionManager);
        UpdateIdCommand updateIdCommand = new UpdateIdCommand(collectionManager, inputManager);

        RemoveLastCommand removeLastCommand = new RemoveLastCommand(collectionManager, currentUsername);

        // Создаем и регистрируем команды в менеджере


// Добавление работника
        commandManager.register("add", args -> {
            try {
                Worker worker = addCommandInteractive.execute();
                return new CommandResult(worker); // Специальный результат с Worker
            } catch (Exception e) {
                return new CommandResult("Ошибка создания работника: " + e.getMessage(), false);
            }
        });
        commandManager.register("add_worker", args -> {
            try {
                // args теперь содержит строковый массив с данными Worker
                return addCommand.execute(Worker.fromDataArray(args), getCurrentUsername(), getCurrentPasswordHash());
            } catch (Exception e) {
                return new CommandResult("Ошибка добавления работника: " + e.getMessage(), false);
            }
        });
// Информация о коллекции
        commandManager.register("info", args -> infoCommand.execute());
// Очистка коллекции
        commandManager.register("clear", args -> clearCommand.execute());
// Помощь по командам
        commandManager.register("help", args -> helpCommand.execute());
//Сортировка коллекции
        commandManager.register("sort", args -> sortCommand.execute());
// Просмотр коллекции
        commandManager.register("show", args -> showCommand.execute());
// История команд
        commandManager.register("history", args -> historyCommand.execute());
// Сортировка по статусу
        commandManager.register("print_field_descending_status", args -> print.execute());
// Реверс коллекции
        commandManager.register("reorder", args -> reorderCommand.execute());
// Сумма зарплат
        commandManager.register("sum_of_salary", args -> sumOfSalaryCommand.execute());
// Удаление последнего
        commandManager.register("remove_last", args -> removeLastCommand.execute());
// Удаление по ID
        commandManager.register("remove_by_id", args -> removeByIdCommand.execute(args.length > 0 ? args[0] : ""));
// Фильтрация по дате
        commandManager.register("filter_less_than_end_date", args -> filter.execute(args.length > 0 ? args[0] : ""));
// Обновление по ID
        commandManager.register("update_id", args -> updateIdCommand.execute(args.length > 0 ? args[0] : ""));
// Выполнение скрипта
        commandManager.register("execute_script", args -> {
            if (args.length == 0 || args[0].isBlank()) {
                return new CommandResult("Ошибка: Не указан путь к скрипту", false);
            }
            return executeScriptCommand.execute(args[0]);
        });

    }

    public CommandResult processCommand(CommandRequest request) {
        try {
            return commandManager.execute(request.getCommandLine());
        } catch (Exception e) {
            return new CommandResult("Error: " + e.getMessage(), false);
        }
    }
}
=======
public class AppController {
}
>>>>>>> be02c84d75bfe39fae5d05cae60c2a72262cf893
