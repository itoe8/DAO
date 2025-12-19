package dao;

import java.util.List;
import model.Producte;

/**
 * Classe DAO per gestionar les operacions de persistència
 * dels objectes Producte a la base de dades.
 * Implementa la interfície IDAOProducte.
 */
public class DAOProducte implements IDAOProducte {

    /**
     * Constructor per defecte.
     */
    public DAOProducte() {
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
     * Insereix un producte a la base de dades.
     * @param p Producte a inserir
     * @return true si s'ha pogut inserir, false en cas contrari
     */
    @Override
    public boolean inserir(Producte p) {
        return false;
    }

    /**
     * Actualitza un producte existent.
     * @param p Producte amb les noves dades
     * @return true si s'ha pogut actualitzar, false en cas contrari
     */
    @Override
    public boolean actualitzar(Producte p) {
        return false;
    }

    /**
     * Elimina un producte a partir del seu codi.
     * @param codi Codi del producte
     * @return true si s'ha pogut eliminar, false en cas contrari
     */
    @Override
    public boolean eliminar(String codi) {
        return false;
    }

    // ============================================================
    // Llistats i filtres
    // ============================================================

    /**
     * Retorna tots els productes de la base de dades.
     * @return Llista amb tots els productes
     */
    @Override
    public List<Producte> llistarTots() {
        return null;
    }

    /**
     * Retorna un producte concret a partir del seu codi.
     * @param codi Codi del producte
     * @return Producte amb el codi indicat o null si no existeix
     */
    @Override
    public Producte obtenirPerCodi(String codi) {
        return null;
    }


}
