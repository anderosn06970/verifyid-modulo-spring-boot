package com.verifyid.service;

import com.verifyid.model.UsuarioValidacion;
import com.verifyid.repository.ValidacionRepository;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * Capa de logica de negocio para validar datos y gestionar validaciones de identidad.
 */
@Service
public class ValidacionService {

    private final ValidacionRepository validacionRepository;

    public ValidacionService(ValidacionRepository validacionRepository) {
        this.validacionRepository = validacionRepository;
    }

    /**
     * Valida y registra una nueva solicitud de validacion de identidad.
     */
    public UsuarioValidacion registrarValidacion(UsuarioValidacion validacion) {
        if (validacion == null
                || validacion.getNumeroDocumento() == null || validacion.getNumeroDocumento().trim().isEmpty()
                || validacion.getNombreCompleto() == null || validacion.getNombreCompleto().trim().isEmpty()) {
            throw new IllegalArgumentException("El numero de documento y el nombre completo son obligatorios.");
        }

        String documentoLimpio = validacion.getNumeroDocumento().trim();
        String nombreLimpio = validacion.getNombreCompleto().trim();
        String estadoLimpio = (validacion.getEstadoValidacion() == null || validacion.getEstadoValidacion().trim().isEmpty())
                ? "PENDIENTE"
                : validacion.getEstadoValidacion().trim().toUpperCase();

        UsuarioValidacion registro = new UsuarioValidacion(documentoLimpio, nombreLimpio, estadoLimpio);
        validacionRepository.guardar(registro);
        return registro;
    }

    /**
     * Consulta todas las validaciones o filtra por numero de documento si se suministra.
     */
    public List<UsuarioValidacion> consultarValidaciones(String documento) {
        if (documento != null && !documento.trim().isEmpty()) {
            return validacionRepository.buscarPorDocumento(documento.trim());
        }
        return validacionRepository.listarTodas();
    }
}
