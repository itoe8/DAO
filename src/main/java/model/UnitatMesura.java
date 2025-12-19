package model;

/**
 * Classe que representa una unitat de mesura.
 * Conté informació del codi i del nom de la unitat, i pot tenir referència a components associats.
 * Inclou getters i setters per a tots els atributs.
 * 
 * @author David Díaz Hernández
 * @version 1.0
 * @created 27-oct.-2025 16:07:24
 */
public class UnitatMesura {

    // -----------------
    // Atributs
    // -----------------
    public String Codi;
    public String Nom;

    // -----------------
    // Constructors
    // -----------------
    public UnitatMesura() {
    }

    public UnitatMesura(String Codi, String Nom) {
        this.Codi = Codi;
        this.Nom = Nom;
    }
    
    

    public void finalize() throws Throwable {
    }

    // -----------------
    // Getters
    // -----------------
    /**
     * Retorna el codi de la unitat de mesura.
     * @return Codi
     */
    public String getCodi() {
        return Codi;
    }

    /**
     * Retorna el nom de la unitat de mesura.
     * @return Nom
     */
    public String getNom() {
        return Nom;
    }

    // -----------------
    // Setters
    // -----------------
    /**
     * Assigna el codi de la unitat de mesura.
     * @param newVal
     */
    public void setCodi(String newVal) {
        Codi = newVal;
    }

    /**
     * Assigna el nom de la unitat de mesura.
     * @param newVal
     */
    public void setNom(String newVal) {
        Nom = newVal;
    }
}