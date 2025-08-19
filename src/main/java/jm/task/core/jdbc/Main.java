package jm.task.core.jdbc;

import jm.task.core.jdbc.dao.UserDaoJDBCImpl;
import jm.task.core.jdbc.service.UserServiceImpl;

public class Main {
    public static void main(String[] args) {
        UserServiceImpl userService = new UserServiceImpl();
        userService.createUsersTable();
        userService.saveUser("Ivan", "Ivanov", (byte) 21);
        System.out.println("User с именем - Иван добавлен в базу данных");
        userService.saveUser("Elena", "Petrova", (byte) 38);
        System.out.println("User с именем - Елена добавлен в базу данных");
        userService.saveUser("Anna", "Sidorova", (byte) 27);
        System.out.println("User с именем - Анна добавлен в базу данных");
        userService.saveUser("Dmitriy", "Bilan", (byte) 35);
        System.out.println("User с именем - Дмитрий добавлен в базу данных");
        userService.getAllUsers().forEach(System.out::println);
        userService.cleanUsersTable();
        userService.dropUsersTable();

    }
}
