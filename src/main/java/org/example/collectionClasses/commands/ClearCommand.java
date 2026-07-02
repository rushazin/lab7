package org.example.collectionClasses.commands;

import org.example.collectionClasses.app.managers.CollectionManager;
import org.example.collectionClasses.app.managers.CommandResult;
import java.io.Serializable;

public class ClearCommand  implements Serializable{
    private static final long serialVersionUID = 1L;
    private final CollectionManager collectionManager;

    public ClearCommand(CollectionManager collectionManager) {
        this.collectionManager = collectionManager;
    }

    public CommandResult execute() {
        collectionManager.clear();
        return new CommandResult("Collection cleared.");
    }
}