package dao;

import java.util.List;
import model.Item;

/**
 * Classe DAO per gestionar les operacions de persistència
 * dels objectes Item a la base de dades.
 * Implementa la interfície IDAOItem.
 */
public class DAOItem implements IDAOItem {

    /**
     * Constructor per defecte.
     */
    public DAOItem() {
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
     * Insereix un item a la base de dades.
     * @param i Item a inserir
     * @return true si s'ha pogut inserir, false en cas contrari
     */
    @Override
    public boolean inserir(Item i) {
        return false;
    }

    /**
     * Actualitza un item existent.
     * @param i Item amb les noves dades
     * @return true si s'ha pogut actualitzar, false en cas contrari
     */
    @Override
    public boolean actualitzar(Item i) {
        return false;
    }

    /**
     * Elimina un item a partir del seu codi.
     * @param codiItem Codi de l'item
     * @return true si s'ha pogut eliminar, false en cas contrari
     */
    @Override
    public boolean eliminar(String codiItem) {
        return false;
    }

    // ============================================================
    // Llistats i filtres
    // ============================================================

    /**
     * Retorna tots els items de la base de dades.
     * @return Llista amb tots els items
     */
    @Override
    public List<Item> llistarTots() {
        return null;
    }

    /**
     * Retorna un item concret a partir del seu codi.
     * @param codiItem Codi de l'item
     * @return Item amb el codi indicat o null si no existeix
     */
    @Override
    public Item obtenirPerCodi(String codiItem) {
        return null;
    }

    /**
     * Retorna tots els items filtrats per tipus.
     * @param tipus Tipus a filtrar ('C' o 'P')
     * @return Llista amb els items del tipus indicat
     */
    @Override
    public List<Item> filtrarPerTipus(char tipus) {
        return null;
    }
}
