package com.verifyid.controller;

import com.verifyid.model.UsuarioValidacion;
import com.verifyid.service.ValidacionService;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controlador REST que expone los endpoints del modulo VERIFYID para clientes web y moviles.
 */
@RestController
@RequestMapping("/api/validaciones")
public class ValidacionController {

    private final ValidacionService validacionService;

    public ValidacionController(ValidacionService validacionService) {
        this.validacionService = validacionService;
    }

    @GetMapping
    public ResponseEntity<List<UsuarioValidacion>> listar(@RequestParam(required = false) String documento) {
        return ResponseEntity.ok(validacionService.consultarValidaciones(documento));
    }

    @PostMapping
    public ResponseEntity<?> crear(@RequestBody UsuarioValidacion validacion) {
        try {
            UsuarioValidacion creada = validacionService.registrarValidacion(validacion);
            return ResponseEntity.status(HttpStatus.CREATED).body(creada);
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
        }
    }
}
