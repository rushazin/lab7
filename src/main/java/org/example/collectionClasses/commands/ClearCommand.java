<<<<<<< HEAD
package org.example.collectionClasses.commands;

import org.example.collectionClasses.app.managers.CollectionManager;
import org.example.collectionClasses.app.managers.CommandResult;
import java.io.Serializable;

public class ClearCommand  implements Serializable{
    private static final long serialVersionUID = 1L;
=======
package org.example.commands;

import org.example.managers.CollectionManager;


public class ClearCommand {
>>>>>>> be02c84d75bfe39fae5d05cae60c2a72262cf893
    private final CollectionManager collectionManager;

    public ClearCommand(CollectionManager collectionManager) {
        this.collectionManager = collectionManager;
    }

<<<<<<< HEAD
    public CommandResult execute() {
        collectionManager.clear();
        return new CommandResult("Collection cleared.");
=======
    public String execute(String argument) {
        if (!argument.isBlank()) {
            return "This command does not take arguments.";
        }
        collectionManager.clear();
        return "Collection cleared.";
>>>>>>> be02c84d75bfe39fae5d05cae60c2a72262cf893
    }
}