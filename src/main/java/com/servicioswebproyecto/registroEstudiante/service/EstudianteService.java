package com.servicioswebproyecto.registroEstudiante.service;

import com.servicioswebproyecto.registroEstudiante.model.Estudiante;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;
import java.util.Optional;

@Service
public class EstudianteService {
    private static List<Estudiante> ESTUDIANTES_DB = new ArrayList<>();
    private static Long nextId = 1L;
    static {
        ESTUDIANTES_DB.add(new Estudiante(nextId++,
                "Pablo",
                "Velasquez",
                "pablo.velasquez@email.com",
                LocalDate.of(1989, 1, 1),
                "Ingenieria de Software",
                "1088222333"));
    }
    //Metodos CRUD

    //Create
    public Estudiante crearEstudiante(Estudiante nuevoEstudiante) {
        nuevoEstudiante.setIdEstudiante(nextId++);
        ESTUDIANTES_DB.add(nuevoEstudiante);
        return nuevoEstudiante;
    }
    //Read all
    public List<Estudiante> getEstudiantes() {
        return ESTUDIANTES_DB;
    }

    //Read One
    public Optional<Estudiante> getEstudiantePorId(Long id) {
        return ESTUDIANTES_DB.stream()
                .filter(e -> e.getIdEstudiante().equals(id))
                .findFirst();
    }

    //Update
    public Optional<Estudiante> actualizarEstudiante(Long id, Estudiante datosActualizados) {
        return getEstudiantePorId(id)
                .map(estudiante -> {
                    estudiante.setFirstName(datosActualizados.getFirstName());
                    estudiante.setLastName(datosActualizados.getLastName());
                    estudiante.setEmail(datosActualizados.getEmail());
                    estudiante.setDateOfBirth(datosActualizados.getDateOfBirth());
                    estudiante.setProgram(datosActualizados.getProgram());
                    estudiante.setDocumentNumber(datosActualizados.getDocumentNumber());
                    return estudiante;
                });
    }
    //Delete
    public boolean eliminarEstudiante(Long id) {
        return ESTUDIANTES_DB.removeIf(e -> e.getIdEstudiante().equals(id));
    }


}