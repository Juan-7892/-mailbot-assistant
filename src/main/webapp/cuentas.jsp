
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="com.mailbot.mailbotassistant.Usuario"%>
<%@page import="com.mailbot.mailbotassistant.CuentaCorreo"%>
<%@page import="java.util.List"%>

<%!
    private String escaparHTML(String texto) {
        if (texto == null) return "";

        return texto.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#39;");
    }
%>

<%
    Usuario usuario = (Usuario) session.getAttribute("usuario");

    if (usuario == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }

    String registro = request.getParameter("registro");
    String error = request.getParameter("error");
    String eliminado = request.getParameter("eliminado");

    List<CuentaCorreo> cuentas =
            (List<CuentaCorreo>) request.getAttribute("cuentas");
%>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Mis cuentas - MailBotAssistant</title>

    <style>
        * {
            box-sizing: border-box;
        }

        body {
            margin: 0;
            font-family: 'Segoe UI', Arial, sans-serif;
            background: #f1f5f9;
            color: #1e293b;
        }

        header {
            background: #0f172a;
            color: white;
            padding: 22px 7%;
            display: flex;
            justify-content: space-between;
            align-items: center;
            flex-wrap: wrap;
            gap: 15px;
        }

        header h2 {
            margin: 0;
        }

        header a {
            color: white;
            text-decoration: none;
            background: #334155;
            padding: 10px 17px;
            border-radius: 9px;
            transition: background 0.2s;
        }

        header a:hover {
            background: #475569;
        }

        .contenedor {
            max-width: 900px;
            margin: 45px auto;
            padding: 0 20px;
        }

        .encabezado {
            margin-bottom: 25px;
        }

        .encabezado h1 {
            font-size: 30px;
            margin-bottom: 8px;
        }

        .encabezado p {
            color: #64748b;
        }

        .tarjeta {
            background: white;
            padding: 30px;
            border-radius: 16px;
            box-shadow: 0 8px 25px rgba(0,0,0,0.05);
            margin-bottom: 25px;
        }

        .tarjeta h2 {
            margin-top: 0;
            margin-bottom: 8px;
        }

        .descripcion {
            color: #64748b;
            margin-bottom: 25px;
        }

        .grupo {
            margin-bottom: 19px;
        }

        label {
            display: block;
            font-weight: 600;
            margin-bottom: 8px;
        }

        input, select {
            width: 100%;
            padding: 13px;
            border: 1px solid #cbd5e1;
            border-radius: 9px;
            font-size: 15px;
            outline: none;
        }

        input:focus, select:focus {
            border-color: #2563eb;
        }

        .boton {
            width: 100%;
            padding: 14px;
            background: #2563eb;
            border: none;
            border-radius: 9px;
            color: white;
            font-size: 16px;
            font-weight: bold;
            cursor: pointer;
            transition: background 0.2s;
        }

        .boton:hover {
            background: #1d4ed8;
        }

        .mensaje {
            padding: 14px;
            border-radius: 9px;
            margin-bottom: 20px;
            text-align: center;
        }

        .success {
            background: #dcfce7;
            color: #166534;
        }

        .error {
            background: #fee2e2;
            color: #b91c1c;
        }

        .nota {
            margin-top: 20px;
            padding: 14px;
            background: #eff6ff;
            color: #1e40af;
            border-radius: 9px;
            font-size: 14px;
        }

        .cuenta {
            border: 1px solid #e2e8f0;
            border-radius: 12px;
            padding: 20px;
            margin-top: 15px;
            display: flex;
            justify-content: space-between;
            align-items: center;
            gap: 15px;
            flex-wrap: wrap;
        }

        .cuenta h3 {
            margin: 0 0 7px;
        }

        .cuenta p {
            margin: 5px 0;
            color: #64748b;
        }

        .estado {
            padding: 7px 13px;
            border-radius: 20px;
            font-size: 13px;
            font-weight: bold;
        }

        .inactiva {
            background: #fef3c7;
            color: #92400e;
        }

        .activa {
            background: #dcfce7;
            color: #166534;
        }

        .acciones {
            display: flex;
            align-items: center;
            gap: 12px;
        }

        .form-eliminar {
            margin: 0;
        }

        .btn-eliminar {
            background: #dc2626;
            color: white;
            border: none;
            padding: 10px 16px;
            border-radius: 8px;
            font-weight: bold;
            cursor: pointer;
            transition: background 0.2s;
        }

        .btn-eliminar:hover {
            background: #b91c1c;
        }

        .vacio {
            text-align: center;
            padding: 25px;
            color: #64748b;
            background: #f8fafc;
            border-radius: 10px;
        }

        footer {
            text-align: center;
            color: #94a3b8;
            padding: 30px;
        }

        @media (max-width: 600px) {
            .contenedor {
                margin: 25px auto;
            }

            .tarjeta {
                padding: 20px;
            }

            .encabezado h1 {
                font-size: 25px;
            }

            .cuenta {
                align-items: flex-start;
            }

            .acciones {
                width: 100%;
                justify-content: space-between;
            }
        }
    </style>
</head>

<body>

<header>
    <h2>📧 MailBotAssistant</h2>

    <a href="<%= request.getContextPath() %>/inicio.jsp">
        Volver al panel
    </a>
</header>

<main class="contenedor">

    <div class="encabezado">
        <h1>Mis cuentas de correo</h1>
        <p>Administra tus diferentes cuentas desde un solo lugar.</p>
    </div>

    <!-- FORMULARIO PARA AGREGAR CUENTAS -->

    <section class="tarjeta">

        <h2>➕ Conectar nueva cuenta</h2>

        <p class="descripcion">
            Completa los datos de configuración de tu cuenta de correo.
        </p>

        <% if ("exitoso".equals(registro)) { %>
            <div class="mensaje success">
                ¡Cuenta registrada correctamente!
            </div>
        <% } %>

        <% if ("exitoso".equals(eliminado)) { %>
            <div class="mensaje success">
                ¡La cuenta de correo fue eliminada correctamente!
            </div>
        <% } %>

        <% if ("campos".equals(error)) { %>
            <div class="mensaje error">
                Completa todos los campos.
            </div>
        <% } %>

        <% if ("correo".equals(error)) { %>
            <div class="mensaje error">
                Introduce una dirección de correo válida.
            </div>
        <% } %>

        <% if ("configuracion".equals(error)) { %>
            <div class="mensaje error">
                Este proveedor requiere configurar sus servidores manualmente.
            </div>
        <% } %>

        <% if ("guardar".equals(error)) { %>
            <div class="mensaje error">
                No se pudo registrar la cuenta. Verifica si ya está registrada.
            </div>
        <% } %>

        <% if ("eliminar".equals(error)) { %>
            <div class="mensaje error">
                No se pudo eliminar la cuenta. Verifica que exista y que te pertenezca.
            </div>
        <% } %>

        <form action="<%= request.getContextPath() %>/CuentaCorreoServlet"
              method="post">

            <div class="grupo">
                <label for="nombreCuenta">Nombre de la cuenta</label>

                <input
                    type="text"
                    id="nombreCuenta"
                    name="nombreCuenta"
                    placeholder="Ej. Correo personal"
                    maxlength="100"
                    required>
            </div>

            <div class="grupo">
                <label for="correo">Dirección de correo electrónico</label>

                <input
                    type="email"
                    id="correo"
                    name="correo"
                    placeholder="usuario@ejemplo.com"
                    maxlength="150"
                    required>
            </div>

            <div class="grupo">
                <label for="proveedor">Proveedor de correo</label>

                <select id="proveedor" name="proveedor" required>
                    <option value="">Selecciona un proveedor</option>
                    <option value="Gmail">Gmail</option>
                    <option value="Outlook">Outlook / Hotmail</option>
                    <option value="Yahoo">Yahoo</option>
                    <option value="iCloud">iCloud</option>
                    <option value="Otro">Otro proveedor</option>
                </select>
            </div>

            <div class="nota">
                🔒 Tus credenciales se manejarán mediante un sistema
                de autenticación seguro. No introduzcas contraseñas
                en este formulario.
            </div>

            <br>

            <button type="submit" class="boton">
                Conectar cuenta
            </button>

        </form>

    </section>

    <!-- LISTADO DE CUENTAS REGISTRADAS -->

    <section class="tarjeta">

        <h2>📬 Cuentas registradas</h2>

        <p class="descripcion">
            Aquí puedes consultar las cuentas asociadas a tu usuario.
        </p>

        <% if (cuentas == null) { %>

            <div class="vacio">
                Para consultar tus cuentas, primero debemos acceder
                al listado mediante el servlet.
            </div>

        <% } else if (cuentas.isEmpty()) { %>

            <div class="vacio">
                Todavía no tienes cuentas registradas.
            </div>

        <% } else { %>

            <% for (CuentaCorreo cuenta : cuentas) { %>

                <div class="cuenta">

                    <div>
                        <h3>
                            📧 <%= escaparHTML(cuenta.getNombreCuenta()) %>
                        </h3>

                        <p>
                            <%= escaparHTML(cuenta.getCorreoElectronico()) %>
                        </p>

                        <p>
                            Proveedor:
                            <%= escaparHTML(cuenta.getProveedor()) %>
                        </p>
                    </div>

                    <div class="acciones">

                        <span class="estado <%= "activa".equals(cuenta.getEstado()) ? "activa" : "inactiva" %>">
                            <%= escaparHTML(cuenta.getEstado()) %>
                        </span>

                        <form class="form-eliminar"
                              action="<%= request.getContextPath() %>/EliminarCuentaServlet"
                              method="post"
                              onsubmit="return confirm('¿Estás seguro de que deseas eliminar esta cuenta de correo?');">

                            <input type="hidden"
                                   name="idCuenta"
                                   value="<%= cuenta.getIdCuenta() %>">

                            <button type="submit" class="btn-eliminar">
                                🗑️ Eliminar
                            </button>

                        </form>

                    </div>

                </div>

            <% } %>

        <% } %>

    </section>

</main>

<footer>
    MailBotAssistant © 2026
</footer>

</body>
</html>
