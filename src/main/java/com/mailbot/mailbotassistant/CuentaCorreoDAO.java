
package com.mailbot.mailbotassistant;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CuentaCorreoDAO {

    // Registrar una cuenta de correo
    public boolean insertar(CuentaCorreo cuenta) {

        String sql = "INSERT INTO cuentas_correo "
                + "(id_usuario, nombre_cuenta, correo_electronico, "
                + "proveedor, servidor_imap, puerto_imap, "
                + "servidor_smtp, puerto_smtp, metodo_autenticacion, estado) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, cuenta.getIdUsuario());
            ps.setString(2, cuenta.getNombreCuenta());
            ps.setString(3, cuenta.getCorreoElectronico());
            ps.setString(4, cuenta.getProveedor());
            ps.setString(5, cuenta.getServidorImap());
            ps.setInt(6, cuenta.getPuertoImap());
            ps.setString(7, cuenta.getServidorSmtp());
            ps.setInt(8, cuenta.getPuertoSmtp());
            ps.setString(9, cuenta.getMetodoAutenticacion());
            ps.setString(10, cuenta.getEstado());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Consultar todas las cuentas de un usuario
    public List<CuentaCorreo> consultarPorUsuario(int idUsuario) {

        List<CuentaCorreo> cuentas = new ArrayList<>();

        String sql = "SELECT * FROM cuentas_correo "
                + "WHERE id_usuario = ? ORDER BY fecha_creacion DESC";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, idUsuario);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    CuentaCorreo cuenta = new CuentaCorreo();

                    cuenta.setIdCuenta(rs.getInt("id_cuenta"));
                    cuenta.setIdUsuario(rs.getInt("id_usuario"));
                    cuenta.setNombreCuenta(rs.getString("nombre_cuenta"));
                    cuenta.setCorreoElectronico(
                            rs.getString("correo_electronico"));
                    cuenta.setProveedor(rs.getString("proveedor"));
                    cuenta.setServidorImap(rs.getString("servidor_imap"));
                    cuenta.setPuertoImap(rs.getInt("puerto_imap"));
                    cuenta.setServidorSmtp(rs.getString("servidor_smtp"));
                    cuenta.setPuertoSmtp(rs.getInt("puerto_smtp"));
                    cuenta.setMetodoAutenticacion(
                            rs.getString("metodo_autenticacion"));
                    cuenta.setEstado(rs.getString("estado"));

                    cuentas.add(cuenta);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return cuentas;
    }

    // Consultar una cuenta por su identificador
    public CuentaCorreo consultarPorId(int idCuenta, int idUsuario) {

        String sql = "SELECT * FROM cuentas_correo "
                + "WHERE id_cuenta = ? AND id_usuario = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, idCuenta);
            ps.setInt(2, idUsuario);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    CuentaCorreo cuenta = new CuentaCorreo();

                    cuenta.setIdCuenta(rs.getInt("id_cuenta"));
                    cuenta.setIdUsuario(rs.getInt("id_usuario"));
                    cuenta.setNombreCuenta(rs.getString("nombre_cuenta"));
                    cuenta.setCorreoElectronico(
                            rs.getString("correo_electronico"));
                    cuenta.setProveedor(rs.getString("proveedor"));
                    cuenta.setServidorImap(rs.getString("servidor_imap"));
                    cuenta.setPuertoImap(rs.getInt("puerto_imap"));
                    cuenta.setServidorSmtp(rs.getString("servidor_smtp"));
                    cuenta.setPuertoSmtp(rs.getInt("puerto_smtp"));
                    cuenta.setMetodoAutenticacion(
                            rs.getString("metodo_autenticacion"));
                    cuenta.setEstado(rs.getString("estado"));

                    return cuenta;
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // Eliminar una cuenta perteneciente al usuario
    public boolean eliminar(int idCuenta, int idUsuario) {

        String sql = "DELETE FROM cuentas_correo "
                + "WHERE id_cuenta = ? AND id_usuario = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, idCuenta);
            ps.setInt(2, idUsuario);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
