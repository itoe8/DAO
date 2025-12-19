package dao.oracle;

import model.Municipi;
import model.Proveidor;
import dao.IDAOProveidor;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * DAO per gestionar Proveidors a Oracle.
 */
public class DAOProveidorOracle extends AbstractDAOOracle implements IDAOProveidor {

    public DAOProveidorOracle() {
    }



    /**
     * Obté un proveïdor a partir del seu codi.
     * @param codiProveidor Codi del proveïdor
     * @return Proveidor amb el municipi carregat, o null si no existeix
     */
    public Proveidor obtenirPerCodi(String codiProveidor) {
        String sql = "SELECT CODI_PROVEIDOR, CIF, RAO_SOCIAL, LINIA_ADREÇA_FACTURACIO, PERSONA_CONTACTE, TELEFON_CONTACTE, MUNICIPI " +
                     "FROM PROVEIDOR WHERE CODI_PROVEIDOR = ?";
        Proveidor p = null;
        try {
            obrirConnexio();
            PreparedStatement ps = prepararStatement(sql);
            ps.setString(1, codiProveidor);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                p = new Proveidor();
                p.setcodiProveidor(rs.getString("CODI_PROVEIDOR"));
                p.setcif(rs.getString("CIF"));
                p.setraoSocial(rs.getString("RAO_SOCIAL"));
                p.setliniaAdreça(rs.getString("LINIA_ADREÇA_FACTURACIO"));
                p.setpersonaContacte(rs.getString("PERSONA_CONTACTE"));
                p.settelefon(rs.getInt("TELEFON_CONTACTE"));

                // Carregar municipi
                String codiMunicipi = rs.getString("MUNICIPI");
                p.setmunicipi(obtenirMunicipiPerCodi(codiMunicipi));
            }
        } catch (SQLException e) {
            System.err.println("Error obtenint proveïdor: " + e.getMessage());
        } finally {
            try { tancarConnexio(); }
            catch (SQLException ex) { Logger.getLogger(DAOProveidorOracle.class.getName()).log(Level.SEVERE, null, ex); }
        }
        return p;
    }

    /**
     * Obté tots els proveïdors.
     * @return Llista de proveïdors amb els municipis carregats
     */
@Override
public List<Proveidor> llistarTots() {
    List<Proveidor> llista = new ArrayList<>();
    String sql = "SELECT CODI_PROVEIDOR, CIF, RAO_SOCIAL, LINIA_ADREÇA_FACTURACIO, PERSONA_CONTACTE, TELEFON_CONTACTE, MUNICIPI FROM PROVEIDOR";
    try {
        obrirConnexio();
        PreparedStatement ps = prepararStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Proveidor p = new Proveidor();
            p.setcodiProveidor(rs.getString("CODI_PROVEIDOR"));
            p.setcif(rs.getString("CIF"));
            p.setraoSocial(rs.getString("RAO_SOCIAL"));
            p.setliniaAdreça(rs.getString("LINIA_ADREÇA_FACTURACIO"));
            p.setpersonaContacte(rs.getString("PERSONA_CONTACTE"));
            p.settelefon(rs.getInt("TELEFON_CONTACTE"));
            String codiMunicipi = rs.getString("MUNICIPI");
            p.setmunicipi(obtenirMunicipiPerCodi(codiMunicipi)); // pots deixar aquesta crida
            llista.add(p);
        }

        rs.close();
        ps.close();
    } catch (SQLException e) {
        System.err.println("Error llistant proveïdors: " + e.getMessage());
    } finally {
        try { tancarConnexio(); } 
        catch (SQLException ex) { Logger.getLogger(DAOProveidorOracle.class.getName()).log(Level.SEVERE, null, ex); }
    }
    return llista;
}

    /**
     * Obté un municipi a partir del seu codi.
     * @param codiMunicipi Codi del municipi
     * @return Municipi amb codi i nom
     */
    private Municipi obtenirMunicipiPerCodi(String codiMunicipi) {
        String sql = "SELECT CODI_MUNICIPI, NOM FROM MUNICIPI WHERE CODI_MUNICIPI = ?";
        Municipi m = null;
        try {
            PreparedStatement ps = prepararStatement(sql);
            ps.setString(1, codiMunicipi);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                m = new Municipi();
                m.setcodiMunicipi(rs.getString("CODI_MUNICIPI"));
                m.setNom(rs.getString("NOM"));
            }
        } catch (SQLException e) {
            System.err.println("Error obtenint municipi: " + e.getMessage());
        }
        return m;
    }
}