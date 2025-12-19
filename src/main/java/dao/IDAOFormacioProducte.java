package dao;

import java.util.List;
import model.FormacioProducte;

/**
 * Interfície DAO per gestionar la persistència dels objectes
 * FormacioProducte a la base de dades.
 * Defineix els mètodes que ha d'implementar qualsevol classe DAO concreta.
 */
public interface IDAOFormacioProducte {

    // ============================================================
    // Inserció, actualització i eliminació
    // ============================================================

    /**
     * Insereix una nova relació FormacioProducte a la base de dades.
     * @param f Objecte FormacioProducte a inserir
     * @return true si s'ha pogut inserir, false en cas contrari
     */
    public boolean inserir(FormacioProducte f);

    /**
     * Actualitza la quantitat d'un item dins d'un producte existent.
     * @param codiItem Codi de l'item
     * @param codiProducte Codi del producte
     * @param novaQuantitat Nova quantitat a establir
     * @return true si s'ha pogut actualitzar, false en cas contrari
     */
    public boolean actualitzarQuantitat(String codiItem, String codiProducte, double novaQuantitat);

    /**
     * Elimina una relació FormacioProducte segons codi de l'item i del producte.
     * @param codiItem Codi de l'item
     * @param codiProducte Codi del producte
     * @return true si s'ha pogut eliminar, false en cas contrari
     */
    public boolean eliminar(String codiItem, String codiProducte);

    // ============================================================
    // Consultes
    // ============================================================

    /**
     * Obté totes les relacions FormacioProducte associades a un item concret.
     * @param codiItem Codi de l'item
     * @return Llista de FormacioProducte relacionats amb aquest item
     */
    public List<FormacioProducte> obtenirTots(String codiItem);
}
