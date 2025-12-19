package model;

/**
 * Classe que representa una compra (Compres) associada a un component i un proveïdor.
 * Conté informació sobre el preu de la compra.
 * 
 * @author David Díaz Hernández
 * @version 1.0
 * @created 27-oct.-2025 16:01:16
 */
public class Compres {

    // -----------------
    // Atributs
    // -----------------
    public Component Component;
    public double preu;
    public Proveidor Proveidor;

    // -----------------
    // Constructors
    // -----------------
    public Compres() {
    }

    public void finalize() throws Throwable {
    }

    // -----------------
    // Getters
    // -----------------
    /**
     * Retorna el component associat a la compra.
     * @return Component
     */
    public Component getComponent() {
        return Component;
    }

    /**
     * Retorna el preu de la compra.
     * @return preu
     */
    public double getpreu() {
        return preu;
    }

    /**
     * Retorna el proveïdor associat a la compra.
     * @return Proveidor
     */
    public Proveidor getProveidor() {
        return Proveidor;
    }

    // -----------------
    // Setters
    // -----------------
    /**
     * Assigna el component de la compra.
     * @param newVal
     */
    public void setComponent(Component newVal) {
        Component = newVal;
    }

    /**
     * Assigna el preu de la compra.
     * @param newVal
     */
    public void setpreu(double newVal) {
        preu = newVal;
    }

    /**
     * Assigna el proveïdor de la compra.
     * @param newVal
     */
    public void setProveidor(Proveidor newVal) {
        Proveidor = newVal;
    }
}