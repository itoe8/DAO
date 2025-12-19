package dao.oracle;

import model.Producte;
import org.junit.jupiter.api.*;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests per a la classe DAOProducteOracle.
 */
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class DAOProducteOracleTest {

    private static DAOProducteOracle dao;

    @BeforeAll
    static void setUpClass() {
        dao = new DAOProducteOracle();
        System.out.println("Iniciant tests de DAOProducteOracle...");
    }

    @Test
    @Order(1)
    void testLlistarTots() {
        System.out.println("=== TEST LLISTAR TOTS ELS PRODUCTES ===");

        List<Producte> productes = dao.llistarTots();

        // Comprovem que no és nul
        assertNotNull(productes, "La llista de productes no hauria de ser nul·la.");

        // Comprovem que hi ha productes (segons el script n’hi ha 3)
        assertTrue(productes.size() > 0, "No s'han trobat productes a la base de dades.");

        System.out.println("Nombre de productes trobats: " + productes.size());
        for (Producte p : productes) {
            System.out.println(
                "Codi: " + p.getCodiProducte() +
                " | Intern: " + p.getcodiIntern() +
                " | Nom: " + p.getNom() +
                " | Desc: " + p.getDescripcio() +
                " | Stock: " + p.getStock() +
                " | Tipus: " + p.getTipus()
            );
        }
        System.out.println("=========================================");
    }

    @AfterAll
    static void tearDownClass() {
        System.out.println("Tests de DAOProducteOracle finalitzats.");
    }
}