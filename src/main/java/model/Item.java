package model;

/**
 * Classe base que representa un item genèric.
 * Conté informació com codi intern, nom, descripció, stock i tipus.
 * Altres classes com Component o Producte heretaran d'aquesta classe.
 * 
 * @author David Díaz Hernández
 * @version 1.0
 * @created 27-oct.-2025 16:07:22
 */
public class Item {

    // -----------------
    // Atributs
    // -----------------
    public String codiIntern;
    public String Descripcio;
    // private String Foto; 
    public String Nom;
    public int Stock;
    public char Tipus;

    // -----------------
    // Constructors
    // -----------------
    public Item() {
    }
    
    /**
 * Constructor amb tots els paràmetres.
 * @param codiIntern Codi intern de l'ítem
 * @param nom Nom de l'ítem
 * @param descripcio Descripció de l'ítem
 * @param stock Quantitat en stock
 * @param tipus Tipus d'ítem ('C' o 'P')
 */
public Item(String codiIntern, String nom, String descripcio, int stock, char tipus) {
    this.codiIntern = codiIntern;
    this.Nom = nom;
    this.Descripcio = descripcio;
    this.Stock = stock;
    this.Tipus = tipus;
}

    @Override
    public void finalize() throws Throwable {
    }

    // -----------------
    // Getters
    // -----------------
    /**
     * Retorna el codi intern de l'item.
     * @return codiIntern
     */
    public String getcodiIntern() {
        return codiIntern;
    }

    /**
     * Retorna la descripció de l'item.
     * @return Descripcio
     */
    public String getDescripcio() {
        return Descripcio;
    }

    /**
     * Retorna el nom de l'item.
     * @return Nom
     */
    public String getNom() {
        return Nom;
    }

    /**
     * Retorna l'stock disponible.
     * @return Stock
     */
    public int getStock() {
        return Stock;
    }

    /**
     * Retorna el tipus de l'item.
     * @return Tipus
     */
    public char getTipus() {
        return Tipus;
    }

    // -----------------
    // Setters
    // -----------------
    /**
     * Assigna el codi intern de l'item.
     * @param newVal
     */
    public void setcodiIntern(String newVal) {
        codiIntern = newVal;
    }

    /**
     * Assigna la descripció de l'item.
     * @param newVal
     */
    public void setDescripcio(String newVal) {
        Descripcio = newVal;
    }

    /**
     * Assigna el nom de l'item.
     * @param newVal
     */
    public void setNom(String newVal) {
        Nom = newVal;
    }

    /**
     * Assigna l'stock de l'item.
     * @param newVal
     */
    public void setStock(int newVal) {
        Stock = newVal;
    }

    /**
     * Assigna el tipus de l'item.
     * @param newVal
     */
    public void setTipus(char newVal) {
        Tipus = newVal;
    }


    // -----------------
    // toString()
    // -----------------
    @Override
    public String toString() {
        return "Item{" +
                "codiIntern='" + codiIntern + '\'' +
                ", Nom='" + Nom + '\'' +
                ", Descripcio='" + Descripcio + '\'' +
                ", Stock=" + Stock +
                ", Tipus=" + Tipus +
                '}';
    }
    
}