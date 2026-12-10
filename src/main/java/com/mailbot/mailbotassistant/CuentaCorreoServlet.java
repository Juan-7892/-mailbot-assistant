
package com.mailbot.mailbotassistant;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.Locale;
/**
 * Servlet encargado de gestionar las cuentas de correo electrónico.
 * Procesa las solicitudes relacionadas con el registro,
 * consulta y administración de las cuentas del usuario.
 */
@WebServlet("/CuentaCorreoServlet")
public class CuentaCorreoServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        HttpSession sesion = request.getSession(false);

        if (sesion == null || sesion.getAttribute("usuario") == null) {
            response.sendRedirect(
                    request.getContextPath() + "/login.jsp");
            return;
        }

        Usuario usuario = (Usuario) sesion.getAttribute("usuario");

        String nombreCuenta = request.getParameter("nombreCuenta");
        String correo = request.getParameter("correo");
        String proveedor = request.getParameter("proveedor");

        if (nombreCuenta == null || correo == null || proveedor == null
                || nombreCuenta.isBlank()
                || correo.isBlank() || proveedor.isBlank()) {

            response.sendRedirect(
                    request.getContextPath() + "/MisCuentasServlet?error=campos");
            return;
        }

        correo = correo.trim().toLowerCase(Locale.ROOT);
        nombreCuenta = nombreCuenta.trim();

        if (!correo.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {
            response.sendRedirect(
                    request.getContextPath() + "/MisCuentasServlet?error=correo");
            return;
        }

        CuentaCorreo cuenta = new CuentaCorreo();

        cuenta.setIdUsuario(usuario.getIdUsuario());
        cuenta.setNombreCuenta(nombreCuenta);
        cuenta.setCorreoElectronico(correo);
        cuenta.setProveedor(proveedor);
        cuenta.setMetodoAutenticacion("PENDIENTE");
        cuenta.setEstado("inactiva");

        if ("Gmail".equals(proveedor)) {

            cuenta.setServidorImap("imap.gmail.com");
            cuenta.setPuertoImap(993);
            cuenta.setServidorSmtp("smtp.gmail.com");
            cuenta.setPuertoSmtp(465);

        } else if ("Outlook".equals(proveedor)) {

            cuenta.setServidorImap("outlook.office365.com");
            cuenta.setPuertoImap(993);
            cuenta.setServidorSmtp("smtp.office365.com");
            cuenta.setPuertoSmtp(587);

        } else if ("Yahoo".equals(proveedor)) {

            cuenta.setServidorImap("imap.mail.yahoo.com");
            cuenta.setPuertoImap(993);
            cuenta.setServidorSmtp("smtp.mail.yahoo.com");
            cuenta.setPuertoSmtp(465);

        } else if ("iCloud".equals(proveedor)) {

            cuenta.setServidorImap("imap.mail.me.com");
            cuenta.setPuertoImap(993);
            cuenta.setServidorSmtp("smtp.mail.me.com");
            cuenta.setPuertoSmtp(587);

        } else {

            response.sendRedirect(
                    request.getContextPath() + "/MisCuentasServlet?error=configuracion");
            return;
        }

        CuentaCorreoDAO dao = new CuentaCorreoDAO();

        if (dao.insertar(cuenta)) {

            response.sendRedirect(
                    request.getContextPath() + "/MisCuentasServlet?registro=exitoso");

        } else {

            response.sendRedirect(
                    request.getContextPath() + "/MisCuentasServlet?error=guardar");
        }
    }
}
