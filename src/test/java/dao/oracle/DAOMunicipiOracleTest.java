package dao.oracle;

import java.sql.SQLException;
import java.util.List;
import model.Municipi;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test per a la classe DAOMunicipiOracle.
 * Només comprova el mètode llistarTots().
 */
public class DAOMunicipiOracleTest {

    @Test
    public void testLlistarTots() throws SQLException {
        System.out.println("Prova de llistarTots() de DAOMunicipiOracle");

        DAOMunicipiOracle dao = new DAOMunicipiOracle();
        List<Municipi> municipis = dao.llistarTots();

        // Comprovem que la llista no és nul·la
        assertNotNull(municipis, "La llista de municipis no hauria de ser nul·la");

        // Comprovem que hi ha algun municipi a la taula
        assertTrue(municipis.size() > 0, "No s'han trobat municipis a la base de dades");

        // Mostrem per consola els municipis trobats
        for (Municipi m : municipis) {
            System.out.println("Codi Municipi: " + m.getcodiMunicipi() + " | Nom:  " + m.getNom() + " |Codi Provincia: " + m.getProvincia());
        }
    }
}