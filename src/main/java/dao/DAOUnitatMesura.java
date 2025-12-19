package dao;

import java.util.List;
import model.UnitatMesura;

/**
 * Classe DAO per gestionar les operacions de persistència
 * dels objectes UnitatMesura a la base de dades.
 * Implementa la interfície IDAOUnitatMesura.
 */
public class DAOUnitatMesura implements IDAOUnitatMesura {

    /**
     * Constructor per defecte.
     */
    public DAOUnitatMesura() {
    }

    /**
     * Mètode finalize cridat pel garbage collector.
     * @throws Throwable
     */
    @Override
    public void finalize() throws Throwable {
    }

    // ============================================================
    // CRUD i actualitzacions
    // ============================================================

    /**
     * Insereix una unitat de mesura a la base de dades.
     * @param u UnitatMesura a inserir
     * @return true si s'ha pogut inserir, false en cas contrari
     */
    @Override
    public boolean inserir(UnitatMesura u) {
        return false;
    }

    /**
     * Actualitza una unitat de mesura existent.
     * @param u UnitatMesura amb les noves dades
     * @return true si s'ha pogut actualitzar, false en cas contrari
     */
    @Override
    public boolean actualitzar(UnitatMesura u) {
        return false;
    }

    /**
     * Elimina una unitat de mesura a partir del seu codi.
     * @param codi Codi de la unitat de mesura
     * @return true si s'ha pogut eliminar, false en cas contrari
     */
    @Override
    public boolean eliminar(String codi) {
        return false;
    }

    // ============================================================
    // Llistats i obtenció per codi
    // ============================================================

    /**
     * Retorna totes les unitats de mesura de la base de dades.
     * @return Llista amb totes les unitats de mesura
     */
    @Override
    public List<UnitatMesura> llistarTots() {
        return null;
    }

    /**
     * Retorna una unitat de mesura concreta a partir del seu codi.
     * @param codi Codi de la unitat de mesura
     * @return UnitatMesura amb el codi indicat o null si no existeix
     */
    @Override
    public UnitatMesura obtenirPerCodi(String codi) {
        return null;
    }
}
