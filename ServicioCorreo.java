
package com.mailbot.mailbotassistant;

import jakarta.mail.Folder;
import jakarta.mail.Session;
import jakarta.mail.Store;

import java.util.Properties;

public class ServicioCorreo {

    /**
     * Comprueba la conexión IMAP de una cuenta.
     */
    public boolean probarConexionIMAP(
            CuentaCorreo cuenta,
            String correo,
            String credencial) {

        Properties propiedades = new Properties();

        propiedades.put("mail.store.protocol", "imaps");
        propiedades.put("mail.imaps.host", cuenta.getServidorImap());
        propiedades.put("mail.imaps.port",
                String.valueOf(cuenta.getPuertoImap()));
        propiedades.put("mail.imaps.ssl.enable", "true");
        propiedades.put("mail.imaps.connectiontimeout", "10000");
        propiedades.put("mail.imaps.timeout", "10000");

        Session sesion = Session.getInstance(propiedades);

        try (Store almacen = sesion.getStore("imaps")) {

            almacen.connect(
                    cuenta.getServidorImap(),
                    cuenta.getPuertoImap(),
                    correo,
                    credencial
            );

            return almacen.isConnected();

        } catch (Exception e) {
            System.err.println(
                    "Error al conectar con el servidor IMAP: "
                    + e.getMessage());

            return false;
        }
    }

    /**
     * Consulta la cantidad de mensajes de la bandeja de entrada.
     */
    public int consultarCantidadCorreos(
            CuentaCorreo cuenta,
            String correo,
            String credencial) {

        Properties propiedades = new Properties();

        propiedades.put("mail.store.protocol", "imaps");
        propiedades.put("mail.imaps.host", cuenta.getServidorImap());
        propiedades.put("mail.imaps.port",
                String.valueOf(cuenta.getPuertoImap()));
        propiedades.put("mail.imaps.ssl.enable", "true");

        Session sesion = Session.getInstance(propiedades);

        try (Store almacen = sesion.getStore("imaps")) {

            almacen.connect(
                    cuenta.getServidorImap(),
                    cuenta.getPuertoImap(),
                    correo,
                    credencial
            );

            Folder bandejaEntrada = almacen.getFolder("INBOX");

            bandejaEntrada.open(Folder.READ_ONLY);

            try {
                return bandejaEntrada.getMessageCount();
            } finally {
                bandejaEntrada.close(false);
            }

        } catch (Exception e) {
            System.err.println(
                    "Error al consultar correos: "
                    + e.getMessage());

            return -1;
        }
    }
}
