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
    public ReorderCommand(CollectionManager collectionManager) {
        this.collectionManager = collectionManager;
    }

    public CommandResult execute() {
        try {
            collectionManager.reorder();
            return new CommandResult("Порядок элементов в коллекции был изменен на обратный.");
        } catch (Exception e) {
            return new CommandResult("Ошибка при изменении порядка коллекции: " + e.getMessage(), false);
        }
    }
}