package com.academia.batch.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import com.academia.batch.model.Estudiante;
import com.academia.batch.repository.EstudianteRepository;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EstudianteServiceTest {

    @Mock
    private EstudianteRepository estudianteRepository;

    @InjectMocks
    private EstudianteService estudianteService;

    @Test
    void testContarAprobadosDevuelveDos() {
        Estudiante aprobado1 = new Estudiante();
        aprobado1.setNombre("Juan Pérez");
        aprobado1.setGrupo("10A");
        aprobado1.setPromedio(85.0);

        Estudiante aprobado2 = new Estudiante();
        aprobado2.setNombre("María García");
        aprobado2.setGrupo("10B");
        aprobado2.setPromedio(75.0);

        Estudiante reprobado = new Estudiante();
        reprobado.setNombre("Carlos López");
        reprobado.setGrupo("10C");
        reprobado.setPromedio(65.0);

        List<Estudiante> estudiantes = Arrays.asList(aprobado1, aprobado2, reprobado);

        when(estudianteRepository.findAll()).thenReturn(estudiantes);

        long resultado = estudianteService.contarAprobados();

        assertEquals(2, resultado);
    }
}