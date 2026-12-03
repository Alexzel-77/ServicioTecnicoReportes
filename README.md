# Reportes de servicio técnico

Práctica de integración: PostgreSQL + JavaFX + JasperReports.
Aplicación de escritorio que genera un reporte general de órdenes de servicio y un reporte filtrado por cliente.

## Tecnologías
- Java 21, JavaFX (FXML), Maven
- PostgreSQL 17 con JDBC (`Connection` y `PreparedStatement`)
- JasperReports (reportes `.jrxml`)

## Base de datos
1. Crear la base de datos `bdservicio_tecnico`.
2. Conectarse a ella y ejecutar el script SQL del proyecto. Crea el schema `servicios`, las tablas `clientes` y `ordenes_servicio` con sus restricciones (PK, FK, UNIQUE, CHECK, DEFAULT) y los datos de prueba:
   - 6 clientes (el cliente 6 no tiene órdenes)
   - 16 órdenes con distintos estados, fechas y costos

## Configuración de credenciales
Las credenciales no se incluyen en el repositorio.
1. Crear el archivo `config.properties` en la raíz del proyecto (junto al `pom.xml`):
```
db.url=jdbc:postgresql://localhost:5432/bdservicio_tecnico
db.user=postgres
db.password=SU_CONTRASEÑA
```
2. El archivo `config.properties` está excluido por `.gitignore`.

## Ejecución
Desde IntelliJ IDEA: panel Maven → Plugins → javafx → `javafx:run`.
O desde la terminal, en la raíz del proyecto: `mvn javafx:run`

## Estructura
- `config`: conexión a la base de datos (`DatabaseConnection`)
- `controller`: `ReportesController`
- `dao`: `ClienteDAO` (consultas con `PreparedStatement`)
- `model`: `Cliente`
- `service`: `ReporteService` (generación de reportes)
- `resources/fxml/reportes-servicio.fxml`: pantalla principal
- `resources/reports/reporte_general.jrxml`: reporte general
- `resources/reports/reporte_por_cliente.jrxml`: reporte por cliente

## Reportes
- **Reporte general:** todas las órdenes ordenadas por fecha e identificador de orden, con cantidad total de órdenes y suma de costos. No recibe parámetros.
- **Reporte por cliente:** órdenes del cliente indicado, con cantidad y suma de costos. Recibe el parámetro `P_ID_CLIENTE` (`java.lang.Integer`), usado en la consulta como parámetro, sin concatenar el valor en el SQL.

## Validaciones de la pantalla
| Entrada | Resultado |
|---|---|
| Campo vacío | Alert: debe ingresar el ID |
| Texto no numérico (`abc`) | Alert: el ID debe ser un entero positivo |
| `0` o negativo | Alert: el ID debe ser mayor que cero |
| ID inexistente (`99`) | Alert: el cliente no existe |
| Cliente sin órdenes (`6`) | Alert: el cliente no tiene órdenes |
| Error de conexión o plantilla | Alert con el mensaje de error |

El reporte general funciona sin importar el contenido del campo de texto.

## Pruebas realizadas
Las evidencias (capturas) están en el documento de evidencias:
reporte general, reporte filtrado para dos clientes, cliente sin órdenes y las validaciones anteriores.
