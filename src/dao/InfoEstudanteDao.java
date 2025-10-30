
package dao;

import java.util.List;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import util.FabricaConexao; 

import models.ModeloEstudante;
import models.ModeloMensalidade;
/**
 * @author Julius Rapha
 */
public class InfoEstudanteDao {
    
    private String sql;
    private Connection conexao = null;
    private PreparedStatement stmt = null;
    private Statement stm = null;
    private ResultSet rs = null;
    
    
    public ModeloEstudante getSingleStudent(int id) {
        ModeloEstudante aluno = new ModeloEstudante();
        sql = "SELECT * FROM estudantes WHERE id=?";
        try {
            this.conexao = FabricaConexao.criarConexao();
            this.stmt = this.conexao.prepareStatement(sql);
            this.stmt.setInt(1, id);
            rs = this.stmt.executeQuery();
            
            if (rs.next()) {
                aluno.setId(rs.getInt("id"));
                aluno.setNome(rs.getString("nome"));
                aluno.setSexo(rs.getString("sexo"));
                aluno.setClasse(rs.getInt("classe"));
                aluno.setCurso(rs.getString("curso"));
                aluno.setNivel(rs.getInt("nivel"));
                aluno.setMensalidade(rs.getDouble("mensalidade"));
                aluno.setDataInicio(rs.getString("data_inicio"));
                aluno.setEncarregado(rs.getString("encarregado"));
                aluno.setContacto1(rs.getInt("contacto1"));
                aluno.setContacto2(rs.getInt("contacto2"));
            } else {
                JOptionPane.showMessageDialog(null, "Estudante nao encontrado", "Busca por Nome,Sexo,Classe", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e, "Busca por Nome,Sexo,Classe", JOptionPane.ERROR_MESSAGE);
        } finally {
            try {
                if (this.conexao != null) this.conexao.close();
                if (this.stm != null) this.stm.close();
            } catch (SQLException er) {
                JOptionPane.showMessageDialog(null, er, "Busca por Nome,Sexo,Classe", JOptionPane.ERROR_MESSAGE);
            }
        }
        return aluno;
    }
    
    
    public List<ModeloMensalidade> getAllMonthlyFee(int estudanteId) {
        List<ModeloMensalidade> meses = new ArrayList<>();
        
        sql = "SELECT e.nome, e.classe, m.idMensalidade, m.montante, m.mesPago, m.dataPagamento, m.anoLectivo " +
            "FROM estudantes AS e INNER JOIN mensalidades AS m " +
            "ON e.id = m.idEstudante WHERE m.idEstudante =? " +
            "ORDER BY mesPago";
        try {
            this.conexao = FabricaConexao.criarConexao();
            this.stmt = this.conexao.prepareStatement(sql);
            this.stmt.setInt(1, estudanteId);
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
                if (this.stm != null) this.stm.close();
            } catch (SQLException er) {
                JOptionPane.showMessageDialog(null, er, "Busca de Mensalidade", JOptionPane.ERROR_MESSAGE);
            }
        }
        return meses;
    }
    
}
