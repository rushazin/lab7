package org.example.collectionClasses.commands;

<<<<<<< HEAD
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
=======
public class SortCommand {
}
>>>>>>> be02c84d75bfe39fae5d05cae60c2a72262cf893
