package dao;

import model.Proveidor;
import java.util.List;

public interface IDAOProveidor {
    List<Proveidor> llistarTots();
    Proveidor obtenirPerCodi(String codiProveidor);
}