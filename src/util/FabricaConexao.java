
package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author Julius Rapha
 */
public class FabricaConexao {
    //nome do banco de dados 
    private static final String DATABASE = "tsony";
    // nome do usuario
    private static final String USER = "root";
    // senha do usuario
    private static final String PASSWORD = "";
    //url do banco de dados
    private static final String DATABASE_URL = "jdbc:mysql://localhost:3306/" + DATABASE;
    

    public static Connection criarConexao() {
        
        Connection conecta = null; 
        
        try {
            //criando conexao
            Class.forName("com.mysql.cj.jdbc.Driver");
            conecta = DriverManager.getConnection(DATABASE_URL, USER, PASSWORD);
        } 
        catch (ClassNotFoundException | SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        return conecta;
    }
    
    
    /*testando a conexao com mysql
    public static void main(String[] args) {
         
        Connection con = criarConexao();
        
        if (con != null) {
            System.out.println("conexao bem sucedida!  "+con);
        } else {
            System.out.println("conexao mal sucedida");
        }
    }*/
}
