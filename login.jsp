
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Iniciar sesión | MailBotAssistant</title>

    <style>
        * {
            box-sizing: border-box;
        }

        body {
            margin: 0;
            min-height: 100vh;
            font-family: 'Segoe UI', Arial, sans-serif;
            background: linear-gradient(135deg, #101827, #172b4d);
            display: flex;
            justify-content: center;
            align-items: center;
            padding: 20px;
            color: #fff;
        }

        .login-container {
            width: 100%;
            max-width: 430px;
            background: #ffffff;
            color: #1e293b;
            padding: 42px 35px;
            border-radius: 20px;
            box-shadow: 0 20px 60px rgba(0,0,0,.3);
        }

        .logo {
            text-align: center;
            font-size: 34px;
            margin-bottom: 10px;
        }

        h1 {
            text-align: center;
            margin: 0;
            font-size: 27px;
        }

        .subtitle {
            text-align: center;
            color: #64748b;
            margin: 10px 0 30px;
            font-size: 14px;
        }

        .success {
            background: #dcfce7;
            color: #166534;
            padding: 12px;
            border-radius: 9px;
            font-size: 13px;
            margin-bottom: 20px;
            text-align: center;
        }

        label {
            display: block;
            font-weight: 600;
            margin-bottom: 8px;
            font-size: 14px;
        }

        input {
            width: 100%;
            padding: 14px;
            margin-bottom: 20px;
            border: 1px solid #cbd5e1;
            border-radius: 10px;
            font-size: 15px;
            outline: none;
            transition: .2s;
        }

        input:focus {
            border-color: #2563eb;
            box-shadow: 0 0 0 3px rgba(37,99,235,.12);
        }

        button {
            width: 100%;
            padding: 15px;
            border: none;
            border-radius: 10px;
            background: linear-gradient(135deg, #2563eb, #4f46e5);
            color: white;
            font-size: 16px;
            font-weight: 600;
            cursor: pointer;
            transition: .2s;
        }

        button:hover {
            transform: translateY(-2px);
            box-shadow: 0 8px 20px rgba(37,99,235,.3);
        }

        .register {
            text-align: center;
            margin-top: 25px;
            color: #64748b;
            font-size: 14px;
        }

        .register a {
            color: #2563eb;
            font-weight: 600;
            text-decoration: none;
        }

        .register a:hover {
            text-decoration: underline;
        }
    </style>
</head>

<body>

    <div class="login-container">

        <div class="logo">📧</div>

        <h1>Bienvenido de nuevo</h1>

        <p class="subtitle">
            Ingresa a tu cuenta de MailBotAssistant
        </p>

        
<%
    String registro = request.getParameter("registro");
    String error = request.getParameter("error");
%>

<% if ("exitoso".equals(registro)) { %>
    <div class="success">
        ¡Tu registro se realizó correctamente! Ya puedes iniciar sesión.
    </div>
<% } %>
<% if ("cerrada".equals(request.getParameter("sesion"))) { %>
    <div style="background:#dbeafe;color:#1e40af;padding:12px;border-radius:9px;margin-bottom:20px;text-align:center;">
        Has cerrado sesión correctamente.
    </div>
<% } %>

<% if ("credenciales".equals(error)) { %>
    <div style="background:#fee2e2;color:#b91c1c;padding:12px;border-radius:9px;margin-bottom:20px;text-align:center;">
        Correo o contraseña incorrectos.
    </div>
<% } %>

<% if ("campos".equals(error)) { %>
    <div style="background:#fee2e2;color:#b91c1c;padding:12px;border-radius:9px;margin-bottom:20px;text-align:center;">
        Completa todos los campos.
    </div>
<% } %>

<% if ("inactivo".equals(error)) { %>
    <div style="background:#fee2e2;color:#b91c1c;padding:12px;border-radius:9px;margin-bottom:20px;text-align:center;">
        Tu cuenta está inactiva. Contacta al administrador.
    </div>
<% } %>


        <form action="${pageContext.request.contextPath}/LoginServlet" method="post">

            <label for="correo">Correo electrónico</label>
            <input
                type="email"
                id="correo"
                name="correo"
                placeholder="ejemplo@correo.com"
                required>

            <label for="contrasena">Contraseña</label>
            <input
                type="password"
                id="contrasena"
                name="contrasena"
                placeholder="Ingresa tu contraseña"
                required>

            <button type="submit">
                Iniciar sesión
            </button>

        </form>

        <div class="register">
            ¿No tienes una cuenta?
            <a href="${pageContext.request.contextPath}/registro.jsp">
                Crear cuenta
            </a>
        </div>

    </div>

</body>
</html>
