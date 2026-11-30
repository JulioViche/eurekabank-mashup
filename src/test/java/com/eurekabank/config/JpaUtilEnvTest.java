package com.eurekabank.config;

import java.lang.reflect.Method;
import java.lang.reflect.InvocationTargetException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

public class JpaUtilEnvTest {
    @Test
    public void cargaElArchivoYDaPrioridadALaPropiedadJvm(@TempDir Path dir) throws Exception {
        assumeTrue(System.getenv("DB_URL") == null && System.getenv("DB_PASSWORD") == null);
        Path env = dir.resolve(".env");
        Files.writeString(env, "# configuracion\nDB_URL=jdbc:mysql://rds/eurekabank_db?x=1&y=2\n"
            + "DB_USER=usuario_archivo\nDB_PASSWORD='clave=con#simbolos'\n");
        String oldFile = System.getProperty("eurekabank.env.file");
        String oldUser = System.getProperty("jakarta.persistence.jdbc.user");
        try {
            System.setProperty("eurekabank.env.file", env.toString());
            System.setProperty("jakarta.persistence.jdbc.user", "usuario_jvm");
            Method method = JpaUtil.class.getDeclaredMethod("cargarPropiedadesOverride");
            method.setAccessible(true);
            @SuppressWarnings("unchecked") Map<String, Object> properties = (Map<String, Object>) method.invoke(null);
            assertEquals("jdbc:mysql://rds/eurekabank_db?x=1&y=2", properties.get("jakarta.persistence.jdbc.url"));
            assertEquals("usuario_jvm", properties.get("jakarta.persistence.jdbc.user"));
            assertEquals("clave=con#simbolos", properties.get("jakarta.persistence.jdbc.password"));
        } finally {
            if (oldFile == null) System.clearProperty("eurekabank.env.file");
            else System.setProperty("eurekabank.env.file", oldFile);
            if (oldUser == null) System.clearProperty("jakarta.persistence.jdbc.user");
            else System.setProperty("jakarta.persistence.jdbc.user", oldUser);
        }
    }

    @Test
    public void cargaElArchivoDelDominioPayara(@TempDir Path dir) throws Exception {
        assumeTrue(System.getenv("EUREKABANK_ENV_FILE") == null && System.getenv("DB_URL") == null);
        Path config = Files.createDirectories(dir.resolve("config"));
        Files.writeString(config.resolve(".env"), "DB_URL=jdbc:mysql://rds/dominio\n");
        String oldFile = System.getProperty("eurekabank.env.file");
        String oldDomain = System.getProperty("com.sun.aas.instanceRoot");
        String oldUrl = System.getProperty("jakarta.persistence.jdbc.url");
        try {
            System.clearProperty("eurekabank.env.file");
            System.clearProperty("jakarta.persistence.jdbc.url");
            System.setProperty("com.sun.aas.instanceRoot", dir.toString());
            Method method = JpaUtil.class.getDeclaredMethod("cargarPropiedadesOverride");
            method.setAccessible(true);
            @SuppressWarnings("unchecked") Map<String, Object> properties = (Map<String, Object>) method.invoke(null);
            assertEquals("jdbc:mysql://rds/dominio", properties.get("jakarta.persistence.jdbc.url"));
        } finally {
            if (oldFile == null) System.clearProperty("eurekabank.env.file");
            else System.setProperty("eurekabank.env.file", oldFile);
            if (oldDomain == null) System.clearProperty("com.sun.aas.instanceRoot");
            else System.setProperty("com.sun.aas.instanceRoot", oldDomain);
            if (oldUrl == null) System.clearProperty("jakarta.persistence.jdbc.url");
            else System.setProperty("jakarta.persistence.jdbc.url", oldUrl);
        }
    }

    @Test
    public void fallaSiElArchivoExplicitoNoExiste(@TempDir Path dir) throws Exception {
        String oldFile = System.getProperty("eurekabank.env.file");
        try {
            System.setProperty("eurekabank.env.file", dir.resolve("no-existe").toString());
            Method method = JpaUtil.class.getDeclaredMethod("cargarPropiedadesOverride");
            method.setAccessible(true);
            InvocationTargetException error = assertThrows(InvocationTargetException.class, () -> method.invoke(null));
            assertInstanceOf(IllegalStateException.class, error.getCause());
        } finally {
            if (oldFile == null) System.clearProperty("eurekabank.env.file");
            else System.setProperty("eurekabank.env.file", oldFile);
        }
    }
}
