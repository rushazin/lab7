<<<<<<< HEAD
package org.example.collectionClasses.commands;

import org.example.collectionClasses.app.managers.CollectionManager;
import org.example.collectionClasses.app.managers.CommandResult;

import java.io.Serializable;
/**
 * Удаляет последнего работника из коллекции
 */
public class RemoveLastCommand  implements Serializable{
    private final CollectionManager collectionManager;
    private static final long serialVersionUID = 1L;

    public RemoveLastCommand(CollectionManager collectionManager, String currentUsername) {
        this.collectionManager = collectionManager;
    }

    public CommandResult execute() {
        try {
            boolean removed = collectionManager.removeLast();
            if (removed) {
                return new CommandResult("Последний ваш работник успешно удален");
            } else {
                return new CommandResult("У вас нет работников в коллекции.", false);
            }
        } catch (Exception e) {
            return new CommandResult("Ошибка при удалении последнего работника: " + e.getMessage(), false);
        }
    }
}
=======
package org.example.commands;

import org.example.managers.CollectionManager;
import org.example.models.Worker;

import java.util.Stack;

/**
 * Removes the last (top) element from the collection.
 */
public class RemoveLastCommand {
    private final CollectionManager collectionManager;

    public RemoveLastCommand(CollectionManager collectionManager) {
        this.collectionManager = collectionManager;
    }

    public String execute() {
        try {
            Stack<Worker> stack = collectionManager.getCollection();
            if (stack.isEmpty()) {
                return "The collection is already empty.";
            }
            Worker removed = stack.pop();
            return "Removed last worker with ID: " + removed.getId();
        } catch (Exception e) {
            return "Failed to remove last worker: " + e.getMessage();
        }
    }
}
>>>>>>> be02c84d75bfe39fae5d05cae60c2a72262cf893
