package com.example.Prestamos.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.time.LocalDate;
import lombok.Data;

@Data
@Entity

public class Prestamo {

    @Id
    @GeneratedValue(strategy  = GenerationType.IDENTITY)
    private long id;

    private int codigoLibro;
    private String rutUsuario;
    private int diasPrestamo;
    private LocalDate fechaInicio;

}
