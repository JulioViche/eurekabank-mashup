# EurekaBank Mashup Web

Aplicación web empresarial en **Java 21 + Jakarta EE 10 + Hibernate ORM / JPA + MySQL** que integra tres bloques funcionales del taller:

1. **Core bancario y Mashup de Conversión Monetaria (`RF01–RF10`)**: autenticación con BCrypt, gestión de cuentas, saldos, depósitos, retiros, movimientos y conversión de divisas en tiempo real con **Frankfurter API**.
2. **Módulo de Pagos mediante Códigos QR (`RF11–RF21`)**: generación de códigos QR con **ZXing**, escaneo desde navegador con **html5-qrcode**, transacciones ACID con bloqueo pesimista e idempotencia, comprobantes electrónicos, historial y anulación controlada.
3. **Mashup Localizador de Agencias y Rutas**: consulta de agencias activas desde MySQL (`/api/agencias`), mapa interactivo con **Leaflet + OpenStreetMap**, ubicación del cliente con **Geolocation API** (y respaldo manual) y cálculo de rutas alternativas con **OSRM**.

Para la entrega, Payara se conecta a Amazon RDS for MySQL. Sigue la sección 4 para configurar esa conexión. Docker es opcional y sirve para desarrollo local.

---

## Arquitectura MVC y base de datos

- **Modelo:** entidades JPA en `src/main/java/com/eurekabank/model/`, apoyadas por `service/` para reglas de negocio y `repository/` para consultas. Los servicios transaccionales también gestionan operaciones JPA directamente.
- **Vista:** JSP en `src/main/webapp/WEB-INF/views/`, con CSS y JavaScript en `src/main/webapp/`.
- **Controlador:** servlets en `src/main/java/com/eurekabank/controller/`, que reciben las peticiones y seleccionan la vista o respuesta. Algunos consultan repositorios directamente.
- **Persistencia:** `src/main/resources/META-INF/persistence.xml` y `config/JpaUtil.java` configuran Hibernate y la conexión. `database/init/` contiene los scripts compartidos por MySQL local y AWS RDS; `docker/` contiene la infraestructura local.

---

## Abrir y ejecutar en Apache NetBeans

1. **File → Open Project...** y seleccionar la carpeta raíz que contiene `pom.xml`. NetBeans lo reconoce como proyecto **Maven**; no necesita `nbproject/` ni `web.xml` porque los servlets, filtros y listeners están registrados con anotaciones.
2. Verificar en **Tools → Java Platforms** que esté disponible **JDK 21** y usarlo como plataforma del proyecto (`pom.xml` compila con `release 21`).
3. Registrar **Payara Server 6** (Jakarta EE 10) en **Services → Servers** y asignarlo como servidor en las propiedades del proyecto (*Run*). No usar Tomcat 9 porque usa `javax.*` en lugar de `jakarta.*`.
4. Configurar la conexión a MySQL local o AWS RDS según las secciones siguientes y ejecutar **Run Project (F6)**. NetBeans compilará y desplegará en `http://localhost:8080/EurekaBankMashup/`.

> Hibernate no crea ni valida el esquema automáticamente (`hibernate.hbm2ddl.auto=none`). Ejecuta `database/init/01_schema.sql` y `database/init/02_seed.sql` antes de usar la aplicación.

---

## 1. Base de datos provisional con Docker MySQL (Desarrollo Local)

Los scripts compartidos de esquema y datos semilla se encuentran en `database/init/`:
- [01_schema.sql](database/init/01_schema.sql)
- [02_seed.sql](database/init/02_seed.sql)

Copia `docker/.env.example` a `docker/.env` (ignorado por Git) y ajusta estos valores:

| Variable | Uso |
| :--- | :--- |
| `MYSQL_DATABASE` | Nombre de la base de datos creada en el contenedor (`eurekabank_db`). |
| `MYSQL_USER` / `MYSQL_PASSWORD` | Usuario aplicativo usado por la app (`eureka_app` / `eureka_dev_pass`). |
| `MYSQL_ROOT_PASSWORD` | Solo para el contenedor (`root_dev_pass`). |
| `DB_URL` / `DB_USER` / `DB_PASSWORD` | Misma conexión para la app; `JpaUtil` los lee de propiedades JVM, variables de entorno o del `.env` del dominio Payara (sección 3). |

`docker/.env` es leído por Docker Compose; para Payara, coloca esas mismas tres variables en `glassfish/domains/<dominio>/config/.env` como se describe en la sección 3.

### Levantar MySQL (Windows + WSL)
```powershell
wsl docker compose --env-file docker/.env -f docker/docker-compose.yml up -d
```

Docker ejecuta los scripts de `database/init/` solamente al inicializar un volumen nuevo; un volumen existente conserva sus datos y no vuelve a ejecutar los scripts.

Los scripts inician con `SET NAMES utf8mb4;` y la URL JDBC declara `characterEncoding=UTF-8`, de modo que los acentos se guardan y se muestran correctamente. Si un volumen anterior conserva texto doblemente codificado (`DepÃ³sito`), recrea el volumen con `wsl docker compose --env-file docker/.env -f docker/docker-compose.yml down -v` y vuelve a levantarlo.

### Credenciales de prueba incluidas en `02_seed.sql`
- **Cliente (`CLIENTE`)**: usuario `jperez` / contraseña `Eureka123!` (cuenta activa `22000012345`)
- **Administrador (`ADMIN`)**: usuario `admin` / contraseña `Admin123!` (habilitado para `/qr/imagen?id=1`)
- **Comercio de prueba**: `Supermercado Los Andes` — token QR `a3f15d8e-9a21-4e72-8d51-3c7f6b2a91d0`

---

## 2. Compilación, pruebas y empaquetado WAR

```powershell
mvn clean test package
```

Esto ejecuta la suite de pruebas JUnit 5 y genera `target/EurekaBankMashup.war`.

La validación de coordenadas del mapa se comprueba con Node.js:

```powershell
node --test src/test/js/mapa.test.js
```

---

## 3. Despliegue en Payara Server 6

1. Registrar Payara Server 6 (Jakarta EE 10) en Apache NetBeans o usar `asadmin`.
2. Crear un archivo `.env` en `glassfish/domains/<dominio>/config/.env` dentro de la instalación de Payara, con las variables `DB_URL`, `DB_USER` y `DB_PASSWORD`. La aplicación lo lee automáticamente al inicializar JPA; no se empaqueta dentro del WAR.
3. Desplegar `target/EurekaBankMashup.war` y acceder a:
   `http://localhost:8080/EurekaBankMashup/` (o al context root que muestre NetBeans, p. ej. `http://localhost:8080/eurekabank-mashup/`). Verificar con `asadmin get applications.application.EurekaBankMashup.context-root`.

---

## 4. Migración final a Amazon RDS for MySQL (AWS)

1. Crear la instancia MySQL en **Amazon RDS** (`eurekabank-mysql`) y habilitar acceso en el puerto `3306` en el Security Group únicamente desde las IPs autorizadas.
2. Ejecutar [01_schema.sql](database/init/01_schema.sql) y [02_seed.sql](database/init/02_seed.sql) en una base de prueba RDS, usando una cuenta autorizada para crear el esquema. El script de semilla inserta datos de prueba y no está preparado para ejecutarse repetidamente. Crear un usuario aplicativo con permisos limitados sobre `eurekabank_db`.
3. Usar [.env.example](.env.example) de la raíz como plantilla para definir `DB_URL`, `DB_USER` y `DB_PASSWORD` con el endpoint y las credenciales de RDS. Guardar el resultado como `.env` en el directorio `config` del dominio Payara. No subir credenciales a Git.
4. Al inicializar JPA, la aplicación carga automáticamente ese archivo. Si no existe, busca `.env` en el directorio de trabajo del proceso. Para indicar otra ruta, configurar la propiedad JVM `eurekabank.env.file` o la variable `EUREKABANK_ENV_FILE`; si la ruta indicada no existe, el inicio de JPA falla. Las propiedades JVM de JPA y las variables de entorno prevalecen sobre el archivo, en ese orden. El formato admite líneas `CLAVE=valor`, comentarios en líneas separadas y valores entre comillas simples o dobles.
5. La URL usa `sslMode=VERIFY_IDENTITY` para verificar el certificado y el nombre del servidor. Configurar el almacén de confianza de Java usado por Payara con la CA de RDS cuando corresponda; consultar la [documentación de AWS](https://docs.aws.amazon.com/AmazonRDS/latest/UserGuide/ssl-certificate-rotation-mysql.html) y la [de MySQL Connector/J](https://dev.mysql.com/doc/connector-j/en/connector-j-server-authentication.html).
6. Reiniciar/desplegar la aplicación sin modificar código Java.
