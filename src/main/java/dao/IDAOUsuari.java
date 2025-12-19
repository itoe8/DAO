package dao;

import model.Usuari;
import java.util.List;

public interface IDAOUsuari {
    Usuari validarUsuari(String usuari, String password);
    boolean inserir(Usuari u);
    boolean modificar(Usuari u);
    boolean eliminar(String usuari);
    List<Usuari> llistarTots();
}
