package model;

/**
 * Classe que representa la formació d'un producte a partir d'un item.
 * Conté la relació entre un Item i un Producte amb la quantitat corresponent.
 * 
 * @author David Díaz Hernández
 * @version 1.0
 * @created 27-oct.-2025 16:07:21
 */
public class FormacioProducte {

    // -----------------
    // Atributs
    // -----------------
    public Item item;
    public Producte Producte;
    public double quantitat;

    // -----------------
    // Constructors
    // -----------------
    public FormacioProducte() {
    }

    public void finalize() throws Throwable {
    }

    // -----------------
    // Getters
    // -----------------
    /**
     * Retorna l'item associat.
     * @return item
     */
    public Item getitem() {
        return item;
    }

    /**
     * Retorna el producte associat.
     * @return Producte
     */
    public Producte getProducte() {
        return Producte;
    }

    /**
     * Retorna la quantitat del producte.
     * @return quantitat
     */
    public double getquantitat() {
        return quantitat;
    }

    // -----------------
    // Setters
    // -----------------
    /**
     * Assigna l'item associat.
     * @param newVal
     */
    public void setitem(Item newVal) {
        item = newVal;
    }

    /**
     * Assigna el producte associat.
     * @param newVal
     */
    public void setProducte(Producte newVal) {
        Producte = newVal;
    }

    /**
     * Assigna la quantitat del producte.
     * @param newVal
     */
    public void setquantitat(double newVal) {
        quantitat = newVal;
    }
}