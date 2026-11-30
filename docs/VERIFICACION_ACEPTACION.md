# Verificación de EurekaBank en Payara y Amazon RDS

Fecha: 30 de noviembre de 2026. Entorno: Windows, Java 21, Payara 7.2026.10 y Amazon RDS for MySQL 8.4.11.

| Casos del taller | Evidencia de ejecución | Resultado |
| --- | --- | --- |
| CP01–CP08 | Peticiones HTTP a Payara con cuentas temporales en RDS. El saldo pasó de USD 2500.00 a USD 3000.00 y luego a USD 2700.00. Se rechazaron las operaciones inválidas. | Correcto |
| API01–API04, API06, INT01, INT02, INT04 | Conversión desde la aplicación con Frankfurter, saldo cargado de RDS y fecha de referencia visible. | Correcto |
| API05, INT03 | Prueba del controlador con fallo simulado del proveedor. Conservó los saldos y mostró un mensaje de indisponibilidad. | Correcto en simulación |
| QR01–QR16 | Escaneo en Chrome con cámara virtual, entrada manual y pruebas HTTP con RDS. Se comprobaron saldos, comprobantes, aislamiento entre clientes, duplicados y rollback al forzar un error de crédito. | Correcto |
| RF21 | Anulación desde Payara con restitución del saldo. La suite también verificó en H2 que dos anulaciones concurrentes no generan dos reversos. | Correcto |
| MAP01–MAP12 | Chrome, Leaflet, API de agencias en RDS y rutas reales de OSRM. Se simularon permisos de ubicación y fallo de OSRM. Payara registró y excluyó una agencia con coordenadas inválidas. | Correcto |

La suite ejecutó 19 pruebas Java y una prueba JavaScript sin fallos. Maven generó el WAR y Payara lo desplegó. Los registros de aceptación fueron temporales y se eliminaron al finalizar.

Connector/J validó el certificado de RDS con las CA raíz de `us-east-2` en un almacén PKCS12 dedicado. El usuario de aplicación exige TLS, tiene lectura sobre las ocho tablas y permisos de inserción y actualización solo donde se necesitan. Su consulta a `mysql.user` fue denegada.

Tras la limpieza, RDS conservó las ocho tablas, nueve claves foráneas y dos restricciones CHECK. La semilla quedó con tres clientes, dos usuarios, tres cuentas, dos movimientos, un establecimiento, un QR, seis agencias y cero pagos.
