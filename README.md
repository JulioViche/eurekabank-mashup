# EurekaBank Mashup Web

Aplicación web empresarial en **Java 21 + Jakarta EE 10 + Hibernate ORM / JPA + MySQL** que integra tres bloques funcionales del taller:

1. **Core bancario y Mashup de Conversión Monetaria (`RF01–RF10`)**: autenticación con BCrypt, gestión de cuentas, saldos, depósitos, retiros, movimientos y conversión de divisas en tiempo real con **Frankfurter API**.
2. **Módulo de Pagos mediante Códigos QR (`RF11–RF21`)**: generación de códigos QR con **ZXing**, escaneo desde navegador con **html5-qrcode**, transacciones ACID con bloqueo pesimista e idempotencia, comprobantes electrónicos, historial y anulación controlada.
3. **Mashup Localizador de Agencias y Rutas**: consulta de agencias activas desde MySQL mediante SOAP (`/soap/eurekabank`), mapa interactivo con **Leaflet + OpenStreetMap**, ubicación del cliente con **Geolocation API** (y respaldo manual) y cálculo de rutas alternativas con **OSRM**.

Para la entrega, Payara se conecta a Amazon RDS for MySQL. Sigue la sección 4 para configurar esa conexión. Docker es opcional y sirve para desarrollo local.

---

## Arquitectura MVC y base de datos

- **Modelo:** entidades JPA en `src/main/java/com/eurekabank/model/`, apoyadas por `service/` para reglas de negocio y `repository/` para consultas. Los servicios transaccionales también gestionan operaciones JPA directamente.
- **Vista:** JSP en `src/main/webapp/WEB-INF/views/`, con CSS y JavaScript en `src/main/webapp/`.
- **Controlador:** servlets en `src/main/java/com/eurekabank/controller/`, que reciben las peticiones y seleccionan la vista o respuesta. Algunos consultan repositorios directamente.
- **Persistencia:** `src/main/resources/eurekabank/META-INF/persistence.xml` y `config/JpaUtil.java` configuran Hibernate y la conexión. `database/init/` contiene los scripts compartidos por MySQL local y AWS RDS; `docker/` contiene la infraestructura local.

---

## Abrir y ejecutar en Apache NetBeans

1. **File → Open Project...** y seleccionar la carpeta raíz que contiene `pom.xml`. NetBeans lo reconoce como proyecto **Maven**. Los servlets, filtros y listeners usan anotaciones; `WEB-INF/web.xml` registra la ruta SOAP.
2. Verificar en **Tools → Java Platforms** que esté disponible **JDK 21** y usarlo como plataforma del proyecto (`pom.xml` compila con `release 21`).
3. Registrar la instalación de **Payara Server** en **Services → Servers** y asignarla al proyecto (*Run*). El despliegue local con Amazon RDS se verificó en Payara Server 7.2026.10 y Java 21.
4. Configurar la conexión a MySQL local o AWS RDS según las secciones siguientes y ejecutar **Run Project (F6)**. NetBeans compilará y desplegará en `http://localhost:8080/EurekaBankMashup/`.

> Hibernate no crea ni valida el esquema automáticamente (`hibernate.hbm2ddl.auto=none`). Ejecuta `database/init/01_schema.sql` y `database/init/02_seed.sql` antes de usar la aplicación.

---

## 1. Base de datos provisional con Docker MySQL (Desarrollo Local)

Los scripts compartidos de esquema y datos semilla se encuentran en `database/init/`:
- [01_schema.sql](database/init/01_schema.sql)
- [02_seed.sql](database/init/02_seed.sql)
- [03_cuentas_prueba.sql](database/init/03_cuentas_prueba.sql)

Copia `docker/.env.example` a `docker/.env` (ignorado por Git) y ajusta estos valores:

| Variable | Uso |
| :--- | :--- |
| `MYSQL_DATABASE` | Nombre de la base de datos creada en el contenedor (`eurekabank_db`). |
| `MYSQL_USER` / `MYSQL_PASSWORD` | Usuario aplicativo usado por la app (`eureka_app` / `eureka_dev_pass`). |
| `MYSQL_ROOT_PASSWORD` | Solo para el contenedor (`root_dev_pass`). |

Docker Compose lee `docker/.env`. Para configurar Payara con MySQL local, indica ese archivo mediante `EUREKABANK_ENV_FILE` o copia los valores `MYSQL_*` al `.env` del dominio. Una `DB_URL` explícita tiene prioridad sobre la URL derivada.

### Levantar MySQL (Windows + WSL)
```powershell
wsl docker compose --env-file docker/.env -f docker/docker-compose.yml up -d
```

Docker ejecuta los scripts de `database/init/` solamente al inicializar un volumen nuevo; un volumen existente conserva sus datos y no vuelve a ejecutar los scripts.

Los scripts usan `utf8mb4` y la URL JDBC local declara `characterEncoding=UTF-8` para conservar los acentos.

### Credenciales de prueba incluidas en los scripts de semilla
- **Cliente (`CLIENTE`)**: usuario `jperez` / contraseña `Eureka123!` (cuenta activa `22000012345`)
- **Clientes adicionales**: `mlopez` (cuenta `22000100001`), `candrade` (`22000100002`) y `atorres` (`22000100003`); contraseña de prueba `Eureka123!` para los tres. Sus saldos iniciales son USD 1200, 800 y 1500 respectivamente.
- **Administrador (`ADMIN`)**: usuario `admin` / contraseña `Admin123!` (habilitado para `/qr/imagen?id=1`)
- **Comercio de prueba**: `Supermercado Los Andes` — token QR `a3f15d8e-9a21-4e72-8d51-3c7f6b2a91d0`

---

## 2. Compilación, pruebas y empaquetado WAR

```powershell
mvn clean test package
```

Esto ejecuta la suite de pruebas JUnit 5 y genera `target/EurekaBankMashup.war`.
El objetivo `clean` elimina `target`; conserva antes cualquier archivo personal guardado allí.

La validación de coordenadas del mapa se comprueba con Node.js:

```powershell
node --test src/test/js/mapa.test.js
```

---

## 3. Despliegue en Payara Server

1. Registrar Payara Server en Apache NetBeans o usar `asadmin`.
2. Crear un archivo `.env` en `glassfish/domains/<dominio>/config/.env` dentro de la instalación de Payara, con las variables `DB_URL`, `DB_USER` y `DB_PASSWORD`. La aplicación lo lee automáticamente al inicializar JPA; no se empaqueta dentro del WAR.
3. Desplegar `target/EurekaBankMashup.war` y acceder a:
   `http://localhost:8080/EurekaBankMashup/` (o al context root que muestre NetBeans, p. ej. `http://localhost:8080/eurekabank-mashup/`). Verificar con `asadmin get applications.application.EurekaBankMashup.context-root`.

El contrato SOAP está disponible en `http://localhost:8080/EurekaBankMashup/soap/eurekabank?wsdl`.
La operación `iniciarSesion` devuelve un token CSRF y establece una cookie de sesión; conserva ambos para las llamadas posteriores y envía el token en las operaciones que modifican datos. El servicio requiere HTTPS para conexiones que no provengan directamente del equipo local.

---

## 4. Migración final a Amazon RDS for MySQL (AWS)

1. Crear la instancia MySQL en **Amazon RDS** (`eurekabank-mysql`) y habilitar acceso en el puerto `3306` en el Security Group únicamente desde las IPs autorizadas.
2. Ejecutar [01_schema.sql](database/init/01_schema.sql), [02_seed.sql](database/init/02_seed.sql) y [03_cuentas_prueba.sql](database/init/03_cuentas_prueba.sql) en una base de prueba RDS, usando una cuenta autorizada. El script `02_seed.sql` no está preparado para ejecutarse repetidamente; `03_cuentas_prueba.sql` agrega las cuentas faltantes sin modificar saldos existentes. Crear un usuario aplicativo con permisos limitados sobre `eurekabank_db`.
3. Copiar [.env.example](.env.example) y seguir la [guía de RDS y Payara](AGENTS.md#configurar-payara-con-rds) para obtener las credenciales, configurar TLS y verificar el inicio de sesión.
   También puedes omitir `DB_URL` y usar `RDS_ENDPOINT`, `DB_NAME` y `DB_PORT`. En ese caso, completa las tres variables `DB_TRUSTSTORE_*` para el almacén dedicado que requiere la URL generada.
