<<<<<<< HEAD
package org.example.collectionClasses.commands;

import org.example.collectionClasses.app.managers.CollectionManager;
import org.example.collectionClasses.app.managers.CommandResult;
import java.io.Serializable;
public class InfoCommand  implements Serializable{
    private final CollectionManager collectionManager;
    private static final long serialVersionUID = 1L;
=======
package org.example.commands;

import org.example.managers.CollectionManager;

public class InfoCommand {
    private final CollectionManager collectionManager;

>>>>>>> be02c84d75bfe39fae5d05cae60c2a72262cf893
    public InfoCommand(CollectionManager collectionManager) {
        this.collectionManager = collectionManager;
    }

<<<<<<< HEAD
    public CommandResult execute() {
        return new CommandResult(collectionManager.getInfo());
=======
    public String execute(String argument) {
        if (!argument.isBlank()) {
            return "This command does not take any arguments.";
        }
        return collectionManager.getInfo();
>>>>>>> be02c84d75bfe39fae5d05cae60c2a72262cf893
    }
}