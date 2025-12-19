package dao.oracle;

import dao.IDAOUsuari;
import model.Usuari;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DAOUsuariOracle extends AbstractDAOOracle implements IDAOUsuari {

    @Override
    public boolean inserir(Usuari u) {
        String sql = "INSERT INTO USUARI (USUARI, PASSWORD, NOM_COMPLET) VALUES (?, ?, ?)";
        try {
            obrirConnexio();
            PreparedStatement ps = prepararStatement(sql);
            ps.setString(1, u.getUsuari());
            ps.setString(2, u.getPassword());
            ps.setString(3, u.getNomComplet());
            int files = ps.executeUpdate();
            tancarConnexio();
            return files > 0;
        } catch (SQLException e) {
            System.out.println("Error a inserir usuari: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean modificar(Usuari u) {
        String sql = "UPDATE USUARI SET PASSWORD = ?, NOM_COMPLET = ? WHERE USUARI = ?";
        try {
            obrirConnexio();
            PreparedStatement ps = prepararStatement(sql);
            ps.setString(1, u.getPassword());
            ps.setString(2, u.getNomComplet());
            ps.setString(3, u.getUsuari());
            int files = ps.executeUpdate();
            tancarConnexio();
            return files > 0;
        } catch (SQLException e) {
            System.out.println("Error a modificar usuari: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean eliminar(String usuari) {
        String sql = "DELETE FROM USUARI WHERE USUARI = ?";
        try {
            obrirConnexio();
            PreparedStatement ps = prepararStatement(sql);
            ps.setString(1, usuari);
            int files = ps.executeUpdate();
            tancarConnexio();
            return files > 0;
        } catch (SQLException e) {
            System.out.println("Error a eliminar usuari: " + e.getMessage());
            return false;
        }
    }

    @Override
    public Usuari validarUsuari(String usuari, String password) {
        String sql = "SELECT USUARI, PASSWORD, NOM_COMPLET FROM USUARI WHERE USUARI = ? AND PASSWORD = ?";
        try {
            obrirConnexio();
            PreparedStatement ps = prepararStatement(sql);
            ps.setString(1, usuari);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            Usuari u = null;
            if (rs.next()) {
                u = new Usuari(
                        rs.getString("USUARI"),
                        rs.getString("PASSWORD"),
                        rs.getString("NOM_COMPLET")
                );
            }
            tancarConnexio();
            return u;
        } catch (SQLException e) {
            System.out.println("Error a validar usuari: " + e.getMessage());
            return null;
        }
    }

    @Override
    public List<Usuari> llistarTots() {
        String sql = "SELECT USUARI, PASSWORD, NOM_COMPLET FROM USUARI ORDER BY USUARI";
        List<Usuari> llista = new ArrayList<>();
        try {
            obrirConnexio();
            PreparedStatement ps = prepararStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                llista.add(new Usuari(
                        rs.getString("USUARI"),
                        rs.getString("PASSWORD"),
                        rs.getString("NOM_COMPLET")
                ));
            }
            tancarConnexio();
        } catch (SQLException e) {
            System.out.println("Error a llistar usuaris: " + e.getMessage());
        }
        return llista;
    }

}