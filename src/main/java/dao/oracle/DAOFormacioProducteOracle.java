package dao.oracle;

import dao.IDAOFormacioProducte;
import model.FormacioProducte;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DAOFormacioProducteOracle extends AbstractDAOOracle implements IDAOFormacioProducte {

    @Override
    public boolean actualitzarQuantitat(String codiItem, String codiProducte, double novaQuantitat) {
        String sql = "UPDATE FORMACIO_PRODUCTE SET QUANTITAT = ? WHERE CODI_ITEM = ? AND CODI_PRODUCTE = ?";
        try {
            obrirConnexio();
            PreparedStatement ps = prepararStatement(sql);
            ps.setDouble(1, novaQuantitat);
            ps.setString(2, codiItem);
            ps.setString(3, codiProducte);
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            System.err.println("Error actualitzant quantitat: " + e.getMessage());
            return false;
        } finally {
            try { tancarConnexio(); } catch (SQLException e) { e.printStackTrace(); }
        }
    }

    @Override
    public boolean eliminar(String codiItem, String codiProducte) {
        String sql = "DELETE FROM FORMACIO_PRODUCTE WHERE CODI_ITEM = ? AND CODI_PRODUCTE = ?";
        try {
            obrirConnexio();
            PreparedStatement ps = prepararStatement(sql);
            ps.setString(1, codiItem);
            ps.setString(2, codiProducte);
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            System.err.println("Error eliminant formacio: " + e.getMessage());
            return false;
        } finally {
            try { tancarConnexio(); } catch (SQLException e) { e.printStackTrace(); }
        }
    }

@Override
public boolean inserir(FormacioProducte f) {
    String sql = "INSERT INTO FORMACIO_PRODUCTE (CODI_ITEM, CODI_PRODUCTE, QUANTITAT) VALUES (?, ?, ?)";
    try {
        System.out.println("DEBUG INSERIR:");
        System.out.println(" - CODI_ITEM = " + f.getitem().getcodiIntern());
        System.out.println(" - CODI_PRODUCTE = " + f.getProducte().getCodiProducte());
        System.out.println(" - QUANTITAT = " + f.getquantitat());

        obrirConnexio();

        // VALIDACIÓ
        if(f.getitem().getcodiIntern().equals(f.getProducte().getCodiProducte())){
            System.err.println("❌ ERROR: CODI_ITEM igual a CODI_PRODUCTE");
            return false;
        }

        PreparedStatement ps = prepararStatement(sql);
        ps.setString(1, f.getitem().getcodiIntern());
        ps.setString(2, f.getProducte().getCodiProducte());
        ps.setDouble(3, f.getquantitat());

        int rows = ps.executeUpdate();
        System.out.println("DEBUG: Files afectades = " + rows);

        return rows > 0;
    } catch (SQLException e) {
        System.err.println("❌ SQL ERROR insert:");
        e.printStackTrace();
        return false;
    } finally {
        try { tancarConnexio(); } catch (SQLException e) { e.printStackTrace(); }
    }
}
    @Override
    public List<FormacioProducte> obtenirTots(String codiItem) {
        List<FormacioProducte> llista = new ArrayList<>();
        String sql = "SELECT CODI_PRODUCTE, CODI_ITEM, QUANTITAT FROM FORMACIO_PRODUCTE WHERE CODI_ITEM = ?";
        try {
            obrirConnexio();
            PreparedStatement ps = prepararStatement(sql);
            ps.setString(1, codiItem);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                FormacioProducte f = new FormacioProducte();
                // Aquí només guardem codis, si vols pots afegir DAOProducte i DAOItem per recuperar objectes
                f.setProducte(new model.Producte());
                f.getProducte().setCodiProducte(rs.getString("CODI_PRODUCTE"));
                f.setitem(new model.Item());
                f.getitem().setcodiIntern(rs.getString("CODI_ITEM"));
                f.setquantitat(rs.getDouble("QUANTITAT"));
                llista.add(f);
            }
        } catch (SQLException e) {
            System.err.println("Error obtenint formacio_producte: " + e.getMessage());
        } finally {
            try { tancarConnexio(); } catch (SQLException e) { e.printStackTrace(); }
        }
        return llista;
    }
}