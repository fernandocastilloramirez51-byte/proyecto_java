package com.academia.batch.processor;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import com.academia.batch.model.Estudiante;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ProcessorTest {

    private processor processor;
    private Estudiante estudiante;

    @BeforeEach
    void setUp() {
        processor = new processor();
        estudiante = new Estudiante();
    }

    @Test
    void testCalcularPromedioCorrectamente() throws Exception {
        estudiante.setNombre("Juan Pérez");
        estudiante.setGrupo("10A");
        estudiante.setNota1(85.0);
        estudiante.setNota2(90.0);
        estudiante.setNota3(80.0);

        Estudiante resultado = processor.process(estudiante);

        Double promedioEsperado = (85.0 + 90.0 + 80.0) / 3.0;
        assertEquals(promedioEsperado, resultado.getPromedio(), 0.01);
    }

    @Test
    void testPromedioConNotasIguales() throws Exception {
        estudiante.setNombre("María García");
        estudiante.setGrupo("10B");
        estudiante.setNota1(75.0);
        estudiante.setNota2(75.0);
        estudiante.setNota3(75.0);

        Estudiante resultado = processor.process(estudiante);

        assertEquals(75.0, resultado.getPromedio(), 0.01);
    }

    @Test
    void testPromedioConNotasDecimales() throws Exception {
        estudiante.setNombre("Carlos López");
        estudiante.setGrupo("10C");
        estudiante.setNota1(78.5);
        estudiante.setNota2(82.3);
        estudiante.setNota3(88.7);

        Estudiante resultado = processor.process(estudiante);

        Double promedioEsperado = (78.5 + 82.3 + 88.7) / 3.0;
        assertEquals(promedioEsperado, resultado.getPromedio(), 0.01);
    }

    @Test
    void testPromedioLimiteCasoAprobacion70() throws Exception {
        estudiante.setNombre("Laura Rodríguez");
        estudiante.setGrupo("10D");
        estudiante.setNota1(70.0);
        estudiante.setNota2(70.0);
        estudiante.setNota3(70.0);

        Estudiante resultado = processor.process(estudiante);

        assertEquals(70.0, resultado.getPromedio(), 0.01);
    }
}