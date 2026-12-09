
package com.mailbot.mailbotassistant;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    private static final String URL =
            "jdbc:mysql://localhost:3306/mailbot_assistant";

    private static final String USUARIO = "root";

    public static Connection conectar() {

        String password = System.getenv("MAILBOT_DB_PASSWORD");

        if (password == null || password.isEmpty()) {
            System.out.println(
                    "No se ha configurado la contraseña de MySQL.");
            return null;
        }

        // Comprobar que Tomcat pueda cargar el controlador MySQL.
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println(
                    "Controlador JDBC de MySQL cargado correctamente.");

        } catch (ClassNotFoundException e) {
            System.out.println(
                    "ERROR: Tomcat no encuentra el controlador JDBC de MySQL.");
            e.printStackTrace();
            return null;
        }

        // Intentar conectar con la base de datos.
        try {
            Connection conexion =
                    DriverManager.getConnection(URL, USUARIO, password);

            System.out.println("Conexión exitosa a MySQL");

            return conexion;

        } catch (SQLException e) {
            System.out.println(
                    "Error de conexión con MySQL: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
}
