
package controller;

import java.util.ArrayList;
import models.ModeloEstudante;
import java.util.List;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import util.FabricaConexao;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import dao.EstudanteDao;
/**
 *
 * @author Julius Rapha
 */
public class ControllerEstudante {
    private Connection conectar;
    private PreparedStatement stmt;
    private String sql;
    private ResultSet rs;
    
    
    public void salvarAluno(ModeloEstudante estudante) {
        if(this.validarAluno(estudante)) {
            EstudanteDao admin = new EstudanteDao();
            admin.gravarAluno(estudante);
        } else {
            JOptionPane.showMessageDialog(null, "Esse aluno ja existe", "Gravacao do Estudante", JOptionPane.WARNING_MESSAGE);
        }
    }
    
    public void atualizarAluno(ModeloEstudante estudante, int id) {
        if(this.validarAluno(estudante)) {
            EstudanteDao admin = new EstudanteDao();
            admin.editarAluno(estudante, id);
        } else {
            JOptionPane.showMessageDialog(null, "Ja existe um aluno com mesmo dados", "Gravacao do Estudante", JOptionPane.WARNING_MESSAGE);
        }
    }
    
    public void deletarAluno(int id) {
        EstudanteDao admin = new EstudanteDao();
        admin.deletarAluno(id);
    }
    
    public List<ModeloEstudante> buscarAluno(String nome) {
        EstudanteDao admin = new EstudanteDao();
        List<ModeloEstudante> alunos = admin.buscarAluno(nome);
        return alunos;
    }
    
    public List<ModeloEstudante> buscarAluno(int classe) {
        EstudanteDao admin = new EstudanteDao();
        List<ModeloEstudante> alunos = admin.buscarAluno(classe);
        return alunos;
    }
    
    public List<ModeloEstudante> buscarAluno(char sexo) {
        EstudanteDao admin = new EstudanteDao();
        List<ModeloEstudante> alunos = admin.buscarAluno(sexo);
        return alunos;
    }
    
    public List<ModeloEstudante> buscarAluno(int classe, char sexo) {
        EstudanteDao admin = new EstudanteDao();
        List<ModeloEstudante> alunos = admin.buscarAluno(classe, sexo);
        return alunos;
    }
    
    public List<ModeloEstudante> buscarAluno(String nome, int classe) {
        EstudanteDao admin = new EstudanteDao();
        List<ModeloEstudante> alunos = admin.buscarAluno(nome, classe);
        return alunos;
    }
    
    public ModeloEstudante buscarAluno(String nome, String sexo, int classe) {
        EstudanteDao admin = new EstudanteDao();
        ModeloEstudante aluno = admin.buscarAluno(nome, classe, sexo);
        return aluno;
    }
    
    
    //=====================| PARA ALUNOS QUE FAZEM CURSO |======================/
    public void salvarAlunoCurso(ModeloEstudante estudante) {
        if(this.validarAlunoCurso(estudante)) {
            EstudanteDao admin = new EstudanteDao();
            admin.gravarAlunoCurso(estudante);
        } else {
            JOptionPane.showMessageDialog(null, "Esse aluno ja existe", "Gravacao do Estudante", JOptionPane.WARNING_MESSAGE);
        }
    }
    
    public void atualizarAlunoCurso(ModeloEstudante estudante, int id) {
        if(this.validarAlunoCurso(estudante)) {
            EstudanteDao admin = new EstudanteDao();
            admin.editarAlunoCurso(estudante, id);
        } else {
            JOptionPane.showMessageDialog(null, "Ja existe um aluno com mesmo dados", "Gravacao do Estudante", JOptionPane.WARNING_MESSAGE);
        }
    }
    
    public void deletarAlunoCurso(int id) {
        EstudanteDao admin = new EstudanteDao();
        admin.eliminarAlunoCurso(id);
    }
    
    public List<ModeloEstudante> buscaAlunoCurso(String nomeAluno) {
        EstudanteDao admin = new EstudanteDao();
        return admin.buscarAlunoCurso(nomeAluno);
    }
    
    public List<ModeloEstudante> buscarAlunoPorCurso(String curso) {
        EstudanteDao admin = new EstudanteDao();
        List<ModeloEstudante> alunos = admin.buscarAlunoPorCurso(curso);
        return alunos;
    }
    
    public List<ModeloEstudante> buscarAlunoCurso(String curso, int nivel) {
        EstudanteDao admin = new EstudanteDao();
        List<ModeloEstudante> alunos = admin.buscarAlunoCurso(curso, nivel);
        return alunos;
    }
    
    public List<ModeloEstudante> buscarAlunoCurso(char sexo, String curso) {
        EstudanteDao admin = new EstudanteDao();
        List<ModeloEstudante> alunos = admin.buscarAlunoCurso(sexo, curso);
        return alunos;
    }
    
    //====================| Validacoes |===============================
    private boolean validarAluno(ModeloEstudante es) {
        sql = "SELECT * FROM estudantes WHERE nome=? AND sexo=? AND classe=? AND mensalidade=? AND data_inicio=? AND encarregado=? AND contacto1=? AND contacto2=?";
        boolean validado = false;
        try {
            this.conectar = FabricaConexao.criarConexao();
            this.stmt = this.conectar.prepareStatement(sql);
            stmt.setString(1, es.getNome());
            stmt.setString(2, es.getSexo());
            stmt.setInt(3, es.getClasse());
            stmt.setDouble(4, es.getMensalidade());
            stmt.setString(5, es.getDataInicio());
            stmt.setString(6, es.getEncarregado());
            stmt.setInt(7, es.getContacto1());
            stmt.setInt(8, es.getContacto2());
            rs = stmt.executeQuery();
            
            validado = !rs.next();
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e, "Validacao Aluno", JOptionPane.ERROR_MESSAGE);
        } finally {
            try {
                if (this.conectar != null) this.conectar.close();
                if (this.stmt != null) this.stmt.close();
            } catch (SQLException err) {
                JOptionPane.showMessageDialog(null, err, "Fecho Conexao", JOptionPane.ERROR_MESSAGE);
            }
        }
        return validado;
    }
    
    private boolean validarAlunoCurso(ModeloEstudante es){
        sql = "SELECT * FROM estudantes WHERE nome=? AND sexo=? AND curso=? AND nivel=? AND mensalidade=? AND data_inicio=? AND encarregado=? AND contacto1=? AND contacto2=?";
        boolean validado = false;
        try {
            this.conectar = FabricaConexao.criarConexao();
            this.stmt = this.conectar.prepareStatement(sql);
            stmt.setString(1, es.getNome());
            stmt.setString(2, es.getSexo());
            stmt.setString(3, es.getCurso());
            stmt.setInt(4, es.getNivel());
            stmt.setDouble(5, es.getMensalidade());
            stmt.setString(6, es.getDataInicio());
            stmt.setString(7, es.getEncarregado());
            stmt.setInt(8, es.getContacto1());
            stmt.setInt(9, es.getContacto2());
            rs = stmt.executeQuery();
            
            validado = !rs.next();
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e, "Validacao Aluno", JOptionPane.ERROR_MESSAGE);
        } finally {
            try {
                if (this.conectar != null) this.conectar.close();
                if (this.stmt != null) this.stmt.close();
            } catch (SQLException err) {
                JOptionPane.showMessageDialog(null, err, "Fecho Conexao", JOptionPane.ERROR_MESSAGE);
            }
        }
        return validado;
    }
}
