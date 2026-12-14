package Datos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    // ===== CONFIGURACIÓN: si cambias de compu, cambia SOLO estas líneas =====
    private static final String HOST    = "localhost";
    private static final String PUERTO  = "3307";
    private static final String BD      = "bd_bidonesagua_v2";
    private static final String USUARIO = "root";
    private static final String CLAVE   = "";
    private static final String URL = "jdbc:mysql://" + HOST + ":" + PUERTO + "/" + BD
            + "?useSSL=false&allowPublicKeyRetrieval=true&characterEncoding=UTF-8";

    private static Conexion instance;
    private Connection connection;

    private Conexion() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(URL, USUARIO, CLAVE);
        } catch (ClassNotFoundException e) {
            throw new SQLException("No se encontró el driver MySQL (falta el .jar en Libraries).", e);
        }
    }

    public static synchronized Conexion getInstance() throws SQLException {
        if (instance == null || instance.connection == null || instance.connection.isClosed()) {
            instance = new Conexion();
        }
        return instance;
    }

    public Connection getConection() {
        return connection;
    }
}