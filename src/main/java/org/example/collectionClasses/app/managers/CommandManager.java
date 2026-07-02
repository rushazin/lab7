package org.example.collectionClasses.app.managers;

import java.io.File;
import java.io.IOException;
import java.util.*;
import java.util.function.Function;

/**
 * Registers and executes available commands by name.
 */
public class CommandManager {
    private final Map<String, Function<String[], CommandResult>> commands = new HashMap<>();
    private static final int HISTORY_LIMIT = 8;
    private final LinkedList<String> commandHistory = new LinkedList<>();
    private boolean isScriptRunning = false;
    private String currentScriptPath = null;
    private boolean isScriptMode = false;
    private final Deque<String> scriptCallStack = new ArrayDeque<>();  // Стек вызовов скриптов
    private final Set<String> executedScripts = new HashSet<>();        // Множество выполняемых скриптов
    private Set<String> executedScriptsInSession = new HashSet<>(); // Скрипты, выполненные в текущей сессии
    /**
     * Registers a command by name.
     * @param name Command name
     * @param action Logic to run for the command
     */
    public void register(String name, Function<String[], CommandResult> action) {
        commands.put(name.toLowerCase(), action);
    }

    /**
     * Executes a command by input line.
     * @param inputLine Full user input
     * @return true if command was found and executed
     */


    public CommandResult execute(String inputLine) {
        if (inputLine == null || inputLine.trim().isEmpty()) {
            return new CommandResult("Empty command", false);
        }

        String[] parts = inputLine.trim().split("\\s+", 2);
        String commandName = parts[0].toLowerCase();
        String argument = parts.length > 1 ? parts[1] : "";

        if (commandName.equals("execute_script")) {
            try {
                String scriptPath = new File(argument).getCanonicalPath();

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
    public void setScriptMode(boolean scriptMode) {
        this.isScriptMode = scriptMode;
    }
}
