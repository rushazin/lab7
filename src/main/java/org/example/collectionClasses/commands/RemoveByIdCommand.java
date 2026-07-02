<<<<<<< HEAD
package org.example.collectionClasses.commands;

import org.example.collectionClasses.app.managers.CollectionManager;
import org.example.collectionClasses.app.managers.CommandResult;
import java.io.Serializable;
public class RemoveByIdCommand  implements Serializable{
    private final CollectionManager collectionManager;
    private static final long serialVersionUID = 1L;
=======
package org.example.commands;

import org.example.managers.CollectionManager;

public class RemoveByIdCommand {
    private final CollectionManager collectionManager;

>>>>>>> be02c84d75bfe39fae5d05cae60c2a72262cf893
    public RemoveByIdCommand(CollectionManager collectionManager) {
        this.collectionManager = collectionManager;
    }

<<<<<<< HEAD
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
=======
    public String execute(String argument) {
        try {
            if (argument == null || argument.trim().isEmpty()) {
                return "Missing argument: id";
            }

            long id = Long.parseLong(argument.trim());
            boolean removed = collectionManager.removeById(id);
            return removed
                    ? "Worker with id " + id + " removed."
                    : "Worker with id " + id + " not found.";
        } catch (NumberFormatException e) {
            return "Invalid ID format.";
>>>>>>> be02c84d75bfe39fae5d05cae60c2a72262cf893
        }
    }
}