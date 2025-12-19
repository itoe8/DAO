package model;

/**
 * Classe que representa un Producte.
 * Hereta d'Item i afegeix el camp codiProducte.
 * A la base de dades, un Producte és també un Item amb TIPUS = 'P'.
 *
 * @author David Díaz
 * @version 1.1
 * @since 2025-11-03
 */
public class Producte extends Item {

    // -----------------
    // Atributs
    // -----------------
    private String codiProducte;

    // -----------------
    // Constructors
    // -----------------

    /** Constructor buit. */
    public Producte() {
        super();
    }

    /**
     * Constructor complet per crear un producte amb totes les dades.
     *
     * @param codiProducte Codi del producte (clau de PRODUCTE)
     * @param codiIntern   Codi intern (coincideix amb CODI_ITEM a ITEM)
     * @param nom          Nom del producte
     * @param descripcio   Descripció del producte
     * @param stock        Quantitat en estoc
     * @param tipus        Tipus de l'ítem ('P' per producte)
     */
    public Producte(String codiProducte, String codiIntern, String nom, String descripcio, int stock, char tipus) {
        super(codiIntern, nom, descripcio, stock, tipus);
        this.codiProducte = codiProducte;
    }

    // -----------------
    // Getters i setters
    // -----------------

    public String getCodiProducte() {
        return codiProducte;
    }

    public void setCodiProducte(String codiProducte) {
        this.codiProducte = codiProducte;
    }

    @Override
    public String toString() {
        return "Producte{" +
                "codiProducte='" + codiProducte + '\'' +
                ", codiIntern='" + codiIntern + '\'' +
                ", Nom='" + Nom + '\'' +
                ", Descripcio='" + Descripcio + '\'' +
                ", Stock=" + Stock +
                ", Tipus=" + Tipus +
                '}';
    }
}