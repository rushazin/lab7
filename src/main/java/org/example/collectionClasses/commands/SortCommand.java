package org.example.collectionClasses.commands;

import org.example.collectionClasses.app.managers.CollectionManager;
import org.example.collectionClasses.app.managers.CommandResult;
import java.io.Serializable;


public class SortCommand implements Serializable {
    private final CollectionManager collectionManager;
    private static final long serialVersionUID = 1L;
    public SortCommand(CollectionManager collectionManager) {
        this.collectionManager = collectionManager;
    }

    public CommandResult execute() {
         collectionManager.sort();
        return new CommandResult("Коллекция отсортирована.");
    }
}