package org.example.collectionClasses.commands;

import org.example.collectionClasses.app.managers.CollectionManager;
import org.example.collectionClasses.app.managers.CommandResult;
import java.io.Serializable;
public class RemoveByIdCommand  implements Serializable{
    private final CollectionManager collectionManager;
    private static final long serialVersionUID = 1L;
    public RemoveByIdCommand(CollectionManager collectionManager) {
        this.collectionManager = collectionManager;
    }

    public CommandResult execute(String argument) {
        try {
            if (argument == null || argument.trim().isEmpty()) {
                return new CommandResult("Missing argument: id");
            }
            long id = Long.parseLong(argument.trim());
            boolean removed = collectionManager.removeById(id);
            return new CommandResult(removed
                    ? "Worker with id " + id + " removed."
                    : "Worker with id " + id + " not found.", false);
        } catch (NumberFormatException e) {
            return new CommandResult("Invalid ID format.", false);
        }
    }
}