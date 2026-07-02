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
    public ShowCommand(CollectionManager collectionManager) {
        this.collectionManager = collectionManager;
    }

    public CommandResult execute() {
        String result = collectionManager.show();
        return new CommandResult(result != null ? result : "Коллекция пуста.");
    }
}