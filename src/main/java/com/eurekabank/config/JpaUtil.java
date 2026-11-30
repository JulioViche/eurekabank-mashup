package com.eurekabank.config;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import org.hibernate.jpa.boot.spi.Bootstrap;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

/**
 * Administra una unica instancia de EntityManagerFactory para toda la aplicacion.
 * Permite sobreescribir la conexion via propiedades del sistema, variables de entorno o archivo .env
 * (Docker MySQL local en desarrollo y Amazon RDS for MySQL en AWS en produccion/entrega).
 */
public final class JpaUtil {

    private static final String PERSISTENCE_UNIT = "EurekaBankPU";
    private static volatile EntityManagerFactory factory;

    private JpaUtil() {
    }

    private static EntityManagerFactory getFactory() {
        if (factory == null || !factory.isOpen()) {
            synchronized (JpaUtil.class) {
                if (factory == null || !factory.isOpen()) {
                    factory = crearFactory(cargarPropiedadesOverride());
                }
            }
        }
        return factory;
    }

    private static EntityManagerFactory crearFactory(Map<String, Object> propiedades) {
        // Payara no debe inicializar esta unidad antes de que JpaUtil cargue la conexión.
        return Bootstrap.getEntityManagerFactoryBuilder(
            JpaUtil.class.getResource("/eurekabank/META-INF/persistence.xml"),
            PERSISTENCE_UNIT,
            propiedades
        ).build();
    }

    /**
     * Lee propiedades de conexion desde propiedades JVM, variables de entorno o archivo .env.
     * En pruebas automatizadas tambien permite usar un datasource en memoria (ej. H2).
     */
    private static Map<String, Object> cargarPropiedadesOverride() {
        Map<String, Object> props = new HashMap<>();
        Map<String, String> archivo = cargarArchivoEnv();
        putIfPresent(props, archivo, "jakarta.persistence.jdbc.driver", "DB_DRIVER");
        putIfPresent(props, archivo, "jakarta.persistence.jdbc.url", "DB_URL");
        putIfPresent(props, archivo, "jakarta.persistence.jdbc.user", "DB_USER");
        putIfPresent(props, archivo, "jakarta.persistence.jdbc.password", "DB_PASSWORD");
        putIfPresent(props, archivo, "hibernate.connection.trustCertificateKeyStoreUrl", "DB_TRUSTSTORE_URL");
        putIfPresent(props, archivo, "hibernate.connection.trustCertificateKeyStoreType", "DB_TRUSTSTORE_TYPE");
        putIfPresent(props, archivo, "hibernate.connection.trustCertificateKeyStorePassword", "DB_TRUSTSTORE_PASSWORD");
        putIfPresent(props, archivo, "hibernate.dialect", "HIBERNATE_DIALECT");
        putIfPresent(props, archivo, "hibernate.hbm2ddl.auto", "HIBERNATE_HBM2DDL_AUTO");
        putIfPresent(props, archivo, "hibernate.show_sql", "HIBERNATE_SHOW_SQL");
        return props;
    }

    private static Map<String, String> cargarArchivoEnv() {
        String ruta = System.getProperty("eurekabank.env.file");
        if (ruta == null || ruta.isBlank()) {
            ruta = System.getenv("EUREKABANK_ENV_FILE");
        }
        boolean explicita = ruta != null && !ruta.isBlank();
        Path archivo;
        if (explicita) {
            archivo = Path.of(ruta);
        } else {
            String dominio = System.getProperty("com.sun.aas.instanceRoot");
            Path archivoDominio = dominio == null ? null : Path.of(dominio, "config", ".env");
            archivo = archivoDominio != null && Files.exists(archivoDominio) ? archivoDominio : Path.of(".env");
        }
        if (!explicita && !Files.exists(archivo)) {
            return Map.of();
        }
        try {
            Map<String, String> valores = new HashMap<>();
            for (String linea : Files.readAllLines(archivo)) {
                String texto = linea.trim();
                if (texto.isEmpty() || texto.startsWith("#")) continue;
                int separador = texto.indexOf('=');
                if (separador <= 0) throw new IllegalStateException("Formato inválido en archivo .env");
                String clave = texto.substring(0, separador).trim();
                String valor = texto.substring(separador + 1).trim();
                if (valor.startsWith("\"") || valor.startsWith("'")) {
                    if (valor.length() < 2 || valor.charAt(valor.length() - 1) != valor.charAt(0)) {
                        throw new IllegalStateException("Comillas sin cerrar en archivo .env");
                    }
                    valor = valor.substring(1, valor.length() - 1);
                }
                valores.put(clave, valor);
            }
            return valores;
        } catch (IOException e) {
            throw new IllegalStateException("No se pudo leer el archivo .env de EurekaBank", e);
        }
    }

    private static void putIfPresent(Map<String, Object> props, Map<String, String> archivo, String jpaKey, String envKey) {
        String value = System.getProperty(jpaKey);
        if (value == null || value.isBlank()) {
            value = System.getenv(envKey);
        }
        if (value == null || value.isBlank()) {
            value = archivo.get(envKey);
        }
        if (value != null && !value.isBlank()) {
            props.put(jpaKey, value);
        }
    }

    public static EntityManager getEntityManager() {
        return getFactory().createEntityManager();
    }

    /**
     * Reinicializa la fabrica con propiedades personalizadas (util para pruebas de integracion).
     */
    public static synchronized void initWithProperties(Map<String, Object> customProps) {
        close();
        factory = crearFactory(customProps);
    }

    public static synchronized void close() {
        if (factory != null && factory.isOpen()) {
            factory.close();
        }
        factory = null;
    }
}
