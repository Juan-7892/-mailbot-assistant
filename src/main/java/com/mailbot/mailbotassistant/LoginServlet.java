
package com.mailbot.mailbotassistant;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
/**
 * Servlet encargado de gestionar el inicio de sesión.
 * Verifica las credenciales del usuario y permite el acceso
 * a la aplicación cuando los datos son correctos.
 */
@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String correo = request.getParameter("correo");
        String contrasena = request.getParameter("contrasena");

        if (correo == null || contrasena == null
                || correo.isBlank() || contrasena.isBlank()) {

            response.sendRedirect(
                    request.getContextPath() + "/login.jsp?error=campos");
            return;
        }

        try {
            UsuarioDAO dao = new UsuarioDAO();

            Usuario usuario = dao.consultarPorCorreo(correo.trim());

            if (usuario == null) {
                response.sendRedirect(
                        request.getContextPath() + "/login.jsp?error=credenciales");
                return;
            }

            String hashIngresado = generarHash(contrasena);

            if (!hashIngresado.equals(usuario.getContrasenaHash())) {
                response.sendRedirect(
                        request.getContextPath() + "/login.jsp?error=credenciales");
                return;
            }

            if (!"activo".equals(usuario.getEstado())) {
                response.sendRedirect(
                        request.getContextPath() + "/login.jsp?error=inactivo");
                return;
            }

            HttpSession sesion = request.getSession();
            sesion.setAttribute("usuario", usuario);
            sesion.setAttribute("nombreUsuario", usuario.getNombre());
            sesion.setAttribute("rolUsuario", usuario.getRol());

            response.sendRedirect(
                    request.getContextPath() + "/inicio.jsp");

        } catch (NoSuchAlgorithmException e) {
            throw new ServletException(
                    "Error al verificar la contraseña.", e);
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
 