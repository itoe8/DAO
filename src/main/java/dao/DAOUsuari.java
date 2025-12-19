package dao;

import model.Usuari;
import java.util.List;

/**
 * Classe abstracta DAOUsuari.
 * Conté funcionalitats comunes per a totes les implementacions DAO d'Usuari.
 */
public abstract class DAOUsuari implements IDAOUsuari {

    /**
     * Comprova si l'usuari existeix a la base de dades.
     * @param usuari Nom d'usuari a comprovar
     * @return true si existeix, false si no
     */
    public boolean existeixUsuari(String usuari) {
        List<Usuari> llista = llistarTots();
        if (llista != null) {
            for (Usuari u : llista) {
                if (u.getUsuari().equalsIgnoreCase(usuari)) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Valida si l'usuari i la contrasenya són correctes.
     * @param usuari Nom d'usuari
     * @param password Contrasenya
     * @return true si són correctes, false si no
     */
    public boolean loginCorrecte(String usuari, String password) {
        Usuari u = validarUsuari(usuari, password);
        return u != null;
    }

    /**
     * Pot contenir mètodes comuns de logging o validacions.
     * Ex.: neteja de strings, validació de contrasenya, etc.
     */
    protected String netejarString(String s) {
        if (s == null) return "";
        return s.trim();
    }

    // Els mètodes abstractes de l'interface IDAOUsuari
    // els implementarem a les subclasses concretes (ex: DAOUsuariOracle)
    @Override
    public abstract Usuari validarUsuari(String usuari, String password);

    @Override
    public abstract boolean inserir(Usuari u);

    @Override
    public abstract boolean modificar(Usuari u);

    @Override
    public abstract boolean eliminar(String usuari);

    @Override
    public abstract List<Usuari> llistarTots();
}
