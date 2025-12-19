package dao;

import java.util.List;
import model.UnitatMesura;

/**
 * Interfície DAO per gestionar la persistència dels objectes UnitatMesura
 * a la base de dades. Defineix els mètodes que ha d'implementar
 * qualsevol classe DAO concreta.
 */
public interface IDAOUnitatMesura {

    // ============================================================
    // Inserció, actualització i eliminació
    // ============================================================

    /**
     * Insereix una nova unitat de mesura a la base de dades.
     * @param u Objecte UnitatMesura a inserir
     * @return true si s'ha pogut inserir, false en cas contrari
     */
    public boolean inserir(UnitatMesura u);

    /**
     * Actualitza les dades d'una unitat de mesura existent.
     * @param u Objecte UnitatMesura amb les noves dades
     * @return true si s'ha pogut actualitzar, false en cas contrari
     */
    public boolean actualitzar(UnitatMesura u);

    /**
     * Elimina una unitat de mesura segons el seu codi.
     * @param codi Codi de la unitat de mesura a eliminar
     * @return true si s'ha pogut eliminar, false en cas contrari
     */
    public boolean eliminar(String codi);

    // ============================================================
    // Consultes
    // ============================================================

    /**
     * Obté una unitat de mesura segons el seu codi.
     * @param codi Codi de la unitat de mesura
     * @return Objecte UnitatMesura corresponent, o null si no existeix
     */
    public UnitatMesura obtenirPerCodi(String codi);

    /**
     * Llista totes les unitats de mesura existents a la base de dades.
     * @return Llista de unitats de mesura
     */
    public List<UnitatMesura> llistarTots();
}