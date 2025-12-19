package dao.oracle;

import dao.IDAOProvincia;
import model.Provincia;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementació de IDAOProvincia per a Oracle.
 * Permet obtenir totes les províncies de la base de dades.
 */
public class DAOProvinciaOracle extends AbstractDAOOracle implements IDAOProvincia {

    /**
     * Retorna totes les províncies de la taula PROVINCIA.
     * @return Llista de províncies
     */
    public List<Provincia> llistarTots() throws SQLException {
        List<Provincia> provincies = new ArrayList<>();
        String sql = "SELECT * FROM PROVINCIA ORDER BY NOM";

        try {
            obrirConnexio();
            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(sql)) {

                while (rs.next()) {
                    Provincia p = new Provincia(
                        rs.getString("CODI"),
                        rs.getString("NOM")
                    );
                    provincies.add(p);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error en obtenir províncies:");
            e.printStackTrace();
        } finally {
            tancarConnexio();
        }

        return provincies;
    }

    @Override
    public void select() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}