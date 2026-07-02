<<<<<<< HEAD
package org.example.collectionClasses.app.managers;
=======
package org.example.managers;
>>>>>>> be02c84d75bfe39fae5d05cae60c2a72262cf893

import java.io.File;
import java.io.IOException;
import java.util.*;
<<<<<<< HEAD
import java.util.function.Function;
=======
import java.util.function.Consumer;
>>>>>>> be02c84d75bfe39fae5d05cae60c2a72262cf893

/**
 * Registers and executes available commands by name.
 */
public class CommandManager {
<<<<<<< HEAD
    private final Map<String, Function<String[], CommandResult>> commands = new HashMap<>();
=======
    private final Map<String, Consumer<String[]>> commands = new HashMap<>();
>>>>>>> be02c84d75bfe39fae5d05cae60c2a72262cf893
    private static final int HISTORY_LIMIT = 8;
    private final LinkedList<String> commandHistory = new LinkedList<>();
    private boolean isScriptRunning = false;
    private String currentScriptPath = null;
<<<<<<< HEAD
    private boolean isScriptMode = false;
    private final Deque<String> scriptCallStack = new ArrayDeque<>();  // Стек вызовов скриптов
    private final Set<String> executedScripts = new HashSet<>();        // Множество выполняемых скриптов
    private Set<String> executedScriptsInSession = new HashSet<>(); // Скрипты, выполненные в текущей сессии
=======
    private final Deque<String> scriptCallStack = new ArrayDeque<>();  // Стек вызовов скриптов
    private final Set<String> executedScripts = new HashSet<>();        // Множество выполняемых скриптов

>>>>>>> be02c84d75bfe39fae5d05cae60c2a72262cf893
    /**
     * Registers a command by name.
     * @param name Command name
     * @param action Logic to run for the command
     */
<<<<<<< HEAD
    public void register(String name, Function<String[], CommandResult> action) {
=======
    public void register(String name, Consumer<String[]> action) {
>>>>>>> be02c84d75bfe39fae5d05cae60c2a72262cf893
        commands.put(name.toLowerCase(), action);
    }

    /**
     * Executes a command by input line.
     * @param inputLine Full user input
     * @return true if command was found and executed
     */

<<<<<<< HEAD

    public CommandResult execute(String inputLine) {
        if (inputLine == null || inputLine.trim().isEmpty()) {
            return new CommandResult("Empty command", false);
=======
    public boolean execute(String inputLine) {
        if (inputLine == null || inputLine.trim().isEmpty()) {
            return false;
>>>>>>> be02c84d75bfe39fae5d05cae60c2a72262cf893
        }

        String[] parts = inputLine.trim().split("\\s+", 2);
        String commandName = parts[0].toLowerCase();
        String argument = parts.length > 1 ? parts[1] : "";

<<<<<<< HEAD
=======
        // Обработка execute_script
>>>>>>> be02c84d75bfe39fae5d05cae60c2a72262cf893
        if (commandName.equals("execute_script")) {
            try {
                String scriptPath = new File(argument).getCanonicalPath();

<<<<<<< HEAD
                // Проверка рекурсии (если текущий скрипт пытается вызвать сам себя)
                if (currentScriptPath != null && currentScriptPath.equals(scriptPath)) {
                    return new CommandResult("Ошибка: Рекурсивный вызов скрипта '" + scriptPath + "'", false);
                }

                // Если это вызов из терминала (не из другого скрипта)
                if (currentScriptPath == null) {
                    executedScriptsInSession.clear();  // Очищаем историю при новом вызове из терминала
                }

                // Запоминаем текущий скрипт
                String previousScriptPath = currentScriptPath;
                currentScriptPath = scriptPath;

                try {
                    Function<String[], CommandResult> command = commands.get(commandName);
                    if (command != null) {
                        return command.apply(new String[]{argument});
                    }
                    return new CommandResult("Неизвестная команда: " + commandName, false);
                } finally {
                    // Восстанавливаем предыдущий скрипт (или null, если это был вызов из терминала)
                    currentScriptPath = previousScriptPath;
                }

            } catch (IOException e) {
                return new CommandResult("Ошибка обработки пути: " + e.getMessage(), false);
            }
        }

        Function<String[], CommandResult> command = commands.get(commandName);
        if (command != null) {
            addToHistory(commandName);
            return command.apply(new String[]{argument});
        }
        return new CommandResult("Неизвестная команда: " + commandName, false);
=======
                if (executedScripts.contains(scriptPath)) {
                    System.err.println("Ошибка: Скрипт '" + scriptPath + "' уже выполнялся!");
                    return false;
                }

                executedScripts.add(scriptPath);  // Помечаем как выполненный

            } catch (IOException e) {
                System.err.println("Ошибка обработки пути: " + e.getMessage());
                return false;
            }
        }

        try {
            Consumer<String[]> command = commands.get(commandName);
            if (command != null) {
                command.accept(new String[]{argument});
                return true;
            }
            System.out.println("Неизвестная команда: " + commandName);
            return false;
        } finally {
            if (commandName.equals("execute_script")) {
                isScriptRunning = false;
                currentScriptPath = null;  // Сброс при завершении
            }
        }
>>>>>>> be02c84d75bfe39fae5d05cae60c2a72262cf893
    }

    /**
     * Adds a command to the history.
     * @param commandName the name of the command
     */
    public void addToHistory(String commandName) {
        if (commandName == null || commandName.isBlank() || commandName.equals("history")) return;
        if (commandHistory.size() >= HISTORY_LIMIT) {
            commandHistory.removeFirst();
        }
        commandHistory.add(commandName);
    }

    /**
     * Returns the list of recently used commands.
     * @return formatted history string
     */
    public String getHistory() {
        if (commandHistory.isEmpty()) {
            return "History is empty.";
        }

        StringBuilder sb = new StringBuilder("Recent commands:\n");
        for (String cmd : commandHistory) {
            sb.append("- ").append(cmd).append("\n");
        }
        return sb.toString();
    }
<<<<<<< HEAD
    public void setScriptMode(boolean scriptMode) {
        this.isScriptMode = scriptMode;
=======
    public void clearScriptsCache() {
        executedScripts.clear();  // Для очистки при новой сессии
>>>>>>> be02c84d75bfe39fae5d05cae60c2a72262cf893
    }
}
