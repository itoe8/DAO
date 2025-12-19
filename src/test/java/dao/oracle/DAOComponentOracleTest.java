package dao.oracle;

import model.Component;
import org.junit.jupiter.api.Test;

import java.sql.SQLException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test del DAOComponentOracle.
 * Comprova que es poden obtenir tots els components de la base de dades.
 */
public class DAOComponentOracleTest {

    @Test
    public void testLlistarTots() throws SQLException {
        System.out.println("== Test: DAOComponentOracle.llistarTots ==");

        // Crear instància del DAO
        DAOComponentOracle dao = new DAOComponentOracle();

        // Obrir connexió
        dao.obrirConnexio();

        // Obtenir tots els components
        List<Component> components = dao.llistarTots();

        // Comprovacions bàsiques
        assertNotNull(components, "La llista no hauria de ser null");
        assertTrue(components.size() >= 0, "La llista pot estar buida però no hauria de donar error");

        // Mostrar resultats per consola
        System.out.printf("%-15s %-10s %-15s %-10s %-10s%n",
                "Nom", "CodiComp", "CodiFabricant", "PreuMig", "Unitat");
        System.out.println("-------------------------------------------------------------");
        for (Component c : components) {
            System.out.printf("%-15s %-10s %-15s %-10.2f %-10s%n",
                    c.getNom(),
                    c.getcodiComponent(),
                    c.getcodiFabricant(),
                    c.getpreuMig(),
                    c.getunitatMesura().getCodi()
            );
        }

        // Tancar connexió
        dao.tancarConnexio();
        System.out.println("== Fi del test ==");
    }
}