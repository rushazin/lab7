<<<<<<< HEAD
package org.example.collectionClasses.commands;

import org.example.collectionClasses.app.managers.CollectionManager;
import org.example.collectionClasses.app.managers.CommandResult;
import java.io.Serializable;
/**
 * Реверсирует порядок элементов в коллекции
 */
public class ReorderCommand  implements Serializable{
    private final CollectionManager collectionManager;
    private static final long serialVersionUID = 1L;
=======
package org.example.commands;

import org.example.managers.CollectionManager;

public class ReorderCommand {
    private final CollectionManager collectionManager;

>>>>>>> be02c84d75bfe39fae5d05cae60c2a72262cf893
    public ReorderCommand(CollectionManager collectionManager) {
        this.collectionManager = collectionManager;
    }

<<<<<<< HEAD
    public CommandResult execute() {
        try {
            collectionManager.reorder();
            return new CommandResult("Порядок элементов в коллекции был изменен на обратный.");
        } catch (Exception e) {
            return new CommandResult("Ошибка при изменении порядка коллекции: " + e.getMessage(), false);
        }
    }
}
=======
    public String execute() {
        collectionManager.reorder();
        return "Collection order reversed.";
    }
}
>>>>>>> be02c84d75bfe39fae5d05cae60c2a72262cf893
