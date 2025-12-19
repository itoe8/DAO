package dao.oracle;

import model.Item;
import org.junit.jupiter.api.Test;

import java.sql.SQLException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test del DAOItemOracle.
 * Comprova que es poden obtenir tots els items de la base de dades.
 */
public class DAOItemOracleTest {

    @Test
    public void testLlistarTots() throws SQLException {
        System.out.println("== Test: DAOItemOracle.llistarTots ==");

        // Crear instància del DAO
        DAOItemOracle dao = new DAOItemOracle();

        // Obrir connexió
        dao.obrirConnexio();

        // Obtenir tots els items
        List<Item> items = dao.llistarTots();

        // Comprovacions bàsiques
        assertNotNull(items, "La llista no hauria de ser null");
        assertTrue(items.size() >= 0, "La llista pot estar buida però no hauria de donar error");

        // Mostrar resultats per consola
        for (Item i : items) {
            System.out.println(i);
        }

        // Tancar connexió
        dao.tancarConnexio();

        System.out.println("== Fi del test ==");
    }
}