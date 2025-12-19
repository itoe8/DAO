package dao;

import java.util.List;
import model.Component;

/**
 * Classe DAO buida per Component.
 * Només implementa la interfície sense programar cap mètode.
 */
public class DAOComponent implements IDAOComponent {

    public DAOComponent() {}

    @Override
    public boolean inserir(Component c) { return false; }

    @Override
    public boolean actualitzar(Component c) { return false; }

    @Override
    public boolean eliminar(String codiComponent) { return false; }

    @Override
    public List<Component> llistarTots() { return null; }

    @Override
    public Component obtenirPerCodi(String codiComponent) { return null; }

    @Override
    public List<Component> filtrarPerPreu(double preuMin, double preuMax) { return null; }

    @Override
    public List<Component> filtrarPerUnitat(String codiUnitat) { return null; }

    @Override
    public boolean inserirItem(Component c) { return false; }

    @Override
    public boolean inserirComponent(Component c) { return false; }
}