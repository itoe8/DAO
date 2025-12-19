package model;

/**
 * Classe que representa un component.
 * Hereta de Item i conté informació com codiComponent, fabricant, unitat de mesura i compres.
 * Inclou getters i setters per a tots els atributs.
 * 
 * @author David Díaz Hernández
 * @version 1.0
 * @created 27-oct.-2025 16:07:17
 */
public class Component extends Item {

    // -----------------
    // Atributs
    // -----------------
    public String codiComponent;
    public String codiFabricant;
    public Item item;
    public double preuMig;
    public UnitatMesura unitatMesura;

    // -----------------
    // Constructors
    // -----------------
    public Component() {
    }

    public Component(String codiComponent) {
        this.codiComponent = codiComponent;
    }
    
    

/**
 * Constructor completo de la clase Component.
 * Se utiliza para crear un objeto Component con todos sus atributos.
 *
 * @param codiComponent  Código del componente (clave primaria en COMPONENT)
 * @param codiIntern     Código interno del ítem (coincide con CODI_ITEM en ITEM)
 * @param nom            Nombre del componente
 * @param descripcio     Descripción del componente
 * @param stock          Cantidad en stock
 * @param preuMig        Precio medio del componente
 * @param unitatMesura   Código de la unidad de medida (p. ej. 'u', 'kg', 'l')
 * @param codiFabricant  Código del fabricante
 * @param tipus          Tipo de ítem ('C' para componente)
 */
public Component(String codiComponent, String codiIntern, String nom, String descripcio, 
                 int stock, double preuMig, UnitatMesura unitatMesura, String codiFabricant, char tipus) {
    super(codiIntern, nom, descripcio, stock, tipus); // inicializa los campos heredados de Item
    this.codiComponent = codiComponent;
    this.preuMig = preuMig;
    this.unitatMesura = unitatMesura;
    this.codiFabricant = codiFabricant;
}

    public void finalize() throws Throwable {
        super.finalize();
    }

    // -----------------
    // Getters
    // -----------------
    /**
     * Retorna el codi del component.
     * @return codiComponent
     */
    public String getcodiComponent() {
        return codiComponent;
    }

    /**
     * Retorna el codi del fabricant.
     * @return codiFabricant
     */
    public String getcodiFabricant() {
        return codiFabricant;
    }

    /**
     * Retorna el codi intern de l'item.
     * @return codiIntern
     */
    public String getcodiIntern() {
        return codiIntern;
    }

    /**
     * Retorna la descripció del component.
     * @return Descripcio
     */
    public String getDescripcio() {
        return Descripcio;
    }

    /**
     * Retorna l'item associat.
     * @return item
     */
    public Item getitem() {
        return item;
    }

    /**
     * Retorna el nom del component.
     * @return Nom
     */
    public String getNom() {
        return Nom;
    }

    /**
     * Retorna el preu mig.
     * @return preuMig
     */
    public double getpreuMig() {
        return preuMig;
    }

    /**
     * Retorna l'stock disponible.
     * @return Stock
     */
    public int getStock() {
        return Stock;
    }

    /**
     * Retorna el tipus del component.
     * @return Tipus
     */
    public char getTipus() {
        return Tipus;
    }

    /**
     * Retorna la unitat de mesura.
     * @return unitatMesura
     */
    public UnitatMesura getunitatMesura() {
        return unitatMesura;
    }

    // -----------------
    // Setters
    // -----------------
    /**
     * Assigna el codi del component.
     * @param newVal
     */
    public void setcodiComponent(String newVal) {
        codiComponent = newVal;
    }

    /**
     * Assigna el codi del fabricant.
     * @param newVal
     */
    public void setcodiFabricant(String newVal) {
        codiFabricant = newVal;
    }

    /**
     * Assigna el codi intern.
     * @param newVal
     */
    public void setcodiIntern(String newVal) {
        codiIntern = newVal;
    }

    /**
     * Assigna la descripció.
     * @param newVal
     */
    public void setDescripcio(String newVal) {
        Descripcio = newVal;
    }

    /**
     * Assigna l'item associat.
     * @param newVal
     */
    public void setitem(Item newVal) {
        item = newVal;
    }

    /**
     * Assigna el nom del component.
     * @param newVal
     */
    public void setNom(String newVal) {
        Nom = newVal;
    }

    /**
     * Assigna el preu mig.
     * @param newVal
     */
    public void setpreuMig(double newVal) {
        preuMig = newVal;
    }

    /**
     * Assigna l'stock.
     * @param newVal
     */
    public void setStock(int newVal) {
        Stock = newVal;
    }

    /**
     * Assigna el tipus del component.
     * @param newVal
     */
    public void setTipus(char newVal) {
        Tipus = newVal;
    }

    /**
     * Assigna la unitat de mesura.
     * @param newVal
     */
    public void setunitatMesura(UnitatMesura newVal) {
        unitatMesura = newVal;
    }
}