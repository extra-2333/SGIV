package com.sgiv.util;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public final class ConexionBD {

    private static ConexionBD instancia;

    private final String url;
    private final String usuario;
    private final String clave;

    private ConexionBD() {
        Properties propiedades = new Properties();
        try (InputStream entrada = ConexionBD.class.getResourceAsStream("/db.properties")) {
            propiedades.load(entrada);
        } catch (IOException | NullPointerException e) {
            throw new IllegalStateException("No se pudo leer el archivo db.properties", e);
        }
        this.url = System.getProperty("sgiv.db.url", propiedades.getProperty("db.url"));
        this.usuario = System.getProperty("sgiv.db.usuario", propiedades.getProperty("db.usuario"));
        this.clave = System.getProperty("sgiv.db.clave", propiedades.getProperty("db.clave", ""));
    }

    public static synchronized ConexionBD obtenerInstancia() {
        if (instancia == null) {
            instancia = new ConexionBD();
        }
        return instancia;
    }

    public Connection obtenerConexion() throws SQLException {
        return DriverManager.getConnection(url, usuario, clave);
    }
}
