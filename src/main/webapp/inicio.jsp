
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="com.mailbot.mailbotassistant.Usuario"%>

<%
    Usuario usuario = (Usuario) session.getAttribute("usuario");

    if (usuario == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Panel principal | MailBotAssistant</title>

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
            background: #172b4d;
            color: white;
            padding: 20px 6%;
            display: flex;
            justify-content: space-between;
            align-items: center;
            flex-wrap: wrap;
            gap: 15px;
        }

        .brand {
            font-size: 23px;
            font-weight: bold;
        }

        .user-info {
            font-size: 14px;
            text-align: right;
        }

        main {
            max-width: 1150px;
            margin: 45px auto;
            padding: 0 25px;
        }

        .welcome {
            background: linear-gradient(120deg, #2563eb, #4f46e5);
            color: white;
            padding: 40px;
            border-radius: 18px;
            box-shadow: 0 10px 25px rgba(37,99,235,.2);
        }

        .welcome h1 {
            margin-top: 0;
            font-size: 30px;
        }

        .welcome p {
            font-size: 16px;
            opacity: .9;
            line-height: 1.6;
        }

        .section-title {
            margin: 40px 0 20px;
            font-size: 22px;
        }

        .cards {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(220px, 1fr));
            gap: 20px;
        }

        .card {
            display: block;
            background: white;
            padding: 28px;
            border-radius: 15px;
            box-shadow: 0 4px 15px rgba(0,0,0,.05);
            transition: .2s;
            text-decoration: none;
            color: inherit;
        }

        .card:hover {
            transform: translateY(-4px);
            box-shadow: 0 8px 20px rgba(0,0,0,.10);
        }

        .card-icon {
            font-size: 32px;
            margin-bottom: 15px;
        }

        .card h3 {
            margin: 0 0 10px;
        }

        .card p {
            color: #64748b;
            font-size: 14px;
            line-height: 1.5;
        }

        .logout {
            color: white;
            background: #dc2626;
            padding: 10px 17px;
            border-radius: 8px;
            text-decoration: none;
            font-size: 13px;
            display: inline-block;
        }

        .logout:hover {
            background: #b91c1c;
        }

        footer {
            text-align: center;
            padding: 30px;
            color: #64748b;
            font-size: 13px;
        }

        @media (max-width: 600px) {
            header {
                align-items: flex-start;
                gap: 15px;
            }

            .user-info {
                text-align: left;
            }

            .welcome {
                padding: 25px;
            }

            .welcome h1 {
                font-size: 25px;
            }
        }
    </style>
</head>

<body>

<header>

    <div class="brand">
        📧 MailBotAssistant
    </div>

    <div class="user-info">

        <div>
            Bienvenido,
            <strong><%= usuario.getNombre() %></strong>
        </div>

        <div>
            <%= usuario.getRol() %>
        </div>

        <br>

        <a class="logout"
           href="<%= request.getContextPath() %>/CerrarSesionServlet">
            Cerrar sesión
        </a>

    </div>

</header>

<main>

    <section class="welcome">

        <h1>
            ¡Hola, <%= usuario.getNombre() %>! 👋
        </h1>

        <p>
            Bienvenido a tu asistente inteligente de gestión de correos.
            Organiza y administra tus mensajes desde un solo lugar.
        </p>

    </section>

    <h2 class="section-title">
        Panel de administración
    </h2>

    <section class="cards">

        <!-- MIS CORREOS -->

        <a class="card"
           href="<%= request.getContextPath() %>/MisCuentasServlet">

            <div class="card-icon">📨</div>

            <h3>Mis correos</h3>

            <p>
                Conecta tus cuentas y administra tus mensajes electrónicos.
            </p>

        </a>

        <!-- CLASIFICACIÓN -->

        <div class="card">

            <div class="card-icon">🏷️</div>

            <h3>Clasificación</h3>

            <p>
                Organiza tus correos según sus categorías.
            </p>

        </div>

        <!-- PRIORIDADES -->

        <div class="card">

            <div class="card-icon">⭐</div>

            <h3>Prioridades</h3>

            <p>
                Identifica los mensajes que requieren atención.
            </p>

        </div>

        <!-- NOTIFICACIONES -->

        <div class="card">

            <div class="card-icon">🔔</div>

            <h3>Notificaciones</h3>

            <p>
                Mantente informado sobre tus mensajes importantes.
            </p>

        </div>

    </section>

</main>

<footer>
    MailBotAssistant © 2026 - Sistema inteligente de gestión de correos
</footer>

</body>
</html>
