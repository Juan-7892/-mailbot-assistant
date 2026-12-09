
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>MailBotAssistant</title>

    <style>
        body {
            margin: 0;
            font-family: Arial, sans-serif;
            background: #f1f5f9;
            color: #1e293b;
        }

        header {
            background: #1e3a8a;
            color: white;
            padding: 25px;
            text-align: center;
        }

        main {
            max-width: 700px;
            margin: 70px auto;
            padding: 35px;
            background: white;
            border-radius: 12px;
            text-align: center;
            box-shadow: 0 4px 15px #00000015;
        }

        h2 {
            color: #1e3a8a;
        }

        p {
            line-height: 1.6;
        }

        .button {
            display: inline-block;
            margin-top: 20px;
            padding: 12px 25px;
            background: #2563eb;
            color: white;
            text-decoration: none;
            border-radius: 7px;
            transition: .2s;
        }

        .button:hover {
            background: #1d4ed8;
            transform: translateY(-2px);
        }
    </style>
</head>

<body>

    <header>
        <h1>MailBotAssistant</h1>
        <p>Asistente inteligente para la gestión de correos</p>
    </header>

    <main>
        <h2>¡Bienvenido a MailBot!</h2>

        <p>
            Administra tus correos electrónicos,
            organiza tus mensajes y mejora tu productividad
            desde una sola plataforma.
        </p>

        <a href="${pageContext.request.contextPath}/login.jsp"
           class="button">
            Ingresar al sistema
        </a>
    </main>

</body>
</html>
