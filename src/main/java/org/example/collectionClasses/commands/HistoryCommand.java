package org.example.collectionClasses.commands;
import java.io.Serializable;
import org.example.collectionClasses.app.managers.CommandManager;
import org.example.collectionClasses.app.managers.CommandResult;

import java.util.Collections;
import java.util.List;

public class HistoryCommand implements Serializable {
    private final CommandManager commandManager;
    private static final long serialVersionUID = 1L;
    public HistoryCommand(CommandManager commandManager) {
        this.commandManager = commandManager;
    }

    public CommandResult execute() {
        List<String> historyList = Collections.singletonList(commandManager.getHistory());

        StringBuilder sb = new StringBuilder("Command history:\n");
        for (String cmd : historyList) {
            sb.append(cmd).append("\n");
        }
        return new CommandResult(sb.toString());
    }
}