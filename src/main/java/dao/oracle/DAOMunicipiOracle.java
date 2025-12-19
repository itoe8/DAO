package dao.oracle;

import dao.IDAOMunicipi;
import model.Municipi;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementació de IDAOMunicipi per a Oracle.
 * Només implementa el mètode per llistar tots els municipis.
 */
public class DAOMunicipiOracle extends AbstractDAOOracle implements IDAOMunicipi {

    public List<Municipi> llistarTots() throws SQLException {
        List<Municipi> municipis = new ArrayList<>();
        String sql = "SELECT CODI_MUNICIPI, CODI_PROVINCIA, NOM FROM MUNICIPI ORDER BY NOM";

        try {
            // Obrim connexió si no està oberta
            obrirConnexio();

            // Preparem el statement
            try (PreparedStatement ps = prepararStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                // Recorrem el resultset
                while (rs.next()) {
                    Municipi m = new Municipi(
                        rs.getString("CODI_MUNICIPI"),
                        rs.getString("CODI_PROVINCIA"),
                        rs.getString("NOM")
                    );
                    municipis.add(m);
                }
            }

        } catch (SQLException e) {
            System.err.println("Error en obtenir municipis:");
            e.printStackTrace();
        } finally {
            tancarConnexio(); // Bona pràctica: tanquem sempre la connexió
        }

        return municipis;
    }

    @Override
    public void select() {
        throw new UnsupportedOperationException("Mètode no implementat encara.");
    }
}