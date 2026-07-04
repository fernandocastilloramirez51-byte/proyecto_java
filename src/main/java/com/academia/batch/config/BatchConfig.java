package com.academia.batch.config;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.launch.support.RunIdIncrementer;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.batch.item.database.JdbcBatchItemWriter;
import org.springframework.batch.item.database.JdbcCursorItemReader;
import org.springframework.batch.item.database.builder.JdbcBatchItemWriterBuilder;
import org.springframework.batch.item.database.builder.JdbcCursorItemReaderBuilder;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.builder.FlatFileItemReaderBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.transaction.PlatformTransactionManager;

import com.academia.batch.model.Estudiante;
import com.academia.batch.model.EstudianteReporte;
import com.academia.batch.processor.processor;
import com.academia.batch.processor.ReporteEstudianteProcessor;

import javax.sql.DataSource;

@Configuration
public class BatchConfig {

    @Autowired
    private NamedParameterJdbcTemplate jdbcTemplate;

    @Autowired
    private PlatformTransactionManager transactionManager;

    @Autowired
    private JobRepository jobRepository;

    @Bean
    public FlatFileItemReader<Estudiante> estudianteReader() {
        return new FlatFileItemReaderBuilder<Estudiante>()
                .name("estudianteReader")
                .resource(new ClassPathResource("estudiantes.csv"))
                .delimited()
                .names("nombre", "grupo", "nota1", "nota2", "nota3")
                .targetType(Estudiante.class)
                .linesToSkip(1)
                .build();
    }

    @Bean
    public ItemProcessor<Estudiante, Estudiante> procesador() {
        return new processor();
    }

    @Bean
    public JdbcBatchItemWriter<Estudiante> escribirEnBd(DataSource dataSource) {
        return new JdbcBatchItemWriterBuilder<Estudiante>()
                .sql("INSERT INTO estudiantes_procesados (nombre, grupo, nota1, nota2, nota3, promedio) "
                        + "VALUES (:nombre, :grupo, :nota1, :nota2, :nota3, :promedio)")
                .dataSource(dataSource)
                .beanMapped()
                .build();
    }

    @Bean
    public Step paso1(JobRepository jobRepository,
                      PlatformTransactionManager transactionManager,
                      FlatFileItemReader<Estudiante> leerCsv,
                      processor procesarEstudiante,
                      JdbcBatchItemWriter<Estudiante> escribirEnBd) {

        return new StepBuilder("paso1", jobRepository)
                .<Estudiante, Estudiante>chunk(3, transactionManager)
                .reader(leerCsv)
                .processor(procesarEstudiante)
                .writer(escribirEnBd)
                .build();
    }

    @Bean
    public JdbcCursorItemReader<Estudiante> leerDeBd(DataSource dataSource) {
        return new JdbcCursorItemReaderBuilder<Estudiante>()
                .name("estudianteDbReader")
                .dataSource(dataSource)
                .sql("SELECT nombre, grupo, promedio FROM estudiantes_procesados")
                .rowMapper((rs, rowNum) -> {
                    Estudiante estudiante = new Estudiante();
                    estudiante.setNombre(rs.getString("nombre"));
                    estudiante.setGrupo(rs.getString("grupo"));
                    estudiante.setPromedio(rs.getDouble("promedio"));
                    return estudiante;
                })
                .build();
    }

    @Bean
    public ItemProcessor<Estudiante, EstudianteReporte> reporteProcessor() {
        return new ReporteEstudianteProcessor();
    }

    @Bean
    public JdbcBatchItemWriter<EstudianteReporte> h2ReporteWriter() {
        JdbcBatchItemWriter<EstudianteReporte> writer = new JdbcBatchItemWriter<>();
        writer.setJdbcTemplate(jdbcTemplate);
        writer.setSql("INSERT INTO estudiante_reporte (id, nombre, grupo, promedio, estado) " +
                      "VALUES (:id, :nombre, :grupo, :promedio, :estado)");
        writer.setItemSqlParameterSourceProvider(item -> {
            MapSqlParameterSource params = new MapSqlParameterSource();
            params.addValue("id", java.util.UUID.randomUUID().toString());
            params.addValue("nombre", item.getNombre());
            params.addValue("grupo", item.getGrupo());
            params.addValue("promedio", item.getPromedio());
            params.addValue("estado", item.getEstado());
            return params;
        });
        return writer;
    }

    @Bean
    public Step paso2(JobRepository jobRepository,
                      PlatformTransactionManager transactionManager,
                      JdbcCursorItemReader<Estudiante> estudianteReporteReader,
                      ItemProcessor<Estudiante, EstudianteReporte> reporteProcessor,
                      JdbcBatchItemWriter<EstudianteReporte> h2ReporteWriter) {
        return new StepBuilder("paso2", jobRepository)
                .<Estudiante, EstudianteReporte>chunk(3, transactionManager)
                .reader(estudianteReporteReader)
                .processor(reporteProcessor)
                .writer(h2ReporteWriter)
                .build();
    }

    @Bean
    public Job procesarCalificacionesJob(Step paso1, Step paso2) {
        return new JobBuilder("procesarCalificacionesJob", jobRepository)
                .incrementer(new RunIdIncrementer())
                .start(paso1)
                .next(paso2)
                .build();
    }
}
