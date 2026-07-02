package org.example.collectionClasses.commands;

import org.example.collectionClasses.app.managers.CommandResult;
import java.io.Serializable;
/**
 * Displays help information for all commands.
 */
public class HelpCommand implements Serializable {
    private static final long serialVersionUID = 1L;
    public CommandResult execute() {
        return new CommandResult("""
                Доступные команды:
                - help : вывести справку по доступным командам
                
                Команды для работы с подключением к серверу:
                - reconnect : ручное переподключение к серверу
                -
                
                Команды требующие владением правами на редактирование элемента:
                - update_id {element} : обновить значение элемента коллекции, id которого равен заданному
                - remove_by_id id : удалить элемент из коллекции по его id
                - clear : очистить коллекцию
                - remove_last : удалить последний элемент из коллекции
                - execute_script file_name : считать и исполнить скрипт из указанного файла. В скрипте содержатся команды в таком же виде, в котором их вводит пользователь в интерактивном режиме.
                
                Свободные команды для всех:
                - add : добавить новый элемент в коллекцию
                - info : вывести в стандартный поток вывода информацию о коллекции (тип, дата инициализации, количество элементов и т.д.)
                - show : вывести в стандартный поток вывода все элементы коллекции в строковом представлении
                - sort : сортировка коллекции по id
                - exit : завершить работу клиента
                - reorder : отсортировать коллекцию в порядке, обратном нынешнему
                - history : вывести последние 8 команд (без их аргументов)
                - sum_of_salary : вывести сумму значений поля salary для всех элементов коллекции
                - filter_less_than_end_date endDate : вывести элементы, значение поля endDate которых меньше заданного (2023-08-15T09:00+03:00)
                - print_field_descending_status : вывести значения поля status всех элементов в порядке убывания
                """);
    }
}