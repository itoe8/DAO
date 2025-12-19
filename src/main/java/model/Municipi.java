package model;

/**
 * Classe que representa un municipi.
 * Conté informació del codi, nom i la província associada.
 * També pot tenir referències a proveïdors associats.
 * 
 * @author David Díaz Hernández
 * @version 1.0
 * @created 27-oct.-2025 16:01:16
 */
public class Municipi {

    // -----------------
    // Atributs
    // -----------------
    public String codiMunicipi;
    public String Provincia;
    public String Nom;

    // -----------------
    // Constructors
    // -----------------
    public Municipi() {
    }

    public Municipi(String codiMunicipi, String Provincia, String Nom) {
        this.codiMunicipi = codiMunicipi;
        this.Provincia = Provincia;
        this.Nom = Nom;
    }
    
    

    public void finalize() throws Throwable {
    }

    // -----------------
    // Getters
    // -----------------
    /**
     * Retorna el codi del municipi.
     * @return codiMunicipi
     */
    public String getcodiMunicipi() {
        return codiMunicipi;
    }

    /**
     * Retorna el nom del municipi.
     * @return Nom
     */
    public String getNom() {
        return Nom;
    }

    /**
     * Retorna la província associada al municipi.
     * @return Provincia
     */
    public String getProvincia() {
        return Provincia;
    }

    // -----------------
    // Setters
    // -----------------
    /**
     * Assigna el codi del municipi.
     * @param newVal
     */
    public void setcodiMunicipi(String newVal) {
        codiMunicipi = newVal;
    }

    /**
     * Assigna el nom del municipi.
     * @param newVal
     */
    public void setNom(String newVal) {
        Nom = newVal;
    }

    /**
     * Assigna la província del municipi.
     * @param newVal
     */
    public void setProvincia(String newVal) {
        Provincia = newVal;
    }
}