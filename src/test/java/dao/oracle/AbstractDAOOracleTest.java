/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package dao.oracle;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author User
 */
public class AbstractDAOOracleTest {
    
    public AbstractDAOOracleTest() {
    }


    /**
     * Test of prepararStatement method, of class AbstractDAOOracle.
     */
    @org.junit.jupiter.api.Test
    public void testConnexio() throws Exception {

        System.out.println("prepararStatement");
        String sql = "";
        AbstractDAOOracle instance = new AbstractDAOOracleImpl();
        instance.obrirConnexio();
        
        PreparedStatement expResult =   instance.prepararStatement("select * from municipi");
        ResultSet rs = expResult.executeQuery();
        while(rs.next()){
            System.out.println(">"+rs.getString("NOM"));
        }
    }

    public class AbstractDAOOracleImpl extends AbstractDAOOracle {
    }
    
}
