package com.mailbot.mailbotassistant;

import java.sql.Connection;

public class MailBotAssistant {

    public static void main(String[] args) {

        Connection conexion = ConexionBD.conectar();

        if (conexion != null) {
            System.out.println("MailBot conectado correctamente");
        } else {
            System.out.println("No se pudo conectar a MySQL");
        }
    }
}

