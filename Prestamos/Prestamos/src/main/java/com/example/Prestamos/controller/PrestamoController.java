package com.example.Prestamos.controller;

import com.example.Prestamos.model.Prestamo;
import com.example.Prestamos.service.PrestamoService;
import com.example.Prestamos.repository.PrestamoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/prestamos")
public class PrestamoController {

    private final PrestamoService prestamoService;
    private final PrestamoRepository prestamoRepository;

    public PrestamoController(PrestamoService prestamoService, PrestamoRepository prestamoRepository) {
        this.prestamoService = prestamoService;
        this.prestamoRepository = prestamoRepository;
    }

    @PostMapping("/crear")
    public ResponseEntity<?> crearPrestamo(@RequestBody Prestamo prestamo) {
        Object resultado = prestamoService.validar(prestamo);

        if (resultado instanceof String) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(resultado);
        }

        return ResponseEntity.status(HttpStatus.CREATED).body(resultado);
    }

    @GetMapping
    public List<Prestamo> listarTodos() {
        return prestamoRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerPorId(@PathVariable Long id) {
        java.util.Optional<Prestamo> prestamoOpt = prestamoRepository.findById(id);
        
        if (prestamoOpt.isPresent()) {
            return ResponseEntity.ok(prestamoOpt.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                                 .body("El préstamo solicitado no existe.");
        }
    }

 
}
