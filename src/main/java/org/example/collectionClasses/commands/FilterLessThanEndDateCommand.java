package org.example.collectionClasses.commands;

import org.example.collectionClasses.app.managers.CollectionManager;
import org.example.collectionClasses.app.managers.CommandResult;
import org.example.collectionClasses.models.Worker;

import java.time.ZonedDateTime;
import java.util.List;
import java.io.Serializable;
public class FilterLessThanEndDateCommand  implements Serializable{
    private final CollectionManager collectionManager;
    private static final long serialVersionUID = 1L;
    public FilterLessThanEndDateCommand(CollectionManager collectionManager) {
        this.collectionManager = collectionManager;
    }

    public CommandResult execute(String argument) {
        try {
            ZonedDateTime date = ZonedDateTime.parse(argument.trim());
            List<Worker> filtered = collectionManager.filterLessThanEndDate(date);
            if (filtered.isEmpty()) {
                return new CommandResult("No workers found with endDate less than " + date + ".");
            }
            StringBuilder sb = new StringBuilder();
            for (Worker worker : filtered) {
                sb.append(worker).append("\n");
            }
            return new CommandResult(sb.toString());
        } catch (Exception e) {
            return new CommandResult("Invalid date format.", false);
        }
    }
}
