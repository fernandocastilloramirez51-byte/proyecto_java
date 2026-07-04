package com.academia.batch.processor;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import com.academia.batch.model.Estudiante;
import com.academia.batch.model.EstudianteReporte;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ReporteEstudianteProcessorTest {

    private ReporteEstudianteProcessor reporteProcessor;
    private Estudiante estudiante;

    @BeforeEach
    void setUp() {
        reporteProcessor = new ReporteEstudianteProcessor();
        estudiante = new Estudiante();
    }

    @Test
    void testEstadoAprobadoConPromedio70() throws Exception {
        estudiante.setNombre("Juan Pérez");
        estudiante.setGrupo("10A");
        estudiante.setPromedio(70.0);

        EstudianteReporte reporte = reporteProcessor.process(estudiante);

        assertEquals("APROBADO", reporte.getEstado());
    }

    @Test
    void testEstadoReprobadoConPromedio69_9() throws Exception {
        estudiante.setNombre("María García");
        estudiante.setGrupo("10B");
        estudiante.setPromedio(69.9);

        EstudianteReporte reporte = reporteProcessor.process(estudiante);

        assertEquals("REPROBADO", reporte.getEstado());
    }

    @Test
    void testEstadoAprobadoConPromedioMayor70() throws Exception {
        estudiante.setNombre("Carlos López");
        estudiante.setGrupo("10C");
        estudiante.setPromedio(85.5);

        EstudianteReporte reporte = reporteProcessor.process(estudiante);

        assertEquals("APROBADO", reporte.getEstado());
    }

    @Test
    void testEstadoReprobadoConPromedioMenor70() throws Exception {
        estudiante.setNombre("Ana Martínez");
        estudiante.setGrupo("10D");
        estudiante.setPromedio(50.0);

        EstudianteReporte reporte = reporteProcessor.process(estudiante);

        assertEquals("REPROBADO", reporte.getEstado());
    }

    @Test
    void testDatosCopiados() throws Exception {
        estudiante.setNombre("Pedro Sánchez");
        estudiante.setGrupo("10E");
        estudiante.setPromedio(75.0);

        EstudianteReporte reporte = reporteProcessor.process(estudiante);

        assertEquals("Pedro Sánchez", reporte.getNombre());
        assertEquals("10E", reporte.getGrupo());
        assertEquals(75.0, reporte.getPromedio(), 0.01);
    }
}