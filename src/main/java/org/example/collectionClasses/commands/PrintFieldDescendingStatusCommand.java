package org.example.collectionClasses.commands;

import org.example.collectionClasses.app.managers.CollectionManager;
import org.example.collectionClasses.app.managers.CommandResult;
import org.example.collectionClasses.models.Worker;

import java.util.Comparator;
import java.util.List;
import java.io.Serializable;
public class PrintFieldDescendingStatusCommand  implements Serializable {
    private final CollectionManager collectionManager;
    private static final long serialVersionUID = 1L;
    public PrintFieldDescendingStatusCommand(CollectionManager collectionManager) {
        this.collectionManager = collectionManager;
    }

    public CommandResult execute() {
        List<Worker> sorted = collectionManager.getCollection().stream()
                .sorted(Comparator.comparing(Worker::getStatus).reversed())
                .toList();
        StringBuilder sb = new StringBuilder();
        for (Worker worker : sorted) {
            sb.append(worker.getStatus()).append("\n");
        }
        return new CommandResult(sb.toString());
    }
}
