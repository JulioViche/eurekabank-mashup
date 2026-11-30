package com.eurekabank.config;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.util.HashMap;
import java.util.Map;

/**
 * Administra una unica instancia de EntityManagerFactory para toda la aplicacion.
 * Permite sobreescribir la conexion via propiedades del sistema o variables de entorno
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
                    factory = Persistence.createEntityManagerFactory(
                        PERSISTENCE_UNIT,
                        cargarPropiedadesOverride()
                    );
                }
            }
        }
        return factory;
    }

    /**
     * Lee propiedades de conexion desde System properties o variables de entorno.
     * En pruebas automatizadas tambien permite usar un datasource en memoria (ej. H2).
     */
    private static Map<String, Object> cargarPropiedadesOverride() {
        Map<String, Object> props = new HashMap<>();
        putIfPresent(props, "jakarta.persistence.jdbc.driver", "DB_DRIVER");
        putIfPresent(props, "jakarta.persistence.jdbc.url", "DB_URL");
        putIfPresent(props, "jakarta.persistence.jdbc.user", "DB_USER");
        putIfPresent(props, "jakarta.persistence.jdbc.password", "DB_PASSWORD");
        putIfPresent(props, "hibernate.dialect", "HIBERNATE_DIALECT");
        putIfPresent(props, "hibernate.hbm2ddl.auto", "HIBERNATE_HBM2DDL_AUTO");
        putIfPresent(props, "hibernate.show_sql", "HIBERNATE_SHOW_SQL");
        return props;
    }

    private static void putIfPresent(Map<String, Object> props, String jpaKey, String envKey) {
        String value = System.getProperty(jpaKey);
        if (value == null || value.isBlank()) {
            value = System.getenv(envKey);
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
        factory = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT, customProps);
    }

    public static synchronized void close() {
        if (factory != null && factory.isOpen()) {
            factory.close();
        }
        factory = null;
    }
}
