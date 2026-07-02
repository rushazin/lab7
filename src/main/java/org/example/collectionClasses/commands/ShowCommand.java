<<<<<<< HEAD
package org.example.collectionClasses.commands;

import org.example.collectionClasses.app.managers.CommandResult;
import org.example.collectionClasses.app.managers.CollectionManager;
import java.io.Serializable;
/**
 * Показывает содержимое коллекции
 */
public class ShowCommand  implements Serializable{
    private final CollectionManager collectionManager;
    private static final long serialVersionUID = 1L;
=======
package org.example.commands;

import org.example.managers.CollectionManager;

/**
 * Outputs all elements in the collection.
 */
public class ShowCommand {
    private final CollectionManager collectionManager;

>>>>>>> be02c84d75bfe39fae5d05cae60c2a72262cf893
    public ShowCommand(CollectionManager collectionManager) {
        this.collectionManager = collectionManager;
    }

<<<<<<< HEAD
    public CommandResult execute() {
        String result = collectionManager.show();
        return new CommandResult(result != null ? result : "Коллекция пуста.");
=======
    public String execute(String argument) {
        if (!argument.isBlank()) {
            return "This command does not take any arguments.";
        }
        return collectionManager.show();
>>>>>>> be02c84d75bfe39fae5d05cae60c2a72262cf893
    }
}