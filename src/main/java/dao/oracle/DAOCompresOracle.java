package dao.oracle;

import dao.IDAOCompres;
import model.Compres;
import model.Component;
import model.Proveidor;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * DAO per gestionar les compres (Compres) a Oracle.
 */
public class DAOCompresOracle extends AbstractDAOOracle implements IDAOCompres {

    private final DAOComponentOracle daoComponent = new DAOComponentOracle();
    private final DAOProveidorOracle daoProveidor = new DAOProveidorOracle();

    @Override
    public boolean actualitzarPreu(String codiComponent, String codiProveidor, double nouPreu) {
        String sql = "UPDATE COMPRES SET PREU = ? WHERE CODI_COMPONENT = ? AND CODI_PROVEIDOR = ?";
        try {
            obrirConnexio();
            PreparedStatement ps = prepararStatement(sql);
            ps.setDouble(1, nouPreu);
            ps.setString(2, codiComponent);
            ps.setString(3, codiProveidor);
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            System.err.println("Error actualitzant preu: " + e.getMessage());
            return false;
        } finally {
            try { tancarConnexio(); } 
            catch (SQLException ex) { Logger.getLogger(DAOCompresOracle.class.getName()).log(Level.SEVERE, null, ex); }
        }
    }

    @Override
    public boolean eliminar(String codiComponent, String codiProveidor) {
        String sql = "DELETE FROM COMPRES WHERE CODI_COMPONENT = ? AND CODI_PROVEIDOR = ?";
        try {
            obrirConnexio();
            PreparedStatement ps = prepararStatement(sql);
            ps.setString(1, codiComponent);
            ps.setString(2, codiProveidor);
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            System.err.println("Error eliminant compra: " + e.getMessage());
            return false;
        } finally {
            try { tancarConnexio(); } 
            catch (SQLException ex) { Logger.getLogger(DAOCompresOracle.class.getName()).log(Level.SEVERE, null, ex); }
        }
    }

    @Override
    public boolean inserir(Compres compra) {
        String sql = "INSERT INTO COMPRES (CODI_COMPONENT, CODI_PROVEIDOR, PREU) VALUES (?, ?, ?)";
        try {
            obrirConnexio();
            PreparedStatement ps = prepararStatement(sql);
            ps.setString(1, compra.getComponent().getcodiIntern());
            ps.setString(2, compra.getProveidor().getcodiProveidor());
            ps.setDouble(3, compra.getpreu());
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            System.err.println("Error inserint compra: " + e.getMessage());
            return false;
        } finally {
            try { tancarConnexio(); } 
            catch (SQLException ex) { Logger.getLogger(DAOCompresOracle.class.getName()).log(Level.SEVERE, null, ex); }
        }
    }

    @Override
    public List<Compres> llistarTots() {
        List<Compres> llista = new ArrayList<>();
        String sql = "SELECT CODI_COMPONENT, CODI_PROVEIDOR, PREU FROM COMPRES ORDER BY CODI_COMPONENT";
        try {
            obrirConnexio();
            PreparedStatement ps = prepararStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Compres c = new Compres();
                c.setComponent(daoComponent.obtenirPerCodi(rs.getString("CODI_COMPONENT")));
                c.setProveidor(daoProveidor.obtenirPerCodi(rs.getString("CODI_PROVEIDOR")));
                c.setpreu(rs.getDouble("PREU"));
                llista.add(c);
            }
        } catch (SQLException e) {
            System.err.println("Error llistant compres: " + e.getMessage());
        } finally {
            try { tancarConnexio(); } 
            catch (SQLException ex) { Logger.getLogger(DAOCompresOracle.class.getName()).log(Level.SEVERE, null, ex); }
        }
        return llista;
    }

    @Override
    public List<Compres> obtenirPerComponent(String codiComponent) {
        List<Compres> llista = new ArrayList<>();
        String sql = "SELECT CODI_COMPONENT, CODI_PROVEIDOR, PREU FROM COMPRES WHERE CODI_COMPONENT = ?";
        try {
            obrirConnexio();
            PreparedStatement ps = prepararStatement(sql);
            ps.setString(1, codiComponent);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Compres c = new Compres();
                c.setComponent(daoComponent.obtenirPerCodi(rs.getString("CODI_COMPONENT")));
                c.setProveidor(daoProveidor.obtenirPerCodi(rs.getString("CODI_PROVEIDOR")));
                c.setpreu(rs.getDouble("PREU"));
                llista.add(c);
            }
        } catch (SQLException e) {
            System.err.println("Error obtenint compres per component: " + e.getMessage());
        } finally {
            try { tancarConnexio(); } 
            catch (SQLException ex) { Logger.getLogger(DAOCompresOracle.class.getName()).log(Level.SEVERE, null, ex); }
        }
        return llista;
    }

    @Override
    public List<Compres> obtenirPerProveidor(String codiProveidor) {
        List<Compres> llista = new ArrayList<>();
        String sql = "SELECT CODI_COMPONENT, CODI_PROVEIDOR, PREU FROM COMPRES WHERE CODI_PROVEIDOR = ?";
        try {
            obrirConnexio();
            PreparedStatement ps = prepararStatement(sql);
            ps.setString(1, codiProveidor);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Compres c = new Compres();
                c.setComponent(daoComponent.obtenirPerCodi(rs.getString("CODI_COMPONENT")));
                c.setProveidor(daoProveidor.obtenirPerCodi(rs.getString("CODI_PROVEIDOR")));
                c.setpreu(rs.getDouble("PREU"));
                llista.add(c);
            }
        } catch (SQLException e) {
            System.err.println("Error obtenint compres per proveidor: " + e.getMessage());
        } finally {
            try { tancarConnexio(); } 
            catch (SQLException ex) { Logger.getLogger(DAOCompresOracle.class.getName()).log(Level.SEVERE, null, ex); }
        }
        return llista;
    }
}