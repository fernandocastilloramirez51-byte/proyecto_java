package com.academia.batch.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.academia.batch.model.EstudianteReporte;
import java.util.List;

@Repository
public interface ReporteRepository extends JpaRepository<EstudianteReporte, String> {

    List<EstudianteReporte> findByEstado(String estado);
}
