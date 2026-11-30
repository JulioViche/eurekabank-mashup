# EurekaBank Mashup Web

Aplicación web empresarial en **Java 21 + Jakarta EE 10 + Hibernate ORM / JPA + MySQL** que integra tres bloques funcionales del taller:

1. **Core bancario y Mashup de Conversión Monetaria (`RF01–RF10`)**: autenticación con BCrypt, gestión de cuentas, saldos, depósitos, retiros, movimientos y conversión de divisas en tiempo real con **Frankfurter API**.
2. **Módulo de Pagos mediante Códigos QR (`RF11–RF21`)**: generación de códigos QR con **ZXing**, escaneo desde navegador con **html5-qrcode**, transacciones ACID con bloqueo pesimista e idempotencia, comprobantes electrónicos, historial y anulación controlada.
3. **Mashup Localizador de Agencias y Rutas**: consulta de agencias activas desde MySQL (`/api/agencias`), mapa interactivo con **Leaflet + OpenStreetMap**, ubicación del cliente con **Geolocation API** (y respaldo manual) y cálculo de rutas alternativas con **OSRM**.

---

## Abrir y ejecutar en Apache NetBeans

1. **File → Open Project...** y seleccionar la carpeta raíz que contiene `pom.xml`. NetBeans lo reconoce como proyecto **Maven**; no necesita `nbproject/` ni `web.xml` porque los servlets, filtros y listeners están registrados con anotaciones.
2. Verificar en **Tools → Java Platforms** que esté disponible **JDK 21** y usarlo como plataforma del proyecto (`pom.xml` compila con `release 21`).
3. Registrar **Payara Server 6** (Jakarta EE 10) en **Services → Servers** y asignarlo como servidor en las propiedades del proyecto (*Run*). No usar Tomcat 9 porque usa `javax.*` en lugar de `jakarta.*`.
4. Levantar MySQL según la sección siguiente y ejecutar **Run Project (F6)**. NetBeans compilará y desplegará en `http://localhost:8080/EurekaBankMashup/`.

> Si se ejecuta sin MySQL disponible, el despliegue fallará al validar el esquema (`hibernate.hbm2ddl.auto=validate`); la aplicación no crea las tablas automáticamente.

---

## 1. Base de datos provisional con Docker MySQL (Desarrollo Local)

Los scripts de esquema y datos semilla se encuentran en `docker/init/`:
- [01_schema.sql](docker/init/01_schema.sql)
- [02_seed.sql](docker/init/02_seed.sql)

Copia `docker/.env.example` a `docker/.env` (ignorado por Git) y ajusta estos valores:

| Variable | Uso |
| :--- | :--- |
| `MYSQL_DATABASE` | Nombre de la base de datos creada en el contenedor (`eurekabank_db`). |
| `MYSQL_USER` / `MYSQL_PASSWORD` | Usuario aplicativo usado por la app (`eureka_app` / `eureka_dev_pass`). |
| `MYSQL_ROOT_PASSWORD` | Solo para el contenedor (`root_dev_pass`). |
| `DB_URL` / `DB_USER` / `DB_PASSWORD` | Misma conexión para Payara/NetBeans; `JpaUtil` los lee del entorno o propiedades JVM. |

### Levantar MySQL (Windows + WSL)
```powershell
wsl docker compose --env-file docker/.env -f docker/docker-compose.yml up -d
```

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
2. Configurar las variables de entorno / propiedades JVM si se conecta a un servidor distinto al Docker local:
   - `DB_URL`
   - `DB_USER`
   - `DB_PASSWORD`
3. Desplegar `target/EurekaBankMashup.war` y acceder a:
   `http://localhost:8080/EurekaBankMashup/`

---

## 4. Migración final a Amazon RDS for MySQL (AWS)

1. Crear la instancia MySQL en **Amazon RDS** (`eurekabank-mysql`) y habilitar acceso en el puerto `3306` en el Security Group únicamente desde las IPs autorizadas.
2. Ejecutar [01_schema.sql](docker/init/01_schema.sql) y [02_seed.sql](docker/init/02_seed.sql) en la instancia RDS (creando un usuario aplicativo con permisos limitados sobre `eurekabank_db`).
3. Configurar en Payara Server 6 (o variables de entorno del servidor):
   ```text
   DB_URL=jdbc:mysql://<endpoint-rds>:3306/eurekabank_db?useSSL=true&requireSSL=true&serverTimezone=UTC
   DB_USER=<usuario_aplicacion>
   DB_PASSWORD=<contrasena_segura>
   ```
4. Reiniciar/desplegar la aplicación sin modificar código Java.
