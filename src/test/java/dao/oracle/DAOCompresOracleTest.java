package dao.oracle;

import model.Compres;
import org.junit.jupiter.api.Test;

import java.sql.SQLException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test de DAOCompresOracle.
 * Comprova que es poden obtenir totes les compres de la base de dades.
 */
public class DAOCompresOracleTest {

    @Test
    public void testLlistarTots() throws SQLException {
        System.out.println("== Test: DAOCompresOracle.llistarTots ==");

        // Crear instància del DAO
        DAOCompresOracle dao = new DAOCompresOracle();

        // Obre connexió implícitament dins del mètode
        List<Compres> compres = dao.llistarTots();

        // Comprovacions bàsiques
        assertNotNull(compres, "La llista no hauria de ser null");
        assertTrue(compres.size() > 0, "Ha d'haver almenys una compra a la BD");

        // Mostrar resultats per consola
        for (Compres c : compres) {
            System.out.println("Component: " + (c.getComponent() != null ? c.getComponent().getNom() : "null")
                    + ", Codi Component: " + (c.getComponent() != null ? c.getComponent().getcodiComponent() : "null")
                    + ", Codi Fabricant: " + (c.getComponent() != null ? c.getComponent().getcodiFabricant() : "null")
                    + ", Unitat Mesura: " + (c.getComponent() != null ? c.getComponent().getunitatMesura().getCodi() : "null")
                    + ", Proveidor: " + (c.getProveidor() != null ? c.getProveidor().getraoSocial() : "null")
                    + ", Preu: " + c.getpreu());
        }

        System.out.println("== Fi del test ==");
    }
}