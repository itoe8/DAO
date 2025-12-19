package dao.oracle;

import model.Proveidor;
import org.junit.jupiter.api.Test;

import java.sql.SQLException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test de DAOProveidorOracle.
 * Comprova que es poden obtenir tots els proveïdors de la base de dades.
 */
public class DAOProveidorOracleTest {

    @Test
    public void testLlistarTots() throws SQLException {
        System.out.println("== Test: DAOProveidorOracle.llistarTots ==");

        // Crear instància del DAO
        DAOProveidorOracle dao = new DAOProveidorOracle();

        // Obrir connexió
        dao.obrirConnexio();

        // Obtenir tots els proveïdors
        List<Proveidor> proveidors = dao.llistarTots();

        // Comprovacions bàsiques
        assertNotNull(proveidors, "La llista no hauria de ser null");
        assertTrue(proveidors.size() > 0, "Ha d'haver almenys un proveïdor a la BD");

        // Mostrar resultats per consola
        for (Proveidor p : proveidors) {
            System.out.println("Codi: " + p.getcodiProveidor()
                    + ", Nom: " + p.getraoSocial()
                    + ", Municipi: " + (p.getmunicipi() != null ? p.getmunicipi().getNom() : "null"));
        }

        // Tancar connexió
        dao.tancarConnexio();

        System.out.println("== Fi del test ==");
    }
}