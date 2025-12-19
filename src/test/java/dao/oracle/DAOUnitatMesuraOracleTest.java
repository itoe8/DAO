package dao.oracle;

import java.sql.SQLException;
import model.UnitatMesura;
import org.junit.jupiter.api.Test;
import java.util.List;

/**
 * Test per comprovar el mètode llistarTots() del DAOUnitatMesuraOracle.
 * Es connecta a la base de dades Oracle i mostra per consola
 * totes les unitats de mesura existents.
 */
public class DAOUnitatMesuraOracleTest {

    @Test
    public void testLlistarTots() throws SQLException {
        System.out.println("== Test llistarTots() de DAOUnitatMesuraOracle ==");

        DAOUnitatMesuraOracle dao = new DAOUnitatMesuraOracle();

        try {
            // Obrim connexió (el fa AbstractDAOOracle)
            dao.obrirConnexio();

            // Cridem el mètode
            List<UnitatMesura> llista = dao.llistarTots();

            // Mostrem els resultats
            for (UnitatMesura u : llista) {
                System.out.println(u.getCodi() + " - " + u.getNom());
            }

            // Si tot va bé, el test passa
            assert (llista != null && !llista.isEmpty()) 
                : "La llista no hauria d'estar buida";

        } catch (Exception e) {
            e.printStackTrace();
            assert false : "Error durant el test: " + e.getMessage();
        } finally {
            dao.tancarConnexio();
        }
    }
}