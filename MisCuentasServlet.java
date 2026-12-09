
package com.mailbot.mailbotassistant;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

@WebServlet("/MisCuentasServlet")
public class MisCuentasServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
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
            CuentaCorreoDAO dao = new CuentaCorreoDAO();

            // Consultar solamente las cuentas del usuario conectado
            List<CuentaCorreo> cuentas =
                    dao.consultarPorUsuario(usuario.getIdUsuario());

            request.setAttribute("cuentas", cuentas);

            // Mostrar la página de cuentas
            request.getRequestDispatcher("/cuentas.jsp")
                    .forward(request, response);

        } catch (Exception e) {
            throw new ServletException(
                    "Error al consultar las cuentas de correo.", e);
        }
    }
}
