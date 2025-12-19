package model;

/**
 * Classe que representa una província.
 * Conté informació del codi i del nom de la província.
 * Inclou getters i setters per a tots els atributs.
 * 
 * @author David Díaz Hernández
 * @version 1.0
 * @created 27-oct.-2025 16:01:16
 */
public class Provincia {

    // -----------------
    // Atributs
    // -----------------
    public String Codi;
    public String Nom;

    // -----------------
    // Constructors
    // -----------------
    public Provincia() {
    }

    public Provincia(String Codi, String Nom) {
        this.Codi = Codi;
        this.Nom = Nom;
    }
    
    

    public void finalize() throws Throwable {
    }

    // -----------------
    // Getters
    // -----------------
    /**
     * Retorna el codi de la província.
     * @return Codi
     */
    public String getCodi() {
        return Codi;
    }

    /**
     * Retorna el nom de la província.
     * @return Nom
     */
    public String getNom() {
        return Nom;
    }

    // -----------------
    // Setters
    // -----------------
    /**
     * Assigna el codi de la província.
     * @param newVal
     */
    public void setCodi(String newVal) {
        Codi = newVal;
    }

    /**
     * Assigna el nom de la província.
     * @param newVal
     */
    public void setNom(String newVal) {
        Nom = newVal;
    }
}