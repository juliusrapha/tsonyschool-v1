
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import models.ModeloMensalidade;
import util.FabricaConexao;

/**
 *
 * @author Julius Rapha
 */
public class RelatorioMensalidadeDao {
    
    private Connection conexao = null;
    private PreparedStatement stmt = null;
    private ResultSet rs = null;
    private String sql;
    
    
    public List<ModeloMensalidade> getAllMonths(String mes, int anoLectivo) {
        List<ModeloMensalidade> meses = new ArrayList<>();
        
        sql = "SELECT e.nome, e.classe, m.idMensalidade, m.montante, m.mesPago, m.dataPagamento, m.anoLectivo " +
            "FROM estudantes AS e INNER JOIN mensalidades AS m " +
            "ON e.id = m.idEstudante WHERE mesPago=? AND anoLectivo=? ORDER BY mesPago";
        try {
            this.conexao = FabricaConexao.criarConexao();
            this.stmt = this.conexao.prepareStatement(sql);
            this.stmt.setString(1, mes);
            this.stmt.setInt(2, anoLectivo);
            this.rs = this.stmt.executeQuery();
            
            while (rs.next()) {
                ModeloMensalidade m = new ModeloMensalidade();
                
                m.setId(rs.getInt("idMensalidade"));
                m.setMesPago(rs.getString("mesPago"));
                m.setValor(rs.getDouble("montante"));
                m.setDataPagamento(rs.getString("dataPagamento"));
                m.setAnolectivo(rs.getInt("anoLectivo"));
                m.setAlunoNome(rs.getString("nome"));
                m.setAlunoclasse(rs.getInt("classe"));
                
                meses.add(m);
            }
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e, "Busca Mensalidade", JOptionPane.ERROR_MESSAGE);
        } finally {
            try {
                if (this.conexao != null) this.conexao.close();
                if (this.stmt != null) this.stmt.close();
            } catch (SQLException er) {
                JOptionPane.showMessageDialog(null, er, "Busca de Mensalidade", JOptionPane.ERROR_MESSAGE);
            }
        }
        return meses;
    }
    
    
    public List<ModeloMensalidade> getAllMonths(int anoLectivo) {
        List<ModeloMensalidade> meses = new ArrayList<>();
        
        sql = "SELECT e.nome, e.classe, m.idMensalidade, m.montante, m.mesPago, m.dataPagamento, m.anoLectivo " +
            "FROM estudantes AS e INNER JOIN mensalidades AS m " +
            "ON e.id = m.idEstudante WHERE anoLectivo=? ORDER BY mesPago";
        try {
            this.conexao = FabricaConexao.criarConexao();
            this.stmt = this.conexao.prepareStatement(sql);
            this.stmt.setInt(1, anoLectivo);
            this.rs = this.stmt.executeQuery();
            
            while (rs.next()) {
                ModeloMensalidade m = new ModeloMensalidade();
                
                m.setId(rs.getInt("idMensalidade"));
                m.setMesPago(rs.getString("mesPago"));
                m.setValor(rs.getDouble("montante"));
                m.setDataPagamento(rs.getString("dataPagamento"));
                m.setAnolectivo(rs.getInt("anoLectivo"));
                m.setAlunoNome(rs.getString("nome"));
                m.setAlunoclasse(rs.getInt("classe"));
                
                meses.add(m);
            }
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e, "Busca Mensalidade", JOptionPane.ERROR_MESSAGE);
        } finally {
            try {
                if (this.conexao != null) this.conexao.close();
                if (this.stmt != null) this.stmt.close();
            } catch (SQLException er) {
                JOptionPane.showMessageDialog(null, er, "Busca de Mensalidade", JOptionPane.ERROR_MESSAGE);
            }
        }
        return meses;
    }
}
