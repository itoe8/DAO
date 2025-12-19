package dao.oracle;

import dao.IDAOItem;
import model.Item;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Implementació de IDAOItem per a Oracle.
 */
public class DAOItemOracle extends AbstractDAOOracle implements IDAOItem {

    @Override
    public boolean inserir(Item i) {
        String sql = "INSERT INTO ITEM (CODI_ITEM, TIPUS, IT_NOM, IT_DESC, IT_STOCK) VALUES (?, ?, ?, ?, ?)";
        try {
            obrirConnexio();
            PreparedStatement ps = prepararStatement(sql);
            ps.setString(1, i.codiIntern);
            ps.setString(2, String.valueOf(i.Tipus));
            ps.setString(3, i.Nom);
            ps.setString(4, i.Descripcio);
            ps.setInt(5, i.Stock);
            int files = ps.executeUpdate();
            return files > 0;
        } catch (SQLException e) {
            System.err.println("❌ Error en inserir ITEM:");
            e.printStackTrace();
            return false;
        } finally {
            try {
                tancarConnexio();
            } catch (SQLException ex) {
                Logger.getLogger(DAOItemOracle.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }

    @Override
    public boolean actualitzar(Item i) {
        String sql = "UPDATE ITEM SET TIPUS = ?, IT_NOM = ?, IT_DESC = ?, IT_STOCK = ? WHERE CODI_ITEM = ?";
        try {
            obrirConnexio();
            PreparedStatement ps = prepararStatement(sql);
            ps.setString(1, String.valueOf(i.Tipus));
            ps.setString(2, i.Nom);
            ps.setString(3, i.Descripcio);
            ps.setInt(4, i.Stock);
            ps.setString(5, i.codiIntern);
            int files = ps.executeUpdate();
            return files > 0;
        } catch (SQLException e) {
            System.err.println("❌ Error en actualitzar ITEM:");
            e.printStackTrace();
            return false;
        } finally {
            try {
                tancarConnexio();
            } catch (SQLException ex) {
                Logger.getLogger(DAOItemOracle.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }

    @Override
    public boolean eliminar(String codiItem) {
        String sql = "DELETE FROM ITEM WHERE CODI_ITEM = ?";
        try {
            obrirConnexio();
            PreparedStatement ps = prepararStatement(sql);
            ps.setString(1, codiItem);
            int files = ps.executeUpdate();
            return files > 0;
        } catch (SQLException e) {
            System.err.println("❌ Error en eliminar ITEM:");
            e.printStackTrace();
            return false;
        } finally {
            try {
                tancarConnexio();
            } catch (SQLException ex) {
                Logger.getLogger(DAOItemOracle.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }

    @Override
    public List<Item> llistarTots() {
        List<Item> items = new ArrayList<>();
        String sql = "SELECT * FROM ITEM ORDER BY IT_NOM";
        try {
            obrirConnexio();
            PreparedStatement ps = prepararStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Item i = new Item();
                i.codiIntern = rs.getString("CODI_ITEM");
                i.Tipus = rs.getString("TIPUS").charAt(0);
                i.Nom = rs.getString("IT_NOM");
                i.Descripcio = rs.getString("IT_DESC");
                i.Stock = rs.getInt("IT_STOCK");
                items.add(i);
            }
        } catch (SQLException e) {
            System.err.println("❌ Error en obtenir ítems:");
            e.printStackTrace();
        } finally {
            try {
                tancarConnexio();
            } catch (SQLException ex) {
                Logger.getLogger(DAOItemOracle.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return items;
    }

    @Override
    public Item obtenirPerCodi(String codiItem) {
        Item i = null;
        String sql = "SELECT * FROM ITEM WHERE CODI_ITEM = ?";
        try {
            obrirConnexio();
            PreparedStatement ps = prepararStatement(sql);
            ps.setString(1, codiItem);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                i = new Item();
                i.codiIntern = rs.getString("CODI_ITEM");
                i.Tipus = rs.getString("TIPUS").charAt(0);
                i.Nom = rs.getString("IT_NOM");
                i.Descripcio = rs.getString("IT_DESC");
                i.Stock = rs.getInt("IT_STOCK");
            }
        } catch (SQLException e) {
            System.err.println("❌ Error en obtenir ITEM per codi:");
            e.printStackTrace();
        } finally {
            try {
                tancarConnexio();
            } catch (SQLException ex) {
                Logger.getLogger(DAOItemOracle.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return i;
    }

    @Override
    public List<Item> filtrarPerTipus(char tipus) {
        List<Item> items = new ArrayList<>();
        String sql = "SELECT * FROM ITEM WHERE TIPUS = ? ORDER BY IT_NOM";
        try {
            obrirConnexio();
            PreparedStatement ps = prepararStatement(sql);
            ps.setString(1, String.valueOf(tipus));
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Item i = new Item();
                i.codiIntern = rs.getString("CODI_ITEM");
                i.Tipus = rs.getString("TIPUS").charAt(0);
                i.Nom = rs.getString("IT_NOM");
                i.Descripcio = rs.getString("IT_DESC");
                i.Stock = rs.getInt("IT_STOCK");
                items.add(i);
            }
        } catch (SQLException e) {
            System.err.println("❌ Error en filtrar ítems per tipus:");
            e.printStackTrace();
        } finally {
            try {
                tancarConnexio();
            } catch (SQLException ex) {
                Logger.getLogger(DAOItemOracle.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return items;
    }
}