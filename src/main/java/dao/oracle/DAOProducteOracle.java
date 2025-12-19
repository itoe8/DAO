package dao.oracle;

import dao.IDAOProducte;
import model.Producte;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Classe DAO per accedir als productes a Oracle.
 * Gestiona les taules PRODUCTE i ITEM (TIPUS = 'P').
 */
public class DAOProducteOracle extends AbstractDAOOracle implements IDAOProducte {

    // ============================================================
    // INSERTAR
    // ============================================================
    /**
     * Insereix un nou producte a la base de dades.
     * Es fan dues insercions: una a ITEM i una a PRODUCTE.
     *
     * @param p Producte a inserir
     * @return true si s’ha inserit correctament, false si hi ha hagut error
     */
    @Override
    public boolean inserir(Producte p) {
        boolean inserit = false;
        String sqlItem = """
            INSERT INTO ITEM (CODI_ITEM, IT_NOM, IT_DESC, IT_STOCK, TIPUS)
            VALUES (?, ?, ?, ?, 'P')
        """;
        String sqlProducte = """
            INSERT INTO PRODUCTE (CODI_PRODUCTE)
            VALUES (?)
        """;

        try {
            obrirConnexio();
            PreparedStatement psItem = prepararStatement(sqlItem);
            psItem.setString(1, p.getcodiIntern());
            psItem.setString(2, p.getNom());
            psItem.setString(3, p.getDescripcio());
            psItem.setInt(4, p.getStock());

            PreparedStatement psProd = prepararStatement(sqlProducte);
            psProd.setString(1, p.getCodiProducte());

            psItem.executeUpdate();
            psProd.executeUpdate();

            inserit = true;
        } catch (SQLException e) {
            System.err.println("Error inserint producte: " + e.getMessage());
        } finally {
            try {
                tancarConnexio();
            } catch (SQLException ex) {
                Logger.getLogger(DAOProducteOracle.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return inserit;
    }

    // ============================================================
    // ACTUALITZAR
    // ============================================================
    /**
     * Actualitza les dades d’un producte existent (taula ITEM).
     *
     * @param p Producte amb les noves dades
     * @return true si s’ha actualitzat, false si hi ha error
     */
    @Override
    public boolean actualitzar(Producte p) {
        boolean actualitzat = false;
        String sql = """
            UPDATE ITEM
            SET IT_NOM = ?, IT_DESC = ?, IT_STOCK = ?
            WHERE CODI_ITEM = ? AND TIPUS = 'P'
        """;

        try {
            obrirConnexio();
            PreparedStatement ps = prepararStatement(sql);
            ps.setString(1, p.getNom());
            ps.setString(2, p.getDescripcio());
            ps.setInt(3, p.getStock());
            ps.setString(4, p.getcodiIntern());

            int files = ps.executeUpdate();
            actualitzat = (files > 0);
        } catch (SQLException e) {
            System.err.println("Error actualitzant producte: " + e.getMessage());
        } finally {
            try {
                tancarConnexio();
            } catch (SQLException ex) {
                Logger.getLogger(DAOProducteOracle.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return actualitzat;
    }

    // ============================================================
    // ELIMINAR
    // ============================================================
    /**
     * Elimina un producte de la base de dades.
     * Primer elimina de PRODUCTE i després d’ITEM.
     *
     * @param codi Codi del producte a eliminar
     * @return true si s’ha eliminat, false si no existeix o hi ha error
     */
    @Override
    public boolean eliminar(String codi) {
        boolean eliminat = false;
        String sqlProducte = "DELETE FROM PRODUCTE WHERE CODI_PRODUCTE = ?";
        String sqlItem = "DELETE FROM ITEM WHERE CODI_ITEM = ? AND TIPUS = 'P'";

        try {
            obrirConnexio();

            PreparedStatement psProd = prepararStatement(sqlProducte);
            psProd.setString(1, codi);
            psProd.executeUpdate();

            PreparedStatement psItem = prepararStatement(sqlItem);
            psItem.setString(1, codi);
            psItem.executeUpdate();

            eliminat = true;
        } catch (SQLException e) {
            System.err.println("Error eliminant producte: " + e.getMessage());
        } finally {
            try {
                tancarConnexio();
            } catch (SQLException ex) {
                Logger.getLogger(DAOProducteOracle.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return eliminat;
    }

    // ============================================================
    // LLISTAR TOTS
    // ============================================================
    /**
     * Retorna tots els productes de la base de dades (TIPUS = 'P').
     *
     * @return Llista de productes
     */
@Override
public List<Producte> llistarTots() {
    List<Producte> llista = new ArrayList<>();
    String sql = """
        SELECT p.CODI_PRODUCTE, i.CODI_ITEM, i.IT_NOM, i.IT_DESC, i.IT_STOCK, i.TIPUS
        FROM PRODUCTE p
        JOIN ITEM i ON p.CODI_PRODUCTE = i.CODI_ITEM
        WHERE i.TIPUS = 'P'
        ORDER BY p.CODI_PRODUCTE
    """;
    try {
        obrirConnexio();
        PreparedStatement ps = prepararStatement(sql);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            Producte p = new Producte(
                    rs.getString("CODI_PRODUCTE"),   // codiProducte
                    rs.getString("CODI_ITEM"),       // codiIntern (IMPORTANT)
                    rs.getString("IT_NOM"),          // nom
                    rs.getString("IT_DESC"),         // descripcio
                    rs.getInt("IT_STOCK"),           // stock
                    rs.getString("TIPUS").charAt(0)  // tipus
            );
            llista.add(p);
        }
    } catch (SQLException e) {
        System.err.println("Error a llistar productes:");
        e.printStackTrace();
    } finally {
        try {
            tancarConnexio();
        } catch (SQLException ex) {
            Logger.getLogger(DAOProducteOracle.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    return llista;
}

    // ============================================================
    // OBTENIR PER CODI
    // ============================================================
    /**
     * Retorna un producte concret pel seu codi.
     *
     * @param codi Codi del producte
     * @return Producte o null si no existeix
     */

@Override
public Producte obtenirPerCodi(String codi) {
    Producte p = null;
    String sql = """
        SELECT p.CODI_PRODUCTE, i.CODI_ITEM, i.IT_NOM, i.IT_DESC, i.IT_STOCK, i.TIPUS
        FROM PRODUCTE p
        JOIN ITEM i ON p.CODI_PRODUCTE = i.CODI_ITEM
        WHERE i.TIPUS = 'P' AND p.CODI_PRODUCTE = ?
    """;

    try {
        obrirConnexio();
        PreparedStatement ps = prepararStatement(sql);
        ps.setString(1, codi);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            p = new Producte(
                    rs.getString("CODI_PRODUCTE"),
                    rs.getString("CODI_ITEM"),
                    rs.getString("IT_NOM"),
                    rs.getString("IT_DESC"),
                    rs.getInt("IT_STOCK"),
                    rs.getString("TIPUS").charAt(0)
            );
        }

    } catch (SQLException e) {
        System.err.println("Error a obtenir el producte amb codi: " + codi);
        e.printStackTrace();
    } finally {
        try {
            tancarConnexio();
        } catch (SQLException ex) {
            Logger.getLogger(DAOProducteOracle.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    return p;
}

}