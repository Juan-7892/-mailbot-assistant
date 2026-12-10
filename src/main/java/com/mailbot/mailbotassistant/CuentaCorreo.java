
package com.mailbot.mailbotassistant;

/**
 * Representa una cuenta de correo electrónico asociada a un usuario.
 * Almacena los datos de conexión, servidores IMAP y SMTP,
 * autenticación y estado de la cuenta.
 */
public class CuentaCorreo {

    private int idCuenta;
    private int idUsuario;
    private String nombreCuenta;
    private String correoElectronico;
    private String proveedor;
    private String servidorImap;
    private int puertoImap;
    private String servidorSmtp;
    private int puertoSmtp;
    private String metodoAutenticacion;
    private String estado;

    public CuentaCorreo() {
    }

    public CuentaCorreo(int idCuenta, int idUsuario,
            String nombreCuenta, String correoElectronico,
            String proveedor, String servidorImap, int puertoImap,
            String servidorSmtp, int puertoSmtp,
            String metodoAutenticacion, String estado) {

        this.idCuenta = idCuenta;
        this.idUsuario = idUsuario;
        this.nombreCuenta = nombreCuenta;
        this.correoElectronico = correoElectronico;
        this.proveedor = proveedor;
        this.servidorImap = servidorImap;
        this.puertoImap = puertoImap;
        this.servidorSmtp = servidorSmtp;
        this.puertoSmtp = puertoSmtp;
        this.metodoAutenticacion = metodoAutenticacion;
        this.estado = estado;
    }

    public int getIdCuenta() {
        return idCuenta;
    }

    public void setIdCuenta(int idCuenta) {
        this.idCuenta = idCuenta;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombreCuenta() {
        return nombreCuenta;
    }

    public void setNombreCuenta(String nombreCuenta) {
        this.nombreCuenta = nombreCuenta;
    }

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public void setCorreoElectronico(String correoElectronico) {
        this.correoElectronico = correoElectronico;
    }

    public String getProveedor() {
        return proveedor;
    }

    public void setProveedor(String proveedor) {
        this.proveedor = proveedor;
    }

    public String getServidorImap() {
        return servidorImap;
    }

    public void setServidorImap(String servidorImap) {
        this.servidorImap = servidorImap;
    }

    public int getPuertoImap() {
        return puertoImap;
    }

    public void setPuertoImap(int puertoImap) {
        this.puertoImap = puertoImap;
    }

    public String getServidorSmtp() {
        return servidorSmtp;
    }

    public void setServidorSmtp(String servidorSmtp) {
        this.servidorSmtp = servidorSmtp;
    }

    public int getPuertoSmtp() {
        return puertoSmtp;
    }

    public void setPuertoSmtp(int puertoSmtp) {
        this.puertoSmtp = puertoSmtp;
    }

    public String getMetodoAutenticacion() {
        return metodoAutenticacion;
    }

    public void setMetodoAutenticacion(String metodoAutenticacion) {
        this.metodoAutenticacion = metodoAutenticacion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
