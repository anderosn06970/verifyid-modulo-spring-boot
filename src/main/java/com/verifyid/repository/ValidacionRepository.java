package com.verifyid.repository;

import com.verifyid.model.UsuarioValidacion;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Capa de acceso a datos para consultar y registrar validaciones en verifyid_db.
 */
@Repository
public class ValidacionRepository {

    private final JdbcTemplate jdbcTemplate;

    private static final RowMapper<UsuarioValidacion> ROW_MAPPER = new RowMapper<UsuarioValidacion>() {
        @Override
        public UsuarioValidacion mapRow(ResultSet rs, int rowNum) throws SQLException {
            return new UsuarioValidacion(
                    rs.getInt("id_validacion"),
                    rs.getString("numero_documento"),
                    rs.getString("nombre_completo"),
                    rs.getString("estado_validacion")
            );
        }
    };

    public ValidacionRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    /**
     * Inserta un nuevo registro de validacion de identidad.
     */
    public int guardar(UsuarioValidacion validacion) {
        String sql = "INSERT INTO validaciones_identidad (numero_documento, nombre_completo, estado_validacion) VALUES (?, ?, ?)";
        return jdbcTemplate.update(
                sql,
                validacion.getNumeroDocumento(),
                validacion.getNombreCompleto(),
                validacion.getEstadoValidacion()
        );
    }

    /**
     * Obtiene todas las validaciones ordenadas por identificador descendente.
     */
    public List<UsuarioValidacion> listarTodas() {
        String sql = "SELECT id_validacion, numero_documento, nombre_completo, estado_validacion FROM validaciones_identidad ORDER BY id_validacion DESC";
        return jdbcTemplate.query(sql, ROW_MAPPER);
    }

    /**
     * Busca validaciones filtrando por numero de documento.
     */
    public List<UsuarioValidacion> buscarPorDocumento(String numeroDocumento) {
        String sql = "SELECT id_validacion, numero_documento, nombre_completo, estado_validacion FROM validaciones_identidad WHERE numero_documento LIKE ? ORDER BY id_validacion DESC";
        return jdbcTemplate.query(sql, ROW_MAPPER, "%" + numeroDocumento + "%");
    }
}
