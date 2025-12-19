package dao;

import java.util.List;
import model.Compres;

/**
 * Interfície DAO per gestionar les operacions de persistència
 * dels objectes Compres a la base de dades.
 * Defineix els mètodes que ha d'implementar qualsevol classe DAO concreta.
 */
public interface IDAOCompres {

    // ============================================================
    // Inserció, actualització i eliminació
    // ============================================================

    /**
     * Insereix una compra a la base de dades.
     * @param compra Compra a inserir
     * @return true si s'ha pogut inserir, false en cas contrari
     */
    public boolean inserir(Compres compra);

    /**
     * Actualitza el preu d'una compra existent.
     * @param codiComponent Codi del component
     * @param codiProveidor Codi del proveïdor
     * @param nouPreu Nou preu de la compra
     * @return true si s'ha pogut actualitzar, false en cas contrari
     */
    public boolean actualitzarPreu(String codiComponent, String codiProveidor, double nouPreu);

    /**
     * Elimina una compra segons el codi del component i del proveïdor.
     * @param codiComponent Codi del component
     * @param codiProveidor Codi del proveïdor
     * @return true si s'ha pogut eliminar, false en cas contrari
     */
    public boolean eliminar(String codiComponent, String codiProveidor);

    // ============================================================
    // Consultes
    // ============================================================

    /**
     * Retorna totes les compres registrades.
     * @return Llista amb totes les compres
     */
    public List<Compres> llistarTots();

    /**
     * Obté totes les compres d'un component concret.
     * @param codiComponent Codi del component
     * @return Llista de compres d'aquest component
     */
    public List<Compres> obtenirPerComponent(String codiComponent);

    /**
     * Obté totes les compres d'un proveïdor concret.
     * @param codiProveidor Codi del proveïdor
     * @return Llista de compres d'aquest proveïdor
     */
    public List<Compres> obtenirPerProveidor(String codiProveidor);
}
