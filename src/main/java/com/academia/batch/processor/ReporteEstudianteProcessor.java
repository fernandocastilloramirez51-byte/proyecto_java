package com.academia.batch.processor;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.item.ItemProcessor;
import com.academia.batch.model.Estudiante;
import com.academia.batch.model.EstudianteReporte;

public class ReporteEstudianteProcessor implements ItemProcessor<Estudiante, EstudianteReporte> {

    private static final Logger logger = LoggerFactory.getLogger(ReporteEstudianteProcessor.class);
    private static final Double CALIFICACION_MINIMA = 70.0;

    @Override
    public EstudianteReporte process(Estudiante estudiante) throws Exception {
        EstudianteReporte reporte = new EstudianteReporte();
        
        reporte.setNombre(estudiante.getNombre());
        reporte.setGrupo(estudiante.getGrupo());
        reporte.setPromedio(estudiante.getPromedio());
        
        String estado = estudiante.getPromedio() >= CALIFICACION_MINIMA ? "APROBADO" : "REPROBADO";
        reporte.setEstado(estado);
        
        logger.info("Step 2 - Reporte: {}", reporte.toString());
        
        return reporte;
    }
}
