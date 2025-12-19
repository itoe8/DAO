package dao;

import java.util.List;
import model.Item;

/**
 * Interfície DAO per gestionar la persistència dels objectes Item
 * a la base de dades. Defineix els mètodes que ha d'implementar
 * qualsevol classe DAO concreta.
 */
public interface IDAOItem {

    // ============================================================
    // Inserció, actualització i eliminació
    // ============================================================

    /**
     * Insereix un nou item a la base de dades.
     * @param i Objecte Item a inserir
     * @return true si s'ha pogut inserir, false en cas contrari
     */
    public boolean inserir(Item i);

    /**
     * Actualitza les dades d'un item existent.
     * @param i Objecte Item amb les noves dades
     * @return true si s'ha pogut actualitzar, false en cas contrari
     */
    public boolean actualitzar(Item i);

    /**
     * Elimina un item de la base de dades segons el seu codi.
     * @param codiItem Codi de l'item a eliminar
     * @return true si s'ha pogut eliminar, false en cas contrari
     */
    public boolean eliminar(String codiItem);

    // ============================================================
    // Consultes
    // ============================================================

    /**
     * Obté un item segons el seu codi.
     * @param codiItem Codi de l'item
     * @return Objecte Item corresponent, o null si no existeix
     */
    public Item obtenirPerCodi(String codiItem);

    /**
     * Llista tots els items existents a la base de dades.
     * @return Llista d'items
     */
    public List<Item> llistarTots();

    /**
     * Filtra els items segons el tipus indicat.
     * @param tipus Tipus d'item ('C' per Component, 'P' per Producte, etc.)
     * @return Llista d'items que compleixen el filtre
     */
    public List<Item> filtrarPerTipus(char tipus);
}
