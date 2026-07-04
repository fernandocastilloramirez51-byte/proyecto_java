package com.academia.batch.service;

import org.springframework.stereotype.Service;
import com.academia.batch.model.Estudiante;
import com.academia.batch.repository.EstudianteRepository;

/**
 * Servicio de lógica de negocio para gestionar operaciones relacionadas con estudiantes.
 *
 * <p>Proporciona métodos para realizar cálculos y consultas sobre los registros de estudiantes,
 * utilizando el repositorio de datos para acceder a la información persistida en la base de datos.
 *
 * @author Academia
 * @version 1.0
 * @since 1.0
 */
@Service
public class EstudianteService {

    private final EstudianteRepository estudianteRepository;

    /**
     * Construye una instancia de EstudianteService con inyección de dependencias.
     *
     * @param estudianteRepository El repositorio de estudiantes a utilizar
     */
    public EstudianteService(EstudianteRepository estudianteRepository) {
        this.estudianteRepository = estudianteRepository;
    }

    /**
     * Cuenta el número total de estudiantes aprobados.
     *
     * <p>Un estudiante se considera aprobado cuando su promedio de calificaciones
     * es mayor o igual a 70.0.
     *
     * @return El número de estudiantes aprobados
     */
    public long contarAprobados() {
        return estudianteRepository.findAll()
                .stream()
                .filter(estudiante -> estudiante.getPromedio() >= 70.0)
                .count();
    }
}
