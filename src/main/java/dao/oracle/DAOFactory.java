package dao.oracle;

import dao.*;

/**
 * Fàbrica de DAOs per obtenir les implementacions concretes Oracle.
 * Això permet canviar fàcilment la implementació sense modificar la resta del codi.
 */
public class DAOFactory {

    public static IDAOProducte getDAOProducte() {
        return new DAOProducteOracle();
    }

    public static IDAOComponent getDAOComponent() {
        return new DAOComponentOracle();
    }

    public static IDAOItem getDAOItem() {
        return new DAOItemOracle();
    }

    public static IDAOCompres getDAOCompres() {
        return new DAOCompresOracle();
    }

    public static IDAOFormacioProducte getDAOFormacioProducte() {
        return new DAOFormacioProducteOracle();
    }

    public static IDAOUnitatMesura getDAOUnitatMesura() {
        return new DAOUnitatMesuraOracle();
    }

    public static IDAOProveidor getDAOProveidor() {
        return new DAOProveidorOracle();
    }
    
    public static IDAOMunicipi getDAOMunicipi() {
        return new DAOMunicipiOracle();
    }

    // Si més endavant tens altres DAOs (ex. DAOFabricant), només cal afegir-los aquí
}