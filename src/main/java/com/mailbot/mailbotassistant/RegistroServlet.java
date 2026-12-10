
package com.mailbot.mailbotassistant;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
/**
 * Servlet encargado de gestionar el registro de usuarios.
 * Recibe los datos del formulario, procesa la solicitud
 * y registra la información del nuevo usuario.
 */
@WebServlet("/RegistroServlet")
public class RegistroServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String nombre = request.getParameter("nombre");
        String correo = request.getParameter("correo");
        String contrasena = request.getParameter("contrasena");
        String confirmar = request.getParameter("confirmar");

        if (nombre == null || correo == null
                || contrasena == null || confirmar == null
                || nombre.isBlank() || correo.isBlank()
                || contrasena.isBlank() || confirmar.isBlank()) {

            response.sendError(400, "Todos los campos son obligatorios.");
            return;
        }

        if (!contrasena.equals(confirmar)) {
            response.sendError(400, "Las contraseñas no coinciden.");
            return;
        }

        if (contrasena.length() < 8) {
            response.sendError(400,
                    "La contraseña debe tener al menos 8 caracteres.");
            return;
        }

        try {
            Usuario usuario = new Usuario();

            usuario.setNombre(nombre.trim());
            usuario.setCorreoElectronico(correo.trim());
            usuario.setContrasenaHash(generarHash(contrasena));
            usuario.setRol("usuario");
            usuario.setEstado("activo");

            UsuarioDAO dao = new UsuarioDAO();

            if (dao.insertar(usuario)) {
                response.sendRedirect(
                        request.getContextPath() + "/login.jsp?registro=exitoso");
            } else {
                response.sendError(500,
                        "No se pudo registrar el usuario. Verifica los datos.");
            }

        } catch (NoSuchAlgorithmException e) {
            throw new ServletException(
                    "Error al procesar la contraseña.", e);
        }
    }

    private String generarHash(String contrasena)
            throws NoSuchAlgorithmException {

        MessageDigest digest = MessageDigest.getInstance("SHA-256");

        byte[] hash = digest.digest(
                contrasena.getBytes(StandardCharsets.UTF_8));

        StringBuilder hexadecimal = new StringBuilder();

        for (byte b : hash) {
            hexadecimal.append(String.format("%02x", b & 0xff));
        }

        return hexadecimal.toString();
    }
}
