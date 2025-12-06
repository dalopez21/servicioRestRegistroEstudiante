package com.servicioswebproyecto.registroEstudiante.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class Estudiante {
    private Long idEstudiante;
    private String firstName;
    private String lastName;
    private String email;
    private LocalDate dateOfBirth;
    private String program;
    private String documentNumber;
}
