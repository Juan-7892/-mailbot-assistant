
package com.mailbot.mailbotassistant;
/**
 * Clase de prueba para verificar el funcionamiento de UsuarioDAO.
 * Permite insertar un usuario de prueba y mostrar el resultado
 * de la operación en la consola.
 */
public class PruebaUsuarioDAO {

    public static void main(String[] args) {

        UsuarioDAO dao = new UsuarioDAO();

        Usuario usuario = new Usuario();

        usuario.setNombre("Usuario de Prueba");
        usuario.setCorreoElectronico("prueba@mailbot.com");
        usuario.setContrasenaHash("hash_prueba_123");
        usuario.setRol("usuario");
        usuario.setEstado("activo");

        boolean resultado = dao.insertar(usuario);

        if (resultado) {
            System.out.println("Usuario registrado correctamente.");
            System.out.println("ID generado por MySQL: "
                    + usuario.getIdUsuario());
        } else {
            System.out.println("Error al registrar el usuario.");
        }
    }
}
