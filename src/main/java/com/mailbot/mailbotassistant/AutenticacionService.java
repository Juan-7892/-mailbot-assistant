
package com.mailbot.mailbotassistant;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Map;

/**
 * Servicio web encargado del registro y autenticación
 * de usuarios de MailBotAssistant mediante solicitudes JSON.
 */
@WebServlet("/api/autenticacion/*")
public class AutenticacionService extends HttpServlet {

    private final ObjectMapper mapper = new ObjectMapper();

    /**
     * Procesa las solicitudes POST de registro e inicio de sesión.
     */
    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        String ruta = request.getPathInfo();

        try {
            JsonNode datos = mapper.readTree(request.getInputStream());

            if ("/registro".equals(ruta)) {
                registrarUsuario(datos, response);

            } else if ("/login".equals(ruta)) {
                iniciarSesion(datos, response);

            } else {
                enviarRespuesta(response, 404,
                        "Servicio no encontrado.");
            }

        } catch (IOException e) {
            enviarRespuesta(response, 400,
                    "Los datos JSON no son válidos.");
        }
    }

    /**
     * Registra un nuevo usuario utilizando UsuarioDAO.
     */
    private void registrarUsuario(JsonNode datos,
            HttpServletResponse response) throws IOException {

        String nombre = obtenerDato(datos, "nombre");
        String correo = obtenerDato(datos, "correo");
        String contrasena = obtenerDato(datos, "contrasena");

        if (nombre == null || correo == null || contrasena == null
                || nombre.isBlank() || correo.isBlank()
                || contrasena.isBlank()) {

            enviarRespuesta(response, 400,
                    "Todos los campos son obligatorios.");
            return;
        }

        if (contrasena.length() < 8) {
            enviarRespuesta(response, 400,
                    "La contraseña debe tener al menos 8 caracteres.");
            return;
        }

        UsuarioDAO dao = new UsuarioDAO();

        // Comprobar que el correo no esté registrado.
        if (dao.consultarPorCorreo(correo.trim()) != null) {
            enviarRespuesta(response, 409,
                    "El correo ya está registrado.");
            return;
        }

        try {
            Usuario usuario = new Usuario();

            usuario.setNombre(nombre.trim());
            usuario.setCorreoElectronico(correo.trim());
            usuario.setContrasenaHash(generarHash(contrasena));
            usuario.setRol("usuario");
            usuario.setEstado("activo");

            // Guardar el nuevo usuario en la base de datos.
            if (dao.insertar(usuario)) {
                enviarRespuesta(response, 201,
                        "Registro satisfactorio.");
            } else {
                enviarRespuesta(response, 500,
                        "No se pudo registrar el usuario.");
            }

        } catch (NoSuchAlgorithmException e) {
            enviarRespuesta(response, 500,
                    "Error al procesar la contraseña.");
        }
    }

    /**
     * Verifica las credenciales de un usuario registrado.
     */
    private void iniciarSesion(JsonNode datos,
            HttpServletResponse response) throws IOException {

        String correo = obtenerDato(datos, "correo");
        String contrasena = obtenerDato(datos, "contrasena");

        if (correo == null || contrasena == null
                || correo.isBlank() || contrasena.isBlank()) {

            enviarRespuesta(response, 400,
                    "Error en la autenticación.");
            return;
        }

        UsuarioDAO dao = new UsuarioDAO();

        // Buscar al usuario mediante su correo electrónico.
        Usuario usuario = dao.consultarPorCorreo(correo.trim());

        if (usuario == null) {
            enviarRespuesta(response, 401,
                    "Error en la autenticación.");
            return;
        }

        try {
            String hashIngresado = generarHash(contrasena);

            // Comparar la contraseña ingresada con el hash almacenado.
            boolean coincide = MessageDigest.isEqual(
                    hashIngresado.getBytes(StandardCharsets.UTF_8),
                    usuario.getContrasenaHash().getBytes(StandardCharsets.UTF_8)
            );

            if (coincide && "activo".equals(usuario.getEstado())) {
                enviarRespuesta(response, 200,
                        "Autenticación satisfactoria.");
            } else {
                enviarRespuesta(response, 401,
                        "Error en la autenticación.");
            }

        } catch (NoSuchAlgorithmException e) {
            enviarRespuesta(response, 500,
                    "Error al verificar la contraseña.");
        }
    }

    /**
     * Obtiene un dato de texto del objeto JSON recibido.
     */
    private String obtenerDato(JsonNode datos, String campo) {

        JsonNode valor = datos.get(campo);

        if (valor == null || valor.isNull() || !valor.isTextual()) {
            return null;
        }

        return valor.asText();
    }

    /**
     * Genera el hash SHA-256 de la contraseña.
     * Se utiliza el mismo algoritmo que los formularios existentes.
     */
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

    /**
     * Construye y envía la respuesta JSON del servicio web.
     */
    private void enviarRespuesta(HttpServletResponse response,
            int codigo, String mensaje) throws IOException {

        response.setStatus(codigo);

        Map<String, String> resultado = new HashMap<>();
        resultado.put("mensaje", mensaje);

        mapper.writeValue(response.getOutputStream(), resultado);
    }
}
