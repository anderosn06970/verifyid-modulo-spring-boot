package com.verifyid.model;

/**
 * Representa un registro de validacion de identidad en el sistema VERIFYID.
 */
public class UsuarioValidacion {

    private int idValidacion;
    private String numeroDocumento;
    private String nombreCompleto;
    private String estadoValidacion;

    public UsuarioValidacion() {
    }

    public UsuarioValidacion(int idValidacion, String numeroDocumento, String nombreCompleto, String estadoValidacion) {
        this.idValidacion = idValidacion;
        this.numeroDocumento = numeroDocumento;
        this.nombreCompleto = nombreCompleto;
        this.estadoValidacion = estadoValidacion;
    }

    public UsuarioValidacion(String numeroDocumento, String nombreCompleto, String estadoValidacion) {
        this.numeroDocumento = numeroDocumento;
        this.nombreCompleto = nombreCompleto;
        this.estadoValidacion = estadoValidacion;
    }

    public int getIdValidacion() {
        return idValidacion;
    }

    public void setIdValidacion(int idValidacion) {
        this.idValidacion = idValidacion;
    }

    public String getNumeroDocumento() {
        return numeroDocumento;
    }

    public void setNumeroDocumento(String numeroDocumento) {
        this.numeroDocumento = numeroDocumento;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getEstadoValidacion() {
        return estadoValidacion;
    }

    public void setEstadoValidacion(String estadoValidacion) {
        this.estadoValidacion = estadoValidacion;
    }
}
