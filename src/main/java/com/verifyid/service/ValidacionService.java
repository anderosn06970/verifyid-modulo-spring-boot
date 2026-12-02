package com.verifyid.service;

import com.verifyid.model.UsuarioValidacion;
import com.verifyid.repository.ValidacionRepository;
import java.util.List;
import java.util.Set;
import org.springframework.stereotype.Service;

/**
 * Capa de logica de negocio para validar entradas y gestionar validaciones de identidad.
 */
@Service
public class ValidacionService {

    private static final String REGEX_DOCUMENTO = "^[a-zA-Z0-9]{5,15}$";
    private static final String REGEX_NOMBRE = "^[a-zA-ZÁÉÍÓÚáéíóúÑñ\\s]{3,100}$";
    private static final Set<String> ESTADOS_VALIDOS = Set.of("PENDIENTE", "VERIFICADO", "RECHAZADO");

    private final ValidacionRepository validacionRepository;

    public ValidacionService(ValidacionRepository validacionRepository) {
        this.validacionRepository = validacionRepository;
    }

    /**
     * Valida los datos de entrada y registra una nueva validacion de identidad.
     *
     * @param validacion objeto con los datos de validacion a registrar
     * @return registro normalizado y guardado
     * @throws IllegalArgumentException si alguna regla de formato, longitud o estado falla
     */
    public UsuarioValidacion registrarValidacion(UsuarioValidacion validacion) {
        if (validacion == null) {
            throw new IllegalArgumentException("Los datos de validacion son obligatorios.");
        }

        if (validacion.getNumeroDocumento() == null || validacion.getNumeroDocumento().trim().isEmpty()) {
            throw new IllegalArgumentException("El numero de documento es obligatorio.");
        }
        String documentoLimpio = validacion.getNumeroDocumento().trim();
        if (!documentoLimpio.matches(REGEX_DOCUMENTO)) {
            throw new IllegalArgumentException(
                    "El numero de documento debe tener entre 5 y 15 caracteres alfanumericos sin caracteres especiales."
            );
        }

        if (validacion.getNombreCompleto() == null || validacion.getNombreCompleto().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre completo es obligatorio.");
        }
        String nombreLimpio = validacion.getNombreCompleto().trim().replaceAll("\\s+", " ");
        if (!nombreLimpio.matches(REGEX_NOMBRE)) {
            throw new IllegalArgumentException(
                    "El nombre completo debe tener entre 3 y 100 caracteres y solo puede contener letras y espacios."
            );
        }

        String estadoLimpio = (validacion.getEstadoValidacion() == null || validacion.getEstadoValidacion().trim().isEmpty())
                ? "PENDIENTE"
                : validacion.getEstadoValidacion().trim().toUpperCase();
        if (!ESTADOS_VALIDOS.contains(estadoLimpio)) {
            throw new IllegalArgumentException(
                    "Estado no valido. Use PENDIENTE, VERIFICADO o RECHAZADO."
            );
        }

        UsuarioValidacion registro = new UsuarioValidacion(documentoLimpio, nombreLimpio, estadoLimpio);
        validacionRepository.guardar(registro);
        return registro;
    }

    /**
     * Consulta todas las validaciones o filtra por numero de documento si se suministra.
     *
     * @param documento filtro opcional por numero de documento
     * @return lista de registros encontrados
     */
    public List<UsuarioValidacion> consultarValidaciones(String documento) {
        if (documento != null && !documento.trim().isEmpty()) {
            return validacionRepository.buscarPorDocumento(documento.trim());
        }
        return validacionRepository.listarTodas();
    }
}
