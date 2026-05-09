package com.techglobal.connection;

import java.sql.Connection;
import java.sql.DriverManager;

public class MySQLConnection {

    // ── Ajusta usuario y contraseña según tu entorno ──
    private static final String URL  = "jdbc:mysql://localhost:3306/techglobal?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String USER = "root";
    private static final String PASS = "";

    public static Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
