
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import util.FabricaConexao;
import models.ModeloContabilidade;
/**
 * @author Julius Rapha
 */
public class ContabilidadeDao {
    
    private String sql1, sql2;
    private Connection conexao = null;
    private PreparedStatement stmt = null;
    private Statement stm = null;
    private ResultSet rs = null;
    
    
    public ModeloContabilidade ContabilidadeMensal(String mes, int anoLectivo) {
        int valorPago=0, valorDivida=0, valorTotal=0;
        ModeloContabilidade cont = new ModeloContabilidade();
        
        sql1 = "SELECT sum(montante) from estudantes as e INNER JOIN mensalidades as m \n" +
                "on e.id = m.idEstudante where mesPago=? AND anoLectivo=?";
        sql2 = "SELECT sum(mensalidade) FROM estudantes";
        
        try {
            this.conexao = FabricaConexao.criarConexao();
            this.stmt = this.conexao.prepareStatement(sql1);
            this.stmt.setString(1, mes);
            this.stmt.setInt(2, anoLectivo);
            rs = this.stmt.executeQuery();
            
            if (rs.next()) valorPago = rs.getInt("sum(montante)");
            //this.rs.close();
            
            this.stm = this.conexao.createStatement();
            this.rs = this.stm.executeQuery(sql2);
            
            if (rs.next()) valorTotal = rs.getInt("sum(mensalidade)");
            
            this.rs.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e, "Contabilidade Mensal", JOptionPane.ERROR_MESSAGE);
        } finally {
            try {
                if (this.conexao != null) this.conexao.close();
                if (this.stmt != null) this.stmt.close();
                if (this.stm != null) this.stm.close();
            } catch (SQLException er) {
                JOptionPane.showMessageDialog(null, er, "Contabilidade Mensal", JOptionPane.ERROR_MESSAGE);
            }
        }
        valorDivida = valorTotal - valorPago;
        
        cont.setQuantiaPaga(valorPago);
        cont.setQuantiaDivida(valorDivida);
        cont.setQuantiaTotal(valorTotal);
        
        return cont;
    }
    
}
