package dao;

import java.util.List;
import model.Compres;

/**
 * Classe DAO per gestionar les operacions de persistència
 * dels objectes Compres a la base de dades.
 * Implementa la interfície IDAOCompres.
 */
public class DAOCompres implements IDAOCompres {

    /**
     * Constructor per defecte.
     */
    public DAOCompres() {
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
     * Insereix una compra a la base de dades.
     * @param compra Compra a inserir
     * @return true si s'ha pogut inserir, false en cas contrari
     */
    @Override
    public boolean inserir(Compres compra) {
        return false;
    }

    /**
     * Actualitza el preu d'una compra.
     * @param codiComponent Codi del component
     * @param codiProveidor Codi del proveïdor
     * @param nouPreu Nou preu a assignar
     * @return true si s'ha pogut actualitzar, false en cas contrari
     */
    @Override
    public boolean actualitzarPreu(String codiComponent, String codiProveidor, double nouPreu) {
        return false;
    }

    /**
     * Elimina una compra a partir del codi del component i proveïdor.
     * @param codiComponent Codi del component
     * @param codiProveidor Codi del proveïdor
     * @return true si s'ha pogut eliminar, false en cas contrari
     */
    @Override
    public boolean eliminar(String codiComponent, String codiProveidor) {
        return false;
    }

    // ============================================================
    // Llistats i filtres
    // ============================================================

    /**
     * Retorna totes les compres.
     * @return Llista amb totes les compres
     */
    @Override
    public List<Compres> llistarTots() {
        return null;
    }

    /**
     * Retorna totes les compres d'un component concret.
     * @param codiComponent Codi del component
     * @return Llista amb les compres del component
     */
    @Override
    public List<Compres> obtenirPerComponent(String codiComponent) {
        return null;
    }

    /**
     * Retorna totes les compres d'un proveïdor concret.
     * @param codiProveidor Codi del proveïdor
     * @return Llista amb les compres del proveïdor
     */
    @Override
    public List<Compres> obtenirPerProveidor(String codiProveidor) {
        return null;
    }
}
