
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
/**
 *
 * @author Julius Rapha
 */
public class TodosEstudantesDao {
    
    private String sql;
    private Connection conexao = null;
    private PreparedStatement stmt = null;
    private Statement stm = null;
    private ResultSet rs = null;
    
    public List<ModeloEstudante> getAllStudent() {
        List<ModeloEstudante> estudantes = new ArrayList<>();
        sql = "SELECT * FROM estudantes ORDER BY nome";
        try {
            this.conexao = FabricaConexao.criarConexao();
            this.stm = this.conexao.createStatement();
            rs = this.stm.executeQuery(sql);
            
            while (rs.next()) {
                ModeloEstudante aluno = new ModeloEstudante();
                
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
                
                estudantes.add(aluno);
            }
                //JOptionPane.showMessageDialog(null, "Estudante nao encontrado", "Busca por Nome,Sexo,Classe", JOptionPane.INFORMATION_MESSAGE);
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e, "Base de Dados", JOptionPane.ERROR_MESSAGE);
        } finally {
            try {
                if (this.conexao != null) this.conexao.close();
                if (this.stm != null) this.stm.close();
            } catch (SQLException er) {
                JOptionPane.showMessageDialog(null, er, "Base de dados", JOptionPane.ERROR_MESSAGE);
            }
        }
        return estudantes;
    }
    
    
    public List<ModeloEstudante> getAllStudent(String sexo, int classe) {
        List<ModeloEstudante> estudantes = new ArrayList<>();
        if (sexo.equals("MF")) {
            sql = "SELECT * FROM estudantes WHERE sexo=? AND sexo=? AND classe=? ORDER BY nome";
        } else {
            sql = "SELECT * FROM estudantes WHERE sexo=? AND classe=? ORDER BY nome";
        }
        try {
            this.conexao = FabricaConexao.criarConexao();
            this.stmt = this.conexao.prepareStatement(sql);
            
            if (sexo.equals("MF")) {
                this.stmt.setString(1, "M");
                this.stmt.setString(2, "F");
                this.stmt.setInt(3, classe);
            } else {
                this.stmt.setString(1, sexo);
                this.stmt.setInt(2, classe);
            }
            
            rs = this.stmt.executeQuery();
            
            while (rs.next()) {
                ModeloEstudante aluno = new ModeloEstudante();
                
                aluno.setId(rs.getInt("id"));
                aluno.setNome(rs.getString("nome"));
                aluno.setSexo(rs.getString("sexo"));
                aluno.setClasse(rs.getInt("classe"));
                aluno.setMensalidade(rs.getDouble("mensalidade"));
                aluno.setDataInicio(rs.getString("data_inicio"));
                aluno.setEncarregado(rs.getString("encarregado"));
                aluno.setContacto1(rs.getInt("contacto1"));
                aluno.setContacto2(rs.getInt("contacto2"));
                
                estudantes.add(aluno);
            }
                //JOptionPane.showMessageDialog(null, "Estudante nao encontrado", "Busca por Nome,Sexo,Classe", JOptionPane.INFORMATION_MESSAGE);
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e, "Base de Dados", JOptionPane.ERROR_MESSAGE);
        } finally {
            try {
                if (this.conexao != null) this.conexao.close();
                if (this.stmt != null) this.stmt.close();
            } catch (SQLException er) {
                JOptionPane.showMessageDialog(null, er, "Base de dados", JOptionPane.ERROR_MESSAGE);
            }
        }
        return estudantes;
    }
}
