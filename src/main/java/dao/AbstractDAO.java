package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Classe abstracta per gestionar la connexió a la base de dades.
 */
public abstract class AbstractDAO {
    protected Connection conn;

    public AbstractDAO() {
    }

    public void obrirConnexio() throws SQLException {
        conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/projecte1", "usuari", "password");
    }

    public void tancarConnexio() throws SQLException {
        if (conn != null && !conn.isClosed()) {
            conn.close();
        }
    }

    public PreparedStatement prepararStatement(String sql) throws SQLException {
        return conn.prepareStatement(sql);
    }
}