package com.academia.batch.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.academia.batch.model.EstudianteReporte;
import com.academia.batch.repository.ReporteRepository;
import java.util.List;

@RestController
@RequestMapping("/api/reportes")
public class ReporteController {

    private final ReporteRepository reporteRepository;

    public ReporteController(ReporteRepository reporteRepository) {
        this.reporteRepository = reporteRepository;
    }

    @GetMapping
    public ResponseEntity<List<EstudianteReporte>> listarTodos() {
        List<EstudianteReporte> reportes = reporteRepository.findAll();
        return ResponseEntity.ok(reportes);
    }

    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<EstudianteReporte>> obtenerPorEstado(@PathVariable String estado) {
        String estadoMayuscula = estado.toUpperCase();
        List<EstudianteReporte> reportes = reporteRepository.findByEstado(estadoMayuscula);
        return ResponseEntity.ok(reportes);
    }
}
