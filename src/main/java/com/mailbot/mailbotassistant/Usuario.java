
package com.mailbot.mailbotassistant;
/**
 * Representa a un usuario de MailBotAssistant.
 * Contiene la información personal y los datos necesarios
 * para identificar y gestionar su cuenta en el sistema.
 */
public class Usuario {

    private int idUsuario;
    private String nombre;
    private String correoElectronico;
    private String contrasenaHash;
    private String rol;
    private String estado;

    public Usuario() {
    }

    public Usuario(int idUsuario, String nombre,
            String correoElectronico, String contrasenaHash,
            String rol, String estado) {

        this.idUsuario = idUsuario;
        this.nombre = nombre;
        this.correoElectronico = correoElectronico;
        this.contrasenaHash = contrasenaHash;
        this.rol = rol;
        this.estado = estado;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public void setCorreoElectronico(String correoElectronico) {
        this.correoElectronico = correoElectronico;
    }

    public String getContrasenaHash() {
        return contrasenaHash;
    }

    public void setContrasenaHash(String contrasenaHash) {
        this.contrasenaHash = contrasenaHash;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}

