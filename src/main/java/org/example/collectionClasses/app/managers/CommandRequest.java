package org.example.collectionClasses.app.managers;

<<<<<<< HEAD
import lombok.Getter;

import java.io.Serial;
import java.io.Serializable;

public class CommandRequest implements Serializable {
    @Getter
    private final String commandLine;
    @Getter
    private final Object[] args;
    @Getter
    private final String username;
    @Getter
    private final String passwordHash;
    @Serial
    private final static long serialVersionUID = 3L;

    public CommandRequest(String commandLine, String[] args, String username, String passwordHash) {
        // для add
        this.commandLine = commandLine;
        this.args = args;
        this.username = username;
        this.passwordHash = passwordHash;
    }
    public CommandRequest(String commandLine) {
        this(commandLine, null, null, null);
    }
    public CommandRequest(String commandLine, String username, String passwordHash) {
        this(commandLine, null, username, passwordHash);
    }
}
=======
public class CommandRequest {
}
>>>>>>> be02c84d75bfe39fae5d05cae60c2a72262cf893
