package dao;

import java.util.List;
import model.FormacioProducte;

/**
 * Classe DAO per gestionar les operacions de persistència
 * dels objectes FormacioProducte a la base de dades.
 * Implementa la interfície IDAOFormacioProducte.
 */
public class DAOFormacioProducte implements IDAOFormacioProducte {

    /**
     * Constructor per defecte.
     */
    public DAOFormacioProducte() {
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
     * Insereix un registre de formació de producte a la base de dades.
     * @param f Objecte FormacioProducte a inserir
     * @return true si s'ha pogut inserir, false en cas contrari
     */
    @Override
    public boolean inserir(FormacioProducte f) {
        return false;
    }

    /**
     * Actualitza la quantitat d'un ítem dins un producte.
     * @param codiItem Codi de l'ítem
     * @param codiProducte Codi del producte
     * @param novaQuantitat Nova quantitat a assignar
     * @return true si s'ha pogut actualitzar, false en cas contrari
     */
    @Override
    public boolean actualitzarQuantitat(String codiItem, String codiProducte, double novaQuantitat) {
        return false;
    }

    /**
     * Elimina un registre de formació de producte a partir dels codis.
     * @param codiItem Codi de l'ítem
     * @param codiProducte Codi del producte
     * @return true si s'ha pogut eliminar, false en cas contrari
     */
    @Override
    public boolean eliminar(String codiItem, String codiProducte) {
        return false;
    }

    // ============================================================
    // Llistats i filtres
    // ============================================================

    /**
     * Retorna tots els registres de formació d'un ítem concret.
     * @param codiItem Codi de l'ítem
     * @return Llista amb tots els registres de formació del ítem
     */
    @Override
    public List<FormacioProducte> obtenirTots(String codiItem) {
        return null;
    }
}
