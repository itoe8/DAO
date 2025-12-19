package dao.oracle;

import dao.IDAOComponent;
import model.Component;
import model.UnitatMesura;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DAOComponentOracle extends AbstractDAOOracle implements IDAOComponent {

    // ----------------------------------------------------------------------
    // ✔ Inserir només ITEM
    // ----------------------------------------------------------------------
    public boolean inserirItem(Component c) {
        String sql = "INSERT INTO ITEM (CODI_ITEM, TIPUS, IT_NOM, IT_DESC, IT_STOCK) VALUES (?, 'C', ?, ?, ?)";
        try {
            obrirConnexio();
            PreparedStatement ps = prepararStatement(sql);
            ps.setString(1, c.getcodiIntern());
            ps.setString(2, c.getNom());
            ps.setString(3, c.getDescripcio());
            ps.setInt(4, c.getStock());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("Error inserint ITEM:");
            e.printStackTrace();
            return false;
        } finally {
            try { tancarConnexio(); } catch (SQLException ex) {}
        }
    }

    // ----------------------------------------------------------------------
    // ✔ Inserir només COMPONENT (una fila per proveïdor)
    // ----------------------------------------------------------------------
    public boolean inserirComponent(Component c) {
        String sql = "INSERT INTO COMPONENT (CODI_COMPONENT, CODI_FABRICANT, PREU_MIG, UNITAT_MESURA) VALUES (?, ?, ?, ?)";
        try {
            obrirConnexio();
            PreparedStatement ps = prepararStatement(sql);
            ps.setString(1, c.getcodiComponent());
            ps.setString(2, c.getcodiFabricant());
            ps.setDouble(3, c.getpreuMig());       // preu individual del proveïdor
            ps.setString(4, c.getunitatMesura().getCodi());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("Error inserint COMPONENT:");
            e.printStackTrace();
            return false;
        } finally {
            try { tancarConnexio(); } catch (SQLException ex) {}
        }
    }

    // ----------------------------------------------------------------------
    // ❗ Mantinc el mètode inserir(...) original per compatibilitat
    // ----------------------------------------------------------------------
    @Override
    public boolean inserir(Component c) {
        System.err.println("⚠ AVÍS: No utilitzis inserir(c). Usa inserirItem() + inserirComponent().");
        return false;
    }

    // ----------------------------------------------------------------------
    // 🔹 Actualitzar preu mig automàticament
    // ----------------------------------------------------------------------
    public boolean actualitzarPreuMig(String codiComponent) {
        String sql = "UPDATE COMPONENT SET PREU_MIG = (" +
                     "SELECT AVG(PREU_MIG) FROM COMPONENT WHERE CODI_COMPONENT=?" +
                     ") WHERE CODI_COMPONENT=?";
        try {
            obrirConnexio();
            PreparedStatement ps = prepararStatement(sql);
            ps.setString(1, codiComponent);
            ps.setString(2, codiComponent);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("Error actualitzant preu mig:");
            e.printStackTrace();
            return false;
        } finally {
            try { tancarConnexio(); } catch (SQLException ex) {}
        }
    }

    // ----------------------------------------------------------------------
    // UPDATE, DELETE, LIST i obtenció per codi (igual que abans)
    // ----------------------------------------------------------------------
    @Override
    public boolean actualitzar(Component c) {
        String sqlItem = "UPDATE ITEM SET IT_NOM=?, IT_DESC=?, IT_STOCK=? WHERE CODI_ITEM=?";
        String sqlComp = "UPDATE COMPONENT SET CODI_FABRICANT=?, PREU_MIG=?, UNITAT_MESURA=? WHERE CODI_COMPONENT=?";
        try {
            obrirConnexio();
            PreparedStatement psItem = prepararStatement(sqlItem);
            psItem.setString(1, c.getNom());
            psItem.setString(2, c.getDescripcio());
            psItem.setInt(3, c.getStock());
            psItem.setString(4, c.getcodiIntern());
            psItem.executeUpdate();

            PreparedStatement psComp = prepararStatement(sqlComp);
            psComp.setString(1, c.getcodiFabricant());
            psComp.setDouble(2, c.getpreuMig());
            psComp.setString(3, c.getunitatMesura().getCodi());
            psComp.setString(4, c.getcodiComponent());
            psComp.executeUpdate();

            return true;
        } catch (SQLException e) {
            System.err.println("Error actualitzant component:");
            e.printStackTrace();
            return false;
        } finally {
            try { tancarConnexio(); } catch (SQLException ex) {}
        }
    }

    @Override
    public boolean eliminar(String codiComponent) {
        String sqlComp = "DELETE FROM COMPONENT WHERE CODI_COMPONENT=?";
        String sqlItem = "DELETE FROM ITEM WHERE CODI_ITEM=?";
        try {
            obrirConnexio();
            PreparedStatement psComp = prepararStatement(sqlComp);
            psComp.setString(1, codiComponent);
            psComp.executeUpdate();

            PreparedStatement psItem = prepararStatement(sqlItem);
            psItem.setString(1, codiComponent);
            psItem.executeUpdate();

            return true;
        } catch (SQLException e) {
            System.err.println("Error eliminant component:");
            e.printStackTrace();
            return false;
        } finally {
            try { tancarConnexio(); } catch (SQLException ex) {}
        }
    }

    @Override
    public List<Component> llistarTots() {
        List<Component> llista = new ArrayList<>();
        String sql = """
            SELECT c.CODI_COMPONENT, i.CODI_ITEM, i.IT_NOM, i.IT_DESC, i.IT_STOCK,
                   c.PREU_MIG, c.UNITAT_MESURA, c.CODI_FABRICANT, i.TIPUS
            FROM COMPONENT c
            JOIN ITEM i ON c.CODI_COMPONENT = i.CODI_ITEM
            WHERE i.TIPUS='C'
            ORDER BY c.CODI_COMPONENT
        """;
        try {
            obrirConnexio();
            PreparedStatement ps = prepararStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Component c = new Component(
                    rs.getString("CODI_COMPONENT"),
                    rs.getString("CODI_ITEM"),
                    rs.getString("IT_NOM"),
                    rs.getString("IT_DESC"),
                    rs.getInt("IT_STOCK"),
                    rs.getDouble("PREU_MIG"),
                    new UnitatMesura(rs.getString("UNITAT_MESURA"), ""),
                    rs.getString("CODI_FABRICANT"),
                    rs.getString("TIPUS").charAt(0)
                );
                llista.add(c);
            }
        } catch (SQLException e) {
            System.err.println("Error llistant components:");
            e.printStackTrace();
        } finally {
            try { tancarConnexio(); } catch (SQLException ex) {}
        }
        return llista;
    }

    @Override
    public Component obtenirPerCodi(String codi) {
        String sql = """
            SELECT c.CODI_COMPONENT, i.CODI_ITEM, i.IT_NOM, i.IT_DESC, i.IT_STOCK,
                   c.PREU_MIG, c.UNITAT_MESURA, c.CODI_FABRICANT, i.TIPUS
            FROM COMPONENT c
            JOIN ITEM i ON c.CODI_COMPONENT = i.CODI_ITEM
            WHERE c.CODI_COMPONENT=?
        """;
        try {
            obrirConnexio();
            PreparedStatement ps = prepararStatement(sql);
            ps.setString(1, codi);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Component(
                    rs.getString("CODI_COMPONENT"),
                    rs.getString("CODI_ITEM"),
                    rs.getString("IT_NOM"),
                    rs.getString("IT_DESC"),
                    rs.getInt("IT_STOCK"),
                    rs.getDouble("PREU_MIG"),
                    new UnitatMesura(rs.getString("UNITAT_MESURA"), ""),
                    rs.getString("CODI_FABRICANT"),
                    rs.getString("TIPUS").charAt(0)
                );
            }
        } catch (SQLException e) {
            System.err.println("Error obtenint component:");
            e.printStackTrace();
        } finally {
            try { tancarConnexio(); } catch (SQLException ex) {}
        }
        return null;
    }

    @Override
    public List<Component> filtrarPerPreu(double preuMin, double preuMax) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Component> filtrarPerUnitat(String codiUnitat) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}