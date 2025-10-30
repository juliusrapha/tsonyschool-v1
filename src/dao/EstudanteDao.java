/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dao;

import interfaces.InterfaceEstudanteDao;
import java.util.List;
import models.ModeloEstudante;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import util.FabricaConexao;
/**
 *
 * @author Julius Rapha
 */
public class EstudanteDao implements InterfaceEstudanteDao {
    
    private String sql;
    private Connection conexao = null;
    private PreparedStatement stmt = null;
    private Statement stm = null;
    private ResultSet rs = null;
    
    
    @Override
    public void gravarAluno(ModeloEstudante estudante) {
        sql = "INSERT INTO estudantes (nome,sexo,classe,mensalidade,data_inicio,encarregado,contacto1,contacto2) "
                + "VALUES (?,?,?,?,?,?,?,?)";
        try {
            this.conexao = FabricaConexao.criarConexao();
            this.stmt = this.conexao.prepareStatement(sql);
            this.stmt.setString(1, estudante.getNome());
            this.stmt.setString(2, estudante.getSexo());
            this.stmt.setInt(3, estudante.getClasse());
            this.stmt.setDouble(4, estudante.getMensalidade());
            this.stmt.setString(5, estudante.getDataInicio());
            this.stmt.setString(6, estudante.getEncarregado());
            this.stmt.setInt(7, estudante.getContacto1());
            this.stmt.setInt(8, estudante.getContacto2());
            this.stmt.execute();
            JOptionPane.showMessageDialog(null, "Aluno Registrado!!!", "Gravar Aluno", JOptionPane.INFORMATION_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e, "Gravar Aluno", JOptionPane.ERROR_MESSAGE);
        } finally {
            try {
                if (this.conexao != null) this.conexao.close();
                if (this.stmt != null) this.stmt.close();
            } catch (SQLException er) {
                JOptionPane.showMessageDialog(null, er, "Gravar Aluno - Fecho Conexao", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    @Override
    public void editarAluno(ModeloEstudante estudante, int id) {
        sql = "UPDATE estudantes SET nome=?, sexo=? ,classe=?, mensalidade=?, data_inicio=?, encarregado=?, contacto1=?, contacto2=? "
                + "WHERE id=?";
        try {
            this.conexao = FabricaConexao.criarConexao();
            this.stmt = this.conexao.prepareStatement(sql);
            this.stmt.setString(1, estudante.getNome());
            this.stmt.setString(2, estudante.getSexo());
            this.stmt.setInt(3, estudante.getClasse());
            this.stmt.setDouble(4, estudante.getMensalidade());
            this.stmt.setString(5, estudante.getDataInicio());
            this.stmt.setString(6, estudante.getEncarregado());
            this.stmt.setInt(7, estudante.getContacto1());
            this.stmt.setInt(8, estudante.getContacto2());
            this.stmt.setInt(9, id);
            this.stmt.execute();
            JOptionPane.showMessageDialog(null, "Dados Atualizados!!!", "Atualizacao de Dados", JOptionPane.INFORMATION_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e, "Atualizacao de Dados", JOptionPane.ERROR_MESSAGE);
        } finally {
            try {
                if (this.conexao != null) this.conexao.close();
                if (this.stmt != null) this.stmt.close();
            } catch (SQLException er) {
                JOptionPane.showMessageDialog(null, er, "Editar Aluno - Fecho Conexao", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    @Override
    public void deletarAluno(int id) {
        sql = "DELETE FROM estudantes WHERE id=?";
        try {
            this.conexao = FabricaConexao.criarConexao();
            this.stmt = this.conexao.prepareStatement(sql);
            this.stmt.setInt(1, id);
            this.stmt.execute();
            JOptionPane.showMessageDialog(null, "Registro Apagado", "Apagar Dados Alunos", JOptionPane.INFORMATION_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e, "Apagar Dados Alunos", JOptionPane.ERROR_MESSAGE);
        } finally {
            try {
                if (this.conexao != null) this.conexao.close();
                if (this.stmt != null) this.stmt.close();
            } catch (SQLException er) {
                JOptionPane.showMessageDialog(null, er, "Apagar Aluno - Fecho Conexao", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    @Override
    public List<ModeloEstudante> buscarAluno(String nome) {
        List<ModeloEstudante> estudantes = new ArrayList<>();
        
        sql = "SELECT * FROM estudantes WHERE nome LIKE '%"+nome+"%'";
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
                aluno.setMensalidade(rs.getDouble("mensalidade"));
                aluno.setDataInicio(rs.getString("data_inicio"));
                aluno.setEncarregado(rs.getString("encarregado"));
                aluno.setContacto1(rs.getInt("contacto1"));
                aluno.setContacto2(rs.getInt("contacto2"));
                
                estudantes.add(aluno);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e, "Busca por Nome", JOptionPane.ERROR_MESSAGE);
        } finally {
            try {
                if (this.conexao != null) this.conexao.close();
                if (this.stm != null) this.stm.close();
            } catch (SQLException er) {
                JOptionPane.showMessageDialog(null, er, "Busca por Nome - Fecho Conexao", JOptionPane.ERROR_MESSAGE);
            }
        }
        return estudantes;
    }

    @Override
    public List<ModeloEstudante> buscarAluno(int classe) {
        List<ModeloEstudante> estudantes = new ArrayList<>();
        
        sql = "SELECT * FROM estudantes WHERE classe=?";
        try {
            this.conexao = FabricaConexao.criarConexao();
            this.stmt = this.conexao.prepareStatement(sql);
            this.stmt.setInt(1, classe);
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
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e, "Busca por Classe", JOptionPane.ERROR_MESSAGE);
        } finally {
            try {
                if (this.conexao != null) this.conexao.close();
                if (this.stmt != null) this.stmt.close();
            } catch (SQLException er) {
                JOptionPane.showMessageDialog(null, er, "Busca por Classe - Fecho Conexao", JOptionPane.ERROR_MESSAGE);
            }
        }
        return estudantes;
    }

    @Override
    public List<ModeloEstudante> buscarAluno(char sexo) {
        List<ModeloEstudante> estudantes = new ArrayList<>();
        String genero = ""+sexo+"";
        
        sql = "SELECT * FROM estudantes WHERE sexo=?";
        try {
            this.conexao = FabricaConexao.criarConexao();
            this.stmt = this.conexao.prepareStatement(sql);
            this.stmt.setString(1, genero);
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
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e, "Busca por Classe", JOptionPane.ERROR_MESSAGE);
        } finally {
            try {
                if (this.conexao != null) this.conexao.close();
                if (this.stmt != null) this.stmt.close();
            } catch (SQLException er) {
                JOptionPane.showMessageDialog(null, er, "Busca por Classe - Fecho Conexao", JOptionPane.ERROR_MESSAGE);
            }
        }
        return estudantes;
    }

    @Override
    public List<ModeloEstudante> buscarAluno(int classe, char sexo) {
        List<ModeloEstudante> estudantes = new ArrayList<>();
        String genero = ""+sexo+"";
        
        sql = "SELECT * FROM estudantes WHERE classe=? AND sexo=? ";
        try {
            this.conexao = FabricaConexao.criarConexao();
            this.stmt = this.conexao.prepareStatement(sql);
            this.stmt.setInt(1, classe);
            this.stmt.setString(2, genero);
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
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e, "Busca por Nome e Sexo", JOptionPane.ERROR_MESSAGE);
        } finally {
            try {
                if (this.conexao != null) this.conexao.close();
                if (this.stmt != null) this.stmt.close();
            } catch (SQLException er) {
                JOptionPane.showMessageDialog(null, er, "Busca por Nome & Sexo", JOptionPane.ERROR_MESSAGE);
            }
        }
        return estudantes;
    }

    @Override
    public List<ModeloEstudante> buscarAluno(String nome, int classe) {
        List<ModeloEstudante> estudantes = new ArrayList<>();
        
        sql = "SELECT * FROM estudantes WHERE nome LIKE '%"+nome+"%' AND classe='"+classe+"'";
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
                aluno.setMensalidade(rs.getDouble("mensalidade"));
                aluno.setDataInicio(rs.getString("data_inicio"));
                aluno.setEncarregado(rs.getString("encarregado"));
                aluno.setContacto1(rs.getInt("contacto1"));
                aluno.setContacto2(rs.getInt("contacto2"));
                
                estudantes.add(aluno);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e, "Busca por Nome,classe", JOptionPane.ERROR_MESSAGE);
        } finally {
            try {
                if (this.conexao != null) this.conexao.close();
                if (this.stm != null) this.stm.close();
            } catch (SQLException er) {
                JOptionPane.showMessageDialog(null, er, "Busca por Nome,classe", JOptionPane.ERROR_MESSAGE);
            }
        }
        return estudantes;
    }

    @Override
    public ModeloEstudante buscarAluno(String nome, int classe, String sexo) {
        ModeloEstudante aluno = new ModeloEstudante();
        sql = "SELECT * FROM estudantes WHERE nome='"+nome+"' AND classe='"+classe+"' AND sexo='"+sexo+"'";
        try {
            this.conexao = FabricaConexao.criarConexao();
            this.stm = this.conexao.createStatement();
            rs = this.stm.executeQuery(sql);
            
            if (rs.next()) {
                aluno.setId(rs.getInt("id"));
                aluno.setNome(rs.getString("nome"));
                aluno.setSexo(rs.getString("sexo"));
                aluno.setClasse(rs.getInt("classe"));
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

    
    
    //===========================| Para Estudante Que fazem cursos |=======================/
    
    @Override
    public void gravarAlunoCurso(ModeloEstudante estudante) {
        sql = "INSERT INTO estudantes (nome,sexo,curso,nivel,mensalidade,data_inicio,encarregado,contacto1,contacto2) "
                + "VALUES (?,?,?,?,?,?,?,?,?)";
        try {
            this.conexao = FabricaConexao.criarConexao();
            this.stmt = this.conexao.prepareStatement(sql);
            this.stmt.setString(1, estudante.getNome());
            this.stmt.setString(2, estudante.getSexo());
            this.stmt.setString(3, estudante.getCurso());
            this.stmt.setInt(4, estudante.getNivel());
            this.stmt.setDouble(5, estudante.getMensalidade());
            this.stmt.setString(6, estudante.getDataInicio());
            this.stmt.setString(7, estudante.getEncarregado());
            this.stmt.setInt(8, estudante.getContacto1());
            this.stmt.setInt(9, estudante.getContacto2());
            this.stmt.execute();
            JOptionPane.showMessageDialog(null, "Aluno Registrado!!!", "Gravar Aluno", JOptionPane.INFORMATION_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e, "Gravar Aluno", JOptionPane.ERROR_MESSAGE);
        } finally {
            try {
                if (this.conexao != null) this.conexao.close();
                if (this.stmt != null) this.stmt.close();
            } catch (SQLException er) {
                JOptionPane.showMessageDialog(null, er, "Gravar Aluno - Fecho Conexao", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    @Override
    public void editarAlunoCurso(ModeloEstudante estudante, int id) {
        sql = "UPDATE estudantes SET nome=?, sexo=? ,curso=?, nivel=?, mensalidade=?, data_inicio=?, encarregado=?, contacto1=?, contacto2=? "
                + "WHERE id=?";
        try {
            this.conexao = FabricaConexao.criarConexao();
            this.stmt = this.conexao.prepareStatement(sql);
            this.stmt.setString(1, estudante.getNome());
            this.stmt.setString(2, estudante.getSexo());
            this.stmt.setString(3, estudante.getCurso());
            this.stmt.setInt(4, estudante.getNivel());
            this.stmt.setDouble(5, estudante.getMensalidade());
            this.stmt.setString(6, estudante.getDataInicio());
            this.stmt.setString(7, estudante.getEncarregado());
            this.stmt.setInt(8, estudante.getContacto1());
            this.stmt.setInt(9, estudante.getContacto2());
            this.stmt.setInt(10, id);
            this.stmt.execute();
            JOptionPane.showMessageDialog(null, "Dados Atualizados!!!", "Atualizacao de Dados", JOptionPane.INFORMATION_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e, "Atualizacao de Dados", JOptionPane.ERROR_MESSAGE);
        } finally {
            try {
                if (this.conexao != null) this.conexao.close();
                if (this.stmt != null) this.stmt.close();
            } catch (SQLException er) {
                JOptionPane.showMessageDialog(null, er, "Editar Aluno - Fecho Conexao", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    @Override
    public void eliminarAlunoCurso(int id) {
        sql = "DELETE FROM estudantes WHERE id=?";
        try {
            this.conexao = FabricaConexao.criarConexao();
            this.stmt = this.conexao.prepareStatement(sql);
            this.stmt.setInt(1, id);
            this.stmt.execute();
            JOptionPane.showMessageDialog(null, "Registro Apagado", "Apagar Dados Alunos", JOptionPane.INFORMATION_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e, "Apagar Dados Alunos", JOptionPane.ERROR_MESSAGE);
        } finally {
            try {
                if (this.conexao != null) this.conexao.close();
                if (this.stmt != null) this.stmt.close();
            } catch (SQLException er) {
                JOptionPane.showMessageDialog(null, er, "Apagar Aluno - Fecho Conexao", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    @Override
    public List<ModeloEstudante> buscarAlunoCurso(String nomeAluno) {
        List<ModeloEstudante> estudantes = new ArrayList<>();
        
        sql = "SELECT * FROM estudantes WHERE nome LIKE '%"+nomeAluno+"%' AND curso LIKE '%n%'";
        try {
            this.conexao = FabricaConexao.criarConexao();
            this.stm = this.conexao.createStatement();
            rs = this.stm.executeQuery(sql);
            
            while (rs.next()) {
                ModeloEstudante aluno = new ModeloEstudante();
                
                aluno.setId(rs.getInt("id"));
                aluno.setNome(rs.getString("nome"));
                aluno.setSexo(rs.getString("sexo"));
                aluno.setCurso(rs.getString("curso"));
                aluno.setNivel(rs.getInt("nivel"));
                aluno.setMensalidade(rs.getDouble("mensalidade"));
                aluno.setDataInicio(rs.getString("data_inicio"));
                aluno.setEncarregado(rs.getString("encarregado"));
                aluno.setContacto1(rs.getInt("contacto1"));
                aluno.setContacto2(rs.getInt("contacto2"));
                
                estudantes.add(aluno);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e, "Busca por Nome", JOptionPane.ERROR_MESSAGE);
        } finally {
            try {
                if (this.conexao != null) this.conexao.close();
                if (this.stm != null) this.stm.close();
            } catch (SQLException er) {
                JOptionPane.showMessageDialog(null, er, "Busca por Nome - Fecho Conexao", JOptionPane.ERROR_MESSAGE);
            }
        }
        return estudantes;
    }

    @Override
    public List<ModeloEstudante> buscarAlunoPorCurso(String curso) {
        List<ModeloEstudante> estudantes = new ArrayList<>();
        
        sql = "SELECT * FROM estudantes WHERE curso=?";
        try {
            this.conexao = FabricaConexao.criarConexao();
            this.stmt = this.conexao.prepareStatement(sql);
            this.stmt.setString(1, curso);
            rs = this.stmt.executeQuery();
            
            while (rs.next()) {
                ModeloEstudante aluno = new ModeloEstudante();
                
                aluno.setId(rs.getInt("id"));
                aluno.setNome(rs.getString("nome"));
                aluno.setSexo(rs.getString("sexo"));
                aluno.setCurso(rs.getString("curso"));
                aluno.setNivel(rs.getInt("nivel"));
                aluno.setMensalidade(rs.getDouble("mensalidade"));
                aluno.setDataInicio(rs.getString("data_inicio"));
                aluno.setEncarregado(rs.getString("encarregado"));
                aluno.setContacto1(rs.getInt("contacto1"));
                aluno.setContacto2(rs.getInt("contacto2"));
                
                estudantes.add(aluno);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e, "Busca por Nivel", JOptionPane.ERROR_MESSAGE);
        } finally {
            try {
                if (this.conexao != null) this.conexao.close();
                if (this.stm != null) this.stm.close();
            } catch (SQLException er) {
                JOptionPane.showMessageDialog(null, er, "Busca por Nivel - Fecho Conexao", JOptionPane.ERROR_MESSAGE);
            }
        }
        return estudantes;
    }

    @Override
    public List<ModeloEstudante> buscarAlunoCurso(String curso, int nivel) {
        List<ModeloEstudante> estudantes = new ArrayList<>();
        
        sql = "SELECT * FROM estudantes WHERE curso=? AND nivel=?";
        try {
            this.conexao = FabricaConexao.criarConexao();
            this.stmt = this.conexao.prepareStatement(sql);
            this.stmt.setString(1, curso);
            this.stmt.setInt(2, nivel);
            rs = this.stmt.executeQuery();
            
            while (rs.next()) {
                ModeloEstudante aluno = new ModeloEstudante();
                
                aluno.setId(rs.getInt("id"));
                aluno.setNome(rs.getString("nome"));
                aluno.setSexo(rs.getString("sexo"));
                aluno.setCurso(rs.getString("curso"));
                aluno.setNivel(rs.getInt("nivel"));
                aluno.setMensalidade(rs.getDouble("mensalidade"));
                aluno.setDataInicio(rs.getString("data_inicio"));
                aluno.setEncarregado(rs.getString("encarregado"));
                aluno.setContacto1(rs.getInt("contacto1"));
                aluno.setContacto2(rs.getInt("contacto2"));
                
                estudantes.add(aluno);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e, "Busca por Cusro e Nivel", JOptionPane.ERROR_MESSAGE);
        } finally {
            try {
                if (this.conexao != null) this.conexao.close();
                if (this.stm != null) this.stm.close();
            } catch (SQLException er) {
                JOptionPane.showMessageDialog(null, er, "Busca por Curso e Nivel - Fecho Conexao", JOptionPane.ERROR_MESSAGE);
            }
        }
        return estudantes;
    }

    @Override
    public List<ModeloEstudante> buscarAlunoCurso(char sexo, String curso) {
        List<ModeloEstudante> estudantes = new ArrayList<>();
        String genero = ""+sexo+"";
        
        sql = "SELECT * FROM estudantes WHERE sexo=? AND curso=?";
        try {
            this.conexao = FabricaConexao.criarConexao();
            this.stmt = this.conexao.prepareStatement(sql);
            this.stmt.setString(1, genero);
            this.stmt.setString(2, curso);
            rs = this.stmt.executeQuery();
            
            while (rs.next()) {
                ModeloEstudante aluno = new ModeloEstudante();
                
                aluno.setId(rs.getInt("id"));
                aluno.setNome(rs.getString("nome"));
                aluno.setSexo(rs.getString("sexo"));
                aluno.setCurso(rs.getString("curso"));
                aluno.setNivel(rs.getInt("nivel"));
                aluno.setMensalidade(rs.getDouble("mensalidade"));
                aluno.setDataInicio(rs.getString("data_inicio"));
                aluno.setEncarregado(rs.getString("encarregado"));
                aluno.setContacto1(rs.getInt("contacto1"));
                aluno.setContacto2(rs.getInt("contacto2"));
                
                estudantes.add(aluno);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e, "Busca por Cusro e Nivel", JOptionPane.ERROR_MESSAGE);
        } finally {
            try {
                if (this.conexao != null) this.conexao.close();
                if (this.stm != null) this.stm.close();
            } catch (SQLException er) {
                JOptionPane.showMessageDialog(null, er, "Busca por Curso e Nivel - Fecho Conexao", JOptionPane.ERROR_MESSAGE);
            }
        }
        return estudantes;
    }
    
}
