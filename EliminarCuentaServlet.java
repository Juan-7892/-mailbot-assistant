
package com.mailbot.mailbotassistant;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/EliminarCuentaServlet")
public class EliminarCuentaServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession sesion = request.getSession(false);

        // Verificar que el usuario haya iniciado sesión
        if (sesion == null || sesion.getAttribute("usuario") == null) {
            response.sendRedirect(
                    request.getContextPath() + "/login.jsp");
            return;
        }

        Usuario usuario = (Usuario) sesion.getAttribute("usuario");

        try {
            // Obtener el identificador de la cuenta
            String idTexto = request.getParameter("idCuenta");

            if (idTexto == null || idTexto.trim().isEmpty()) {
                response.sendRedirect(
                        request.getContextPath()
                        + "/MisCuentasServlet?error=eliminar");
                return;
            }

            int idCuenta = Integer.parseInt(idTexto);

            if (idCuenta <= 0) {
                response.sendRedirect(
                        request.getContextPath()
                        + "/MisCuentasServlet?error=eliminar");
                return;
            }

            // Eliminar únicamente si la cuenta pertenece al usuario
            CuentaCorreoDAO dao = new CuentaCorreoDAO();

            boolean eliminado = dao.eliminar(
                    idCuenta,
                    usuario.getIdUsuario()
            );

            if (eliminado) {
                response.sendRedirect(
                        request.getContextPath()
                        + "/MisCuentasServlet?eliminado=exitoso");
            } else {
                response.sendRedirect(
                        request.getContextPath()
                        + "/MisCuentasServlet?error=eliminar");
            }

        } catch (NumberFormatException e) {

            response.sendRedirect(
                    request.getContextPath()
                    + "/MisCuentasServlet?error=eliminar");

        } catch (Exception e) {

            throw new ServletException(
                    "Error al eliminar la cuenta de correo.", e);
        }
    }
}
