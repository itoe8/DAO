package dao;

import java.util.List;
import model.Producte;

/**
 * Interfície DAO per gestionar la persistència dels objectes Producte
 * a la base de dades. Defineix els mètodes que ha d'implementar
 * qualsevol classe DAO concreta.
 */
public interface IDAOProducte {

    // ============================================================
    // Inserció, actualització i eliminació
    // ============================================================

    /**
     * Insereix un nou producte a la base de dades.
     * @param p Objecte Producte a inserir
     * @return true si s'ha pogut inserir, false en cas contrari
     */
    public boolean inserir(Producte p);

    /**
     * Actualitza les dades d'un producte existent.
     * @param p Objecte Producte amb les noves dades
     * @return true si s'ha pogut actualitzar, false en cas contrari
     */
    public boolean actualitzar(Producte p);

    /**
     * Elimina un producte de la base de dades segons el seu codi.
     * @param codi Codi del producte a eliminar
     * @return true si s'ha pogut eliminar, false en cas contrari
     */
    public boolean eliminar(String codi);

    // ============================================================
    // Consultes
    // ============================================================

    /**
     * Obté un producte segons el seu codi.
     * @param codi Codi del producte
     * @return Objecte Producte corresponent, o null si no existeix
     */
    public Producte obtenirPerCodi(String codi);

    /**
     * Llista tots els productes existents a la base de dades.
     * @return Llista de productes
     */
    public List<Producte> llistarTots();


}