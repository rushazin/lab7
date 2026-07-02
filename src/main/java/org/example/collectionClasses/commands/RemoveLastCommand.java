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