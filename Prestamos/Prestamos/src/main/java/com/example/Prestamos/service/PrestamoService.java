package com.example.Prestamos.service;

import com.example.Prestamos.model.Prestamo;
import com.example.Prestamos.repository.PrestamoRepository;

import org.springframework.stereotype.Service;


@Service
public class PrestamoService {

    private final PrestamoRepository prestamoRepository;

    public PrestamoService(PrestamoRepository prestamoRepository){
        this.prestamoRepository = prestamoRepository;

    }


    public Object validar (Prestamo prestamo){
        if (prestamo.getCodigoLibro() <= 0) {
            return "Error: El código del libro no puede estar vacío";
            

        }

        if (prestamo.getDiasPrestamo() > 30) {
            return "Error: El plazo de préstamo excede el límite de 30 días";

            
        }
        if (prestamo.getRutUsuario() == null || prestamo.getRutUsuario().length() < 8) {
            return "Error: El RUT ingresado es inválido";

            
        }
        prestamo.setFechaInicio(java.time.LocalDate.now());
        return prestamoRepository.save(prestamo);
    }


  







        
        



}


