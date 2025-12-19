package dao.oracle;

import dao.IDAOUnitatMesura;
import model.UnitatMesura;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DAOUnitatMesuraOracle extends AbstractDAOOracle implements IDAOUnitatMesura {

    @Override
    public boolean inserir(UnitatMesura u) {
        String sql = "INSERT INTO UNITAT_MESURA (CODI, NOM) VALUES (?, ?)";
        try {
            obrirConnexio();
            PreparedStatement ps = prepararStatement(sql);
            ps.setString(1, u.getCodi());
            ps.setString(2, u.getNom());
            int files = ps.executeUpdate();
            tancarConnexio();
            return files > 0;
        } catch (SQLException e) {
            System.out.println("Error a inserir unitat: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean actualitzar(UnitatMesura u) {
        String sql = "UPDATE UNITAT_MESURA SET NOM = ? WHERE CODI = ?";
        try {
            obrirConnexio();
            PreparedStatement ps = prepararStatement(sql);
            ps.setString(1, u.getNom());
            ps.setString(2, u.getCodi());
            int files = ps.executeUpdate();
            tancarConnexio();
            return files > 0;
        } catch (SQLException e) {
            System.out.println("Error a actualitzar unitat: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean eliminar(String codi) {
        String sql = "DELETE FROM UNITAT_MESURA WHERE CODI = ?";
        try {
            obrirConnexio();
            PreparedStatement ps = prepararStatement(sql);
            ps.setString(1, codi);
            int files = ps.executeUpdate();
            tancarConnexio();
            return files > 0;
        } catch (SQLException e) {
            System.out.println("Error a eliminar unitat: " + e.getMessage());
            return false;
        }
    }

    @Override
    public UnitatMesura obtenirPerCodi(String codi) {
        String sql = "SELECT CODI, NOM FROM UNITAT_MESURA WHERE CODI = ?";
        try {
            obrirConnexio();
            PreparedStatement ps = prepararStatement(sql);
            ps.setString(1, codi);
            ResultSet rs = ps.executeQuery();
            UnitatMesura u = null;
            if (rs.next()) {
                u = new UnitatMesura(rs.getString("CODI"), rs.getString("NOM"));
            }
            tancarConnexio();
            return u;
        } catch (SQLException e) {
            System.out.println("Error a obtenir unitat per codi: " + e.getMessage());
            return null;
        }
    }

    @Override
    public List<UnitatMesura> llistarTots() {
        String sql = "SELECT CODI, NOM FROM UNITAT_MESURA ORDER BY CODI";
        List<UnitatMesura> llista = new ArrayList<>();
        try {
            obrirConnexio();
            PreparedStatement ps = prepararStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                llista.add(new UnitatMesura(rs.getString("CODI"), rs.getString("NOM")));
            }
            tancarConnexio();
        } catch (SQLException e) {
            System.out.println("Error a llistar unitats: " + e.getMessage());
        }
        return llista;
    }
}