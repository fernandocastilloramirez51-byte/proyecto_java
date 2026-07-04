Genera un pom.xml para un proyecto Spring Boot 3.2.2 con Java 17 y estas dependencias:
spring-boot-starter-batch, H2 database, spring boot-starter-web, spring-boot-starter-data-jpa y spring-boot-starter-test (scope test). groupId com.academia, artifactId spring-batch-final-calificaciones, versión 1.0.0. Incluye el spring-boot-maven plugin.

¿tuve que corregir alguna version? No, el proyecto descarga dependencias sin errores 

Utiliza la clase para crear el modelo Estudiante con los siguientes campos: nombre(String),grupo (String), nota1,nota2,nota3 y promedio (todos double). Incluye constructor vacio, getters y setters de todos los campos y un toString que muestre nombre,grupo y promedio. Sigue las directrices del clean code
¿Tuve que corregir algun campo? No, todos los campos son correctos y cumplen con las directrices de clean code.

Modifica la clase processor.java de Spring Batch que implementa ItemProcessor<Estudiante, Estudiante>.
agrega el metodo process que calcula el promedio como (nota1 + nota2 + nota3) / 3,
asigna el promedio al estudiante con setPromedio, registra un log con SLF4J de acuerdo al siguiente ejemplo:
Step 1 - Procesando: {estudiante}" y devuelve el estudiante.

¿Tuve que corregir algun campo? No, todos los campos son correctos y se retorna el objeto estudiante

Modifica la clase EstudianteReporte y agrega anotaciones para que sea una entity. Los campos son Id (String), nombre, grupo, promedio (double) y estado (String). Agrega iun constructor vacio, getters, setters y toString
¿Tuve que corregir algun campo? No, todos los campos son correctos y los imports son los adecuados

modifica la clase ReporteEstudianteProcessor has que implemente ItemProcessor<Estudiante, EstudianteReporte>.
Convierte un Estudiante en un EstudianteReporte copiando nombre, grupo y promedio,
y asigna estado "APROBADO" si el promedio es >= 70, o "REPROBADO" si es menor.
Loguea "Step 2 - Reporte: {reporte}" y devuelve el reporte.
¿Tuve que corregir algun campo? No, todos los campos son correctos y el estado se determina con la condicion adecuada


Modifica la clase SpringBatchApplication para que sea la clase principal de Spring Boot con @SpringBootApplication y el metodo main
que arranca la aplicacion con SpringApplication.run.

Modifica la clase EstudianteRepository para que sea una Interfaz EstudianteRepository que extiende JpaRepository<EstudianteEntity, Long> con un metodo findByGrupo(String grupo) que devuelve List<Estudiante>.

Modifica la clase ReporteRepository para que sea una Interfaz ReporteRepository que extiende JpaRepository<EstudianteReporte, String>
con un metodo findByEstado(String estado) que devuelve List<EstudianteReporte>.


modifica la clase EstudianteController para que sea  un @RestController en /api/estudiantes que use
EstudianteRepository y EstudianteService (inyectados por constructor) con: GET / (listar todos), GET /{id}
(200 o 404), GET /aprobados/total (devuelve un Map con el conteo del servicio), POST / (crea, 201 Created),
PUT /{id} (reemplaza, 200 o 404), PATCH /{id} (cambia solo el grupo desde un Map, 200 o 404), DELETE /{id}
(204 o 404). Usa ResponseEntity para los codigos de respuesta.
