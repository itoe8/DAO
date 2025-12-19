package dao.oracle;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 * Classe abstracta per gestionar connexions a Oracle
 */
public abstract class AbstractDAOOracle {
    protected Connection conn;

    public AbstractDAOOracle() {
    }

    public void obrirConnexio() throws SQLException {
        // URL de connexió a Oracle en la VM ISARD
        String url = "jdbc:oracle:thin:@10.2.140.182:1521/XEPDB1"; 
        String usuario = "alumne";      // Canvia per l'usuari Oracle assignat
        String contraseña = "alumne"; // Canvia per la contrasenya Oracle assignada

        // Obrir connexió
        conn = DriverManager.getConnection(url, usuario, contraseña);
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
