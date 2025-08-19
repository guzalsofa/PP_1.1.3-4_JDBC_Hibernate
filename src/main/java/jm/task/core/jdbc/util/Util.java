package jm.task.core.jdbc.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Util {
    // реализуйте настройку соеденения с БД
    private  Util() {
    }
    private static final String URl = "jdbc:mysql://localhost:3306/users_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    public static final String USERNAME ="app";
    public static final String PASSWORD ="app";
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URl,USERNAME,PASSWORD);
    }
}
