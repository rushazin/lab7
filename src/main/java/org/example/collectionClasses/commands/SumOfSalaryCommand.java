package org.example.collectionClasses.commands;

import org.example.collectionClasses.app.managers.CollectionManager;
import org.example.collectionClasses.app.managers.CommandResult;
import java.io.Serializable;
public class SumOfSalaryCommand implements Serializable {
    private final CollectionManager collectionManager;
    private static final long serialVersionUID = 1L;
    public SumOfSalaryCommand(CollectionManager collectionManager) {
        this.collectionManager = collectionManager;
    }

    public CommandResult execute() {
        long sum = collectionManager.sumOfSalary();
        return new CommandResult("Sum of salaries: " + sum);
    }
}
