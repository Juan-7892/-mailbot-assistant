
package com.mailbot.mailbotassistant;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {

    // Registrar un usuario
    public boolean insertar(Usuario usuario) {

        String sql = "INSERT INTO usuarios "
                + "(nombre, correo_electronico, contrasena_hash, rol, estado) "
                + "VALUES (?, ?, ?, ?, ?)";

        Connection conexion = ConexionBD.conectar();

        if (conexion == null) {
            return false;
        }

        try (conexion;
             PreparedStatement ps = conexion.prepareStatement(
                     sql, PreparedStatement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getCorreoElectronico());
            ps.setString(3, usuario.getContrasenaHash());
            ps.setString(4, usuario.getRol());
            ps.setString(5, usuario.getEstado());

            int filas = ps.executeUpdate();

            if (filas > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        usuario.setIdUsuario(rs.getInt(1));
                    }
                }
                return true;
            }

            return false;

        } catch (SQLException e) {
            System.out.println("Error al insertar usuario: "
                    + e.getMessage());
            return false;
        }
    }

    // Consultar todos los usuarios
    public List<Usuario> consultarTodos() {

        List<Usuario> lista = new ArrayList<>();
        String sql = "SELECT * FROM usuarios ORDER BY id_usuario";

        Connection conexion = ConexionBD.conectar();

        if (conexion == null) {
            return lista;
        }

        try (conexion;
             PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Usuario usuario = new Usuario();

                usuario.setIdUsuario(rs.getInt("id_usuario"));
                usuario.setNombre(rs.getString("nombre"));
                usuario.setCorreoElectronico(
                        rs.getString("correo_electronico"));
                usuario.setContrasenaHash(
                        rs.getString("contrasena_hash"));
                usuario.setRol(rs.getString("rol"));
                usuario.setEstado(rs.getString("estado"));

                lista.add(usuario);
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar usuarios: "
                    + e.getMessage());
        }

        return lista;
    }

    // Consultar un usuario por su ID
    public Usuario consultarPorId(int idUsuario) {

        String sql = "SELECT * FROM usuarios WHERE id_usuario = ?";
        Connection conexion = ConexionBD.conectar();

        if (conexion == null) {
            return null;
        }

        try (conexion;
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, idUsuario);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Usuario usuario = new Usuario();

                    usuario.setIdUsuario(rs.getInt("id_usuario"));
                    usuario.setNombre(rs.getString("nombre"));
                    usuario.setCorreoElectronico(
                            rs.getString("correo_electronico"));
                    usuario.setContrasenaHash(
                            rs.getString("contrasena_hash"));
                    usuario.setRol(rs.getString("rol"));
                    usuario.setEstado(rs.getString("estado"));

                    return usuario;
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar usuario: "
                    + e.getMessage());
        }

        return null;
    }

    // Consultar un usuario por su correo
    public Usuario consultarPorCorreo(String correo) {

        String sql = "SELECT * FROM usuarios WHERE correo_electronico = ?";

        try (Connection conexion = ConexionBD.conectar()) {

            if (conexion == null) {
                return null;
            }

            try (PreparedStatement ps = conexion.prepareStatement(sql)) {
                ps.setString(1, correo);

                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        Usuario usuario = new Usuario();

                        usuario.setIdUsuario(rs.getInt("id_usuario"));
                        usuario.setNombre(rs.getString("nombre"));
                        usuario.setCorreoElectronico(
                                rs.getString("correo_electronico"));
                        usuario.setContrasenaHash(
                                rs.getString("contrasena_hash"));
                        usuario.setRol(rs.getString("rol"));
                        usuario.setEstado(rs.getString("estado"));

                        return usuario;
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar usuario por correo: "
                    + e.getMessage());
            e.printStackTrace();
        }

        return null;
    }

    // Actualizar un usuario
    public boolean actualizar(Usuario usuario) {

        String sql = "UPDATE usuarios SET nombre = ?, "
                + "correo_electronico = ?, contrasena_hash = ?, "
                + "rol = ?, estado = ? WHERE id_usuario = ?";

        Connection conexion = ConexionBD.conectar();

        if (conexion == null) {
            return false;
        }

        try (conexion;
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getCorreoElectronico());
            ps.setString(3, usuario.getContrasenaHash());
            ps.setString(4, usuario.getRol());
            ps.setString(5, usuario.getEstado());
            ps.setInt(6, usuario.getIdUsuario());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al actualizar usuario: "
                    + e.getMessage());
            return false;
        }
    }

    // Eliminar un usuario
    public boolean eliminar(int idUsuario) {

        String sql = "DELETE FROM usuarios WHERE id_usuario = ?";
        Connection conexion = ConexionBD.conectar();

        if (conexion == null) {
            return false;
        }

        try (conexion;
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, idUsuario);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al eliminar usuario: "
                    + e.getMessage());
            return false;
        }
    }
}
