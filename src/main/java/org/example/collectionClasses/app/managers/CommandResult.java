package org.example.collectionClasses.app.managers;

<<<<<<< HEAD

import lombok.Getter;

import java.io.Serial;
import java.io.Serializable;

@Getter
public class CommandResult implements Serializable {
    // Геттеры
    private final String message;
    private final boolean success;
    private final Object data;  // Новое поле для произвольных данных
    @Serial
    private static final long serialVersionUID = 4L;  // Увеличиваем версию

    public CommandResult(String message, boolean success) {
        this(message, success, null);
    }

    public CommandResult(String message) {
        this(message, true, null);
    }

    // Новый конструктор с данными
    public CommandResult(String message, boolean success, Object data) {
        this.message = message;
        this.success = success;
        this.data = data;
    }

    // Конструктор специально для передачи данных
    public CommandResult(Object data) {
        this("", true, data);
    }

    // Проверка наличия данных
    public boolean hasData() {
        return data != null;
    }
}
=======
public class CommandResult {
}
>>>>>>> be02c84d75bfe39fae5d05cae60c2a72262cf893
