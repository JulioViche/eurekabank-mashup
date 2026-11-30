# Plan de Implementación — Mashup Web EurekaBank (Java 21 + Jakarta EE + MySQL)

Este documento formaliza el plan técnico de implementación del proyecto **EurekaBankMashup** basado en la especificación de [TALLER_MASHUP_EUREKABANK_JAVA_MySQL.md](./TALLER_MASHUP_EUREKABANK_JAVA_MySQL.md) y sus diagramas asociados en `docs/img/`.

---

## 1. Decisiones y Estrategia Acordadas

1. **Estrategia de Base de Datos (Desarrollo Local -> Entrega en AWS RDS)**
   - **Fase de desarrollo y pruebas**: Se utilizará un contenedor **Docker provisional de MySQL** (`mysql:8.4` / `8.0`) orquestado con `docker-compose.yml` para iterar rápidamente sobre el esquema, los mapeos Hibernate/JPA y las pruebas funcionales sin depender de conectividad remota ni incurrir en costos prematuros.
   - **Fase final del taller (requisito institucional)**: Se migrará la conexión a **Amazon RDS for MySQL en AWS** sin modificar la lógica de negocio Java, gracias a la externalización de credenciales (`DB_URL`, `DB_USER`, `DB_PASSWORD`) en `JpaUtil` / configuración de despliegue, habilitando TLS (`useSSL=true`) y grupo de seguridad restringido.
2. **Alcance Funcional Fiel al Taller**
   - Cumplir íntegramente las **3 partes del taller** en una sola aplicación web Maven WAR (`EurekaBankMashup`) sobre **Java 21, Jakarta EE 10, Payara Server 6 y Hibernate 6.6**:
     - **Parte 1 (`RF01–RF10`)**: Core bancario (autenticación, clientes, cuentas, saldos, depósitos, retiros, movimientos) + Mashup de conversión monetaria con **Frankfurter API**.
     - **Parte 2 (`RF11–RF21`)**: Pagos con códigos QR usando **ZXing** + **html5-qrcode** + transacciones ACID (`PagoService`, comprobante, historial y anulación/reversión controlada `RF21`). El alta inicial de establecimientos se realiza vía script SQL como indica el taller, manteniendo `QRService` y `QRServlet` (`/qr/imagen`, rol `ADMIN`) para emisión y visualización de QR.
     - **Parte 3**: Mashup localizador de agencias y cálculo de rutas con **Leaflet + OpenStreetMap + Geolocation API + OSRM** (`/api/agencias` y vista de mapa).

---

## 2. Arquitectura y Estructura Unificada del Proyecto

Para integrar las tres partes del taller de forma coherente y compilable (referencia visual: [image10.png](./img/image10.png), [image22.png](./img/image22.png), [image28.png](./img/image28.png), [image29.png](./img/image29.png) y [image31.png](./img/image31.png)):

```text
eurekabank-mashup/
├── docker/
│   └── docker-compose.yml               # MySQL provisional para pruebas locales
├── database/
│   └── init/                            # Scripts compartidos por MySQL local y AWS RDS
│       ├── 01_schema.sql                # DDL unificado de las 8 tablas
│       └── 02_seed.sql                  # Datos de prueba (BCrypt real, comercio, >=5 agencias)
├── docs/
│   ├── TALLER_MASHUP_EUREKABANK_JAVA_MySQL.md
│   ├── PLAN_IMPLEMENTACION.md
│   └── img/
├── pom.xml                              # Maven WAR (Java 21, Jakarta EE 10, Hibernate 6.6, ZXing, etc.)
└── src/
    ├── main/
    │   ├── java/com/eurekabank/
    │   │   ├── config/
    │   │   │   ├── JpaUtil.java         # EntityManagerFactory único + lectura de env vars
    │   │   │   └── AppContextListener.java
    │   │   ├── model/
    │   │   │   ├── Cliente.java
    │   │   │   ├── Usuario.java
    │   │   │   ├── Cuenta.java
    │   │   │   ├── Movimiento.java
    │   │   │   ├── Establecimiento.java
    │   │   │   ├── CodigoQR.java
    │   │   │   ├── Pago.java
    │   │   │   └── Agencia.java
    │   │   ├── dto/
    │   │   │   ├── TasaCambioDTO.java
    │   │   │   └── AgenciaDTO.java
    │   │   ├── repository/
    │   │   │   ├── UsuarioRepository.java
    │   │   │   ├── ClienteRepository.java
    │   │   │   ├── CuentaRepository.java
    │   │   │   ├── MovimientoRepository.java
    │   │   │   ├── EstablecimientoRepository.java
    │   │   │   ├── CodigoQRRepository.java
    │   │   │   ├── PagoRepository.java
    │   │   │   └── AgenciaRepository.java
    │   │   ├── integration/
    │   │   │   ├── ExchangeRateProvider.java
    │   │   │   ├── FrankfurterClient.java
    │   │   │   └── QRGenerator.java
    │   │   ├── service/
    │   │   │   ├── AuthService.java
    │   │   │   ├── ClienteService.java
    │   │   │   ├── CuentaService.java
    │   │   │   ├── MovimientoService.java
    │   │   │   ├── ConversionService.java
    │   │   │   ├── QRService.java
    │   │   │   ├── PagoService.java
    │   │   │   └── AgenciaService.java
    │   │   ├── security/
    │   │   │   ├── AuthFilter.java
    │   │   │   └── CsrfUtil.java
    │   │   └── controller/
    │   │       ├── LoginServlet.java
    │   │       ├── LogoutServlet.java
    │   │       ├── DashboardServlet.java
    │   │       ├── PerfilServlet.java
    │   │       ├── CuentaServlet.java
    │   │       ├── MovimientoServlet.java
    │   │       ├── ConversionServlet.java
    │   │       ├── QRServlet.java
    │   │       ├── MostrarPagoQRServlet.java
    │   │       ├── PagoQRServlet.java
    │   │       ├── ConfirmarPagoServlet.java
    │   │       ├── AnularPagoServlet.java
    │   │       ├── ComprobanteServlet.java
    │   │       ├── HistorialPagosServlet.java
    │   │       ├── AgenciasVistaServlet.java
    │   │       └── AgenciaServlet.java
    │   ├── resources/META-INF/
    │   │   └── persistence.xml          # Unidad EurekaBankPU (RESOURCE_LOCAL, validate)
    │   └── webapp/
    │       ├── index.jsp
    │       ├── css/
    │       │   ├── estilos.css
    │       │   └── mapa.css
    │       ├── js/
    │       │   ├── app.js
    │       │   └── mapa.js
    │       └── WEB-INF/views/
    │           ├── login.jsp
    │           ├── dashboard.jsp
    │           ├── perfil.jsp
    │           ├── cuentas.jsp
    │           ├── movimientos.jsp
    │           ├── conversion.jsp
    │           ├── pago-qr.jsp
    │           ├── confirmar-pago.jsp
    │           ├── comprobante.jsp
    │           ├── pago-error.jsp
    │           ├── historial-pagos.jsp
    │           └── agencias.jsp
    └── test/java/com/eurekabank/          # Pruebas unitarias JUnit 5
```

---

## 3. Correcciones Técnicas Detectadas en la Documentación

Al implementar los fragmentos del taller se aplicarán las siguientes correcciones obligatorias para evitar errores de compilación, fallo de validación ORM y brechas de seguridad:

| Área | Hallazgo en el taller | Corrección a aplicar |
| :--- | :--- | :--- |
| `MovimientoServlet` | Multi-catch `NumberFormatException \| IllegalArgumentException` no compila (`NumberFormatException` es subclase de `IllegalArgumentException`). | Capturar únicamente `IllegalArgumentException`. |
| `ConversionServlet` | Falta método `doGet` y no envía tasa ni fecha al JSP. | Implementar `doGet` para mostrar `conversion.jsp` y exponer `tasa` y `fechaReferencia` (Tabla 11 / prueba `INT04`). |
| `PagoService` / `CuentaService` | Capturar `Exception` genérico oculta excepciones de negocio (`IllegalArgumentException`, `SecurityException`, `IllegalStateException`, `NoResultException`). | Relanzar `RuntimeException` de negocio tras `rollback()` y convertir `NoResultException` en error de negocio controlado. |
| Entidades QR (`Establecimiento`, `CodigoQR`, `Pago`) | Faltan getters/setters (`correo`, `fechaRegistro`, `fechaCreacion`) y anotaciones `nullable = false, unique = true` en `id_cuenta_receptora` y `clave_idempotencia`. | Alinear exactamente con el DDL para que `hibernate.hbm2ddl.auto=validate` pase sin errores. |
| Persistencia en Parte 3 | `AgenciaServlet` creaba un segundo `EntityManagerFactory` y usaba Gson sobre entidades JPA. | Reutilizar el `JpaUtil` único y serializar `AgenciaDTO` con **Jackson** (ya incluido en `pom.xml`), evitando dependencias JSON duplicadas. |
| Context Path y Vistas | Parte 3 usaba `/EurekaBank/api/agencias` y `agencias.jsp` fuera de `WEB-INF`. | Unificar context path `/EurekaBankMashup` y proteger `agencias.jsp` en `/WEB-INF/views/agencias.jsp` vía `AgenciasVistaServlet`. |
| Credenciales y Semilla | `persistence.xml` tiene placeholders sin externalización y el SQL usa un hash BCrypt ilustrativo inválido. | Leer `DB_URL`, `DB_USER`, `DB_PASSWORD` desde variables de entorno/propiedades JVM en `JpaUtil` y sembrar hashes BCrypt válidos (`$2a$12$...`). |
| Seguridad en Vistas y POST | Varios JSP de ejemplo usan scriptlets `<%= ... %>` y carecen de token CSRF. | Usar JSTL + EL (`<c:out>` / `fn:escapeXml`) para mitigar XSS y validar token CSRF por sesión en formularios `POST` e idempotencia en servidor. |
| Controladores faltantes | `LoginServlet`, `LogoutServlet`, `DashboardServlet`, `PerfilServlet`, `MovimientoServlet#doGet`, `ComprobanteServlet`, vista `/pago/error` solo están descritos conceptualmente. | Implementarlos completamente para cerrar la navegación entre todos los módulos. |

---

## 4. Fases de Implementación

### Fase 1: Infraestructura, Docker MySQL Provisional y Configuración Base
- **Tareas**:
  1. Crear `docker/docker-compose.yml` con MySQL 8 y volumen persistente, ejecutando automáticamente `01_schema.sql` y `02_seed.sql`.
  2. Redactar `01_schema.sql` con las 8 tablas: `clientes`, `usuarios`, `cuentas`, `movimientos`, `establecimientos`, `codigos_qr`, `pagos`, `agencias` (respetando [image11.png](./img/image11.png) y [image23.png](./img/image23.png)).
  3. Redactar `02_seed.sql` con:
     - Cliente personal (`Juan Pérez`, cuenta `22000012345` con saldo `USD 2500.00` y usuario `jperez` con hash BCrypt válido + un usuario `ADMIN` para emisión/consulta de QR).
     - Titular comercial y establecimiento `Supermercado Los Andes` (cuenta `99000012345` + código QR inicial activo con UUID).
     - Al menos **5 agencias activas** en Ecuador con coordenadas geográficas válidas (`latitud`, `longitud`) y 1 agencia inactiva para pruebas `MAP04`.
  4. Crear `pom.xml` (Java 21, Jakarta Servlet 6.0, JPA 3.1, Hibernate 6.6.15.Final, MySQL Connector/J 9.2.0, Jackson 2.18.3, jBCrypt 0.4, ZXing 3.5.3, JSTL, JUnit 5).
  5. Configurar `persistence.xml` (`EurekaBankPU`, `RESOURCE_LOCAL`, `hibernate.hbm2ddl.auto=validate`) y `JpaUtil.java` con soporte de variables de entorno (`DB_URL`, `DB_USER`, `DB_PASSWORD`) + `AppContextListener`.
- **Verificación**: Levantar Docker MySQL, confirmar creación de tablas/datos y validar compilación Maven (`mvn clean compile`).

### Fase 2: Capa de Modelo (POO + JPA) y Repositorios
- **Tareas**:
  1. Implementar las 8 entidades JPA en `com.eurekabank.model`: `Cliente`, `Usuario`, `Cuenta`, `Movimiento`, `Establecimiento`, `CodigoQR`, `Pago`, `Agencia`.
  2. Implementar los 8 repositorios en `com.eurekabank.repository` usando `JpaUtil` y consultas JPQL parametrizadas.
- **Verificación**: Prueba de arranque de `EurekaBankPU` contra Docker MySQL verificando que `hbm2ddl.auto=validate` no arroja errores de mapeo.

### Fase 3: Core Bancario y Autenticación (`RF01–RF07`, `RF10`)
- **Tareas**:
  1. Implementar `AuthService` (verificación BCrypt y estado activo), `ClienteService`, `CuentaService` (depósitos y retiros con `LockModeType.PESSIMISTIC_WRITE` y reglas de negocio) y `MovimientoService`.
  2. Implementar `AuthFilter` (protección de rutas privadas y control de rol) y `CsrfUtil`.
  3. Implementar `LoginServlet`, `LogoutServlet`, `DashboardServlet`, `PerfilServlet`, `CuentaServlet` y `MovimientoServlet` (`doGet` historial por cuenta validando pertenencia + `doPost` depósito/retiro).
  4. Crear `estilos.css` y las vistas `login.jsp`, `dashboard.jsp` (diseño en tarjetas alineado a [image27.png](./img/image27.png)), `perfil.jsp`, `cuentas.jsp` y `movimientos.jsp`.
- **Verificación**: Ejecutar matriz de pruebas bancarias `CP01–CP08` y validar aislamiento de sesión/cuentas.

### Fase 4: Mashup Web de Conversión Monetaria (`RF08–RF09`)
- **Tareas**:
  1. Definir la interfaz `ExchangeRateProvider` y su implementación `FrankfurterClient` (`https://api.frankfurter.dev/v2/rate/{origen}/{destino}`) usando `java.net.http.HttpClient` con timeouts y `ObjectMapper` (Jackson) para extraer `rate` y `date` en `TasaCambioDTO`.
  2. Implementar `ConversionService` (validación de importe y códigos ISO de 3 letras, manejo de monedas iguales y degradación controlada ante indisponibilidad externa).
  3. Implementar `ConversionServlet` (`doGet` y `doPost`) y la vista `conversion.jsp` mostrando tasa, fecha de publicación y carácter informativo de la conversión.
- **Verificación**: Pruebas `API01–API06` e integración `INT01–INT04`.

### Fase 5: Módulo de Pagos mediante Códigos QR (`RF11–RF21`)
- **Tareas**:
  1. Implementar `QRGenerator` (ZXing PNG 300x300) y `QRService` (generación de token UUID `EUREKABANK|PAY|<token>`).
  2. Implementar `PagoService`:
     - `procesarPago(...)`: validación de formato UUID, comercio y QR activos/no expirados, propiedad de cuenta, moneda, saldo, bloqueo pesimista ordenado por `min`/`max` `idCuenta` (prevención de deadlocks), idempotencia vinculada a sesión y unicidad en BD, débito + crédito + 2 movimientos (`PAGO_QR_SALIDA`, `PAGO_QR_ENTRADA`) + `Pago` en una única transacción ACID.
     - `anularPago(...)` (`RF21`): reversión controlada y auditada de pagos confirmados dentro de transacción ACID.
  3. Implementar servlets: `QRServlet`, `MostrarPagoQRServlet`, `PagoQRServlet`, `ConfirmarPagoServlet`, `AnularPagoServlet`, `ComprobanteServlet`, `HistorialPagosServlet`.
  4. Crear vistas: `pago-qr.jsp` (`html5-qrcode` + entrada manual), `confirmar-pago.jsp`, `comprobante.jsp` ([image26.png](./img/image26.png)), `pago-error.jsp`, `historial-pagos.jsp`.
- **Verificación**: Matriz `QR01–QR16`, prueba end-to-end de saldos (`500.00 -> 454.50` / `1000.00 -> 1045.50`) y pruebas de seguridad (Tabla 29).

### Fase 6: Mashup Localizador de Agencias y Rutas
- **Tareas**:
  1. Implementar `AgenciaService` (filtrado de agencias activas y rango válido `[-90, 90]` / `[-180, 180]`), `AgenciaDTO` y `AgenciaServlet` (`/api/agencias` con Jackson).
  2. Implementar `AgenciasVistaServlet` (`/agencias`), `/WEB-INF/views/agencias.jsp`, `css/mapa.css` y `js/mapa.js`:
     - Mapa con **Leaflet + OpenStreetMap**.
     - Obtención de ubicación con **Geolocation API** + fallback de selección manual en el mapa o coordenadas si se deniega permiso.
     - Consulta a **OSRM** (`alternatives=true&overview=full&geometries=geojson&steps=true`), comparación por criterio (`tiempo` más rápida / `distancia` más corta / `equilibrada`), dibujo de polilínea e instrucciones de recorrido.
- **Verificación**: Matriz `MAP01–MAP12`.

### Fase 7: Pruebas Automatizadas, Empaquetado y Despliegue en AWS RDS + Payara 6
- **Tareas**:
  1. Escribir pruebas unitarias JUnit 5 para `CuentaService`, `ConversionService`, `PagoService` y `AgenciaService`.
  2. Ejecutar `mvn clean package` para generar `target/EurekaBankMashup.war`.
  3. **Transición a AWS RDS (cumplimiento final del taller)**:
     - Provisionar instancia MySQL en **Amazon RDS** (`eurekabank-mysql`), configurar VPC/Security Group (puerto `3306` restringido a la IP de trabajo/servidor) y TLS.
     - Ejecutar `01_schema.sql` y `02_seed.sql` en AWS RDS.
     - Configurar variables `DB_URL` (`jdbc:mysql://<endpoint-rds>:3306/eurekabank_db?useSSL=true&requireSSL=true&serverTimezone=UTC&characterEncoding=UTF-8&connectionCollation=utf8mb4_unicode_ci`), `DB_USER` y `DB_PASSWORD` en Payara Server 6.
  4. Desplegar `EurekaBankMashup.war` en Payara Server 6 y ejecutar la verificación integral completa sobre AWS RDS.

---

## 5. Criterio Global de Aceptación (Rúbrica del Taller)

El proyecto se considerará completado cuando:
- Todas las pruebas `CP01–CP08`, `API01–API06`, `INT01–INT04`, `QR01–QR16` y `MAP01–MAP12` pasen satisfactoriamente primero sobre Docker MySQL y posteriormente conectadas a **AWS RDS for MySQL** desde **Payara Server 6**.
- La navegación desde `dashboard.jsp` integre de forma uniforme: cuentas/movimientos, conversión monetaria, pagos QR, historial/comprobantes, perfil y localizador de agencias.
