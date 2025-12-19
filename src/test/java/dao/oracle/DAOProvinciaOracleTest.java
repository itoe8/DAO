package dao.oracle;

import java.sql.SQLException;
import java.util.List;
import model.Provincia;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test per a la classe DAOProvinciaOracle.
 */
public class DAOProvinciaOracleTest {

    @Test
    public void testLlistarTots() throws SQLException {
        System.out.println("Prova de llistarTots() de DAOProvinciaOracle");

        DAOProvinciaOracle dao = new DAOProvinciaOracle();
        List<Provincia> provincies = dao.llistarTots();

        assertNotNull(provincies, "La llista de províncies no hauria de ser nul·la");
        assertTrue(provincies.size() > 0, "No s'han trobat províncies a la base de dades");

        for (Provincia p : provincies) {
            System.out.println("→ Codi Provincia: " + p.getCodi() + " | Nom: " + p.getNom());
        }
    }
}