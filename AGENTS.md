# EurekaBank

- Ejecuta Maven con Java 21. Payara ejecuta el WAR y Amazon RDS for MySQL aloja la base de entrega. Para desarrollo local opcional, sigue la sección de Docker del [README](README.md).
- Usa [la plantilla de RDS](.env.example) y guarda los valores reales en un `.env` local fuera del WAR. Publica solo la plantilla. Conserva `sslMode=VERIFY_IDENTITY` para RDS.
- Para repetir la verificación de despliegue, consulta el [informe de aceptación](docs/VERIFICACION_ACEPTACION.md).

## Configurar Payara con RDS

1. En **AWS → RDS → Databases → tu instancia → Connectivity & security**, copia **Endpoint** y **Port**. Reemplaza el host y el puerto en `DB_URL` y conserva `/eurekabank_db` y los parámetros de TLS. Usa el nombre DNS que da AWS. [Cómo obtener los datos de conexión en RDS](https://docs.aws.amazon.com/AmazonRDS/latest/UserGuide/USER_ConnectToInstance.html).
2. Obtén `DB_USER` y `DB_PASSWORD` de quien administre MySQL o del gestor de secretos donde se guardaron al crear la cuenta dedicada. Son credenciales de MySQL, distintas de las de AWS, de los usuarios de prueba de EurekaBank y del almacén PKCS12. Si se perdió la contraseña, pide al administrador que la rote. La cuenta dedicada requiere `REQUIRE SSL`, `SELECT` sobre las ocho tablas, `INSERT` sobre `cuentas`, `movimientos`, `codigos_qr` y `pagos`, y `UPDATE` sobre `cuentas` y `pagos`. Si ya existe, confirma que tenga `INSERT` sobre `cuentas` para permitir el registro desde la aplicación.
3. Guarda el `.env` en `glassfish/domains/<dominio>/config/.env`. Si prefieres el `.env` del repositorio, establece `EUREKABANK_ENV_FILE` con su ruta absoluta en el entorno del proceso que inicia Payara. Por ejemplo, en PowerShell, desde la raíz del repositorio:

   ```powershell
   $env:EUREKABANK_ENV_FILE = (Resolve-Path -LiteralPath .env).Path
   ```

   Inicia Payara desde esa sesión para que herede la variable. Si lo inicia NetBeans, guarda la variable en el entorno de usuario de Windows y vuelve a abrir NetBeans antes de iniciar Payara. La propiedad JVM `-Deurekabank.env.file=...` es otra forma de indicar el archivo y tiene prioridad sobre `EUREKABANK_ENV_FILE`. Para cada valor de conexión, una propiedad JVM explícita o una variable del proceso prevalece sobre el `.env`, en ese orden.

4. Reinicia la aplicación para volver a leer el archivo y comprueba que puedes iniciar sesión y que **Mis cuentas** muestra los datos de RDS. Si falla, revisa primero el `.env` efectivo, el acceso al puerto desde Payara y el error de TLS o autenticación en `server.log`.

## Usar el PKCS12 en otra máquina

Copia el archivo `.p12` que contiene las CA raíz de RDS a una carpeta legible por el usuario que ejecuta Payara. Usa la contraseña con la que se creó ese archivo. `DB_TRUSTSTORE_URL` es una URL `file:` absoluta de **esa máquina**. En Windows puedes obtenerla en PowerShell con `([Uri]::new((Resolve-Path -LiteralPath $truststore).Path)).AbsoluteUri`, donde `$truststore` contiene la ruta al archivo.

```dotenv
DB_TRUSTSTORE_URL=file:///C:/EurekaBank/certs/eurekabank-rds.p12
DB_TRUSTSTORE_TYPE=PKCS12
DB_TRUSTSTORE_PASSWORD=reemplazar_con_la_contrasena_del_p12
```

En Linux, el valor equivalente puede ser `file:///opt/eurekabank/certs/eurekabank-rds.p12`. Si el Java de Payara ya confía en la CA de RDS, puedes omitir las tres variables. Mantén `fallbackToSystemKeyStore=false` para que Connector/J no presente a RDS el certificado de cliente de Payara. [Configuración TLS de Connector/J](https://dev.mysql.com/doc/connector-j/en/connector-j-connp-props-security.html).

### Crear el PKCS12 con PowerShell 7

Usa la región de la instancia. Este ejemplo importa por separado las raíces del [paquete regional oficial de AWS](https://docs.aws.amazon.com/AmazonRDS/latest/UserGuide/UsingWithRDS.SSL.html#UsingWithRDS.SSL.CertificatesAllRegions). Configura `JAVA_HOME` en esa sesión para que apunte al JDK 21 y ajusta la carpeta de destino antes de ejecutar:

```powershell
$region = 'us-east-2'
$certDir = 'C:\EurekaBank\certs'
$keytool = Join-Path $env:JAVA_HOME 'bin\keytool.exe'
New-Item -ItemType Directory -Force -Path $certDir | Out-Null
$truststore = Join-Path $certDir 'eurekabank-rds.p12'
if (Test-Path -LiteralPath $truststore) { throw 'El PKCS12 ya existe. Usa otra ruta para crear uno nuevo.' }

$bundle = Invoke-WebRequest -Uri "https://truststore.pki.rds.amazonaws.com/$region/$region-bundle.pem"
$pem = $bundle.Content
if ($pem -is [byte[]]) { $pem = [Text.Encoding]::ASCII.GetString($pem) }

$env:EUREKA_CERT_PASSWORD = Read-Host 'Contraseña nueva del PKCS12 (mínimo 6 caracteres)' -MaskInput
try {
    foreach ($entry in [regex]::Matches($pem, '(?s)-----BEGIN CERTIFICATE-----.*?-----END CERTIFICATE-----')) {
        $cert = [Security.Cryptography.X509Certificates.X509Certificate2]::CreateFromPem($entry.Value)
        if ($cert.Subject -ne $cert.Issuer) { continue }
        $entry.Value | & $keytool -importcert -noprompt -alias "rds-$($cert.Thumbprint)" -keystore $truststore -storetype PKCS12 -storepass:env EUREKA_CERT_PASSWORD
        if ($LASTEXITCODE -ne 0) { throw 'Falló la importación de una CA raíz.' }
    }
    & $keytool -list -keystore $truststore -storetype PKCS12 -storepass:env EUREKA_CERT_PASSWORD
    if ($LASTEXITCODE -ne 0) { throw 'No se pudo abrir el PKCS12 generado.' }
    ([Uri]::new((Resolve-Path -LiteralPath $truststore).Path)).AbsoluteUri
} finally {
    Remove-Item Env:EUREKA_CERT_PASSWORD
}
```

Copia la última línea de salida a `DB_TRUSTSTORE_URL`, usa `PKCS12` como tipo y la contraseña que elegiste para `DB_TRUSTSTORE_PASSWORD`. [Opciones de Java keytool](https://docs.oracle.com/en/java/javase/21/docs/specs/man/keytool.html).
