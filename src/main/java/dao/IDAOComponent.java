package dao;

import java.util.List;
import model.Component;

/**
 * Interfície DAO per gestionar les operacions de persistència
 * dels objectes Component a la base de dades.
 */
public interface IDAOComponent {
    // ============================================================
    // Inserció, actualització i eliminació
    // ============================================================
    boolean inserir(Component c);
    boolean actualitzar(Component c);
    boolean eliminar(String codiComponent);

    // ============================================================
    // Consultes i filtrats
    // ============================================================
    List<Component> llistarTots();
    Component obtenirPerCodi(String codiComponent);
    List<Component> filtrarPerPreu(double preuMin, double preuMax);
    List<Component> filtrarPerUnitat(String codiUnitat);

    // ============================================================
    // Nous mètodes per suportar múltiples proveïdors
    // ============================================================

    boolean inserirItem(Component c);
    boolean inserirComponent(Component c);
}