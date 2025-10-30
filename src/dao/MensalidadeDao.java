/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dao;

import interfaces.InterfaceMensalidadeDao;
import java.util.List;
import models.ModeloMensalidade;
import java.sql.Statement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import util.FabricaConexao;
import util.DataDoSistema;
/**
 *
 * @author Julius Rapha
 */
public class MensalidadeDao implements InterfaceMensalidadeDao {

    private Connection conexao = null;
    private PreparedStatement stmt = null;
    private Statement stm = null;
    private ResultSet rs = null;
    private String sql;
   
    
    @Override
    public void gravarMensalidade(ModeloMensalidade m, int idEstudante) {
        sql = "INSERT INTO mensalidades (mesPago, montante, dataPagamento, anoLectivo, idEstudante)"
                + "VALUES (?,?,?,?,?)";
        try {
            this.conexao = FabricaConexao.criarConexao();
            this.stmt = this.conexao.prepareStatement(sql);
            this.stmt.setString(1, m.getMesPago());
            this.stmt.setDouble(2, m.getValor());
            this.stmt.setString(3, m.getDataPagamento());
            this.stmt.setInt(4, m.getAnolectivo());
            this.stmt.setInt(5, m.getAlunoId());
            
            this.stmt.execute();
            JOptionPane.showMessageDialog(null, "Registro Gravado", "Gravacao Pagamento", JOptionPane.INFORMATION_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e, "Gravacao Pagamento", JOptionPane.ERROR_MESSAGE);
        } finally {
            try {
                if (this.conexao != null) this.conexao.close();
                if (this.stmt != null) this.stmt.close();
            } catch (SQLException er) {
                JOptionPane.showMessageDialog(null, er, "Gravacao Pagamento", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    @Override
    public void atualizarMensalidade(ModeloMensalidade m, int idMensalidade) {
        sql = "UPDATE mensalidades SET mesPago=?, montante=?, dataPamento=?, anoLectivo=?, idEstudante=?) WHERE id=?";
        try {
            this.conexao = FabricaConexao.criarConexao();
            this.stmt = this.conexao.prepareStatement(sql);
            this.stmt.setString(1, m.getMesPago());
            this.stmt.setDouble(2, m.getValor());
            this.stmt.setString(3, m.getDataPagamento());
            this.stmt.setInt(4, m.getAnolectivo());
            this.stmt.setInt(5, m.getAlunoId());
            this.stmt.setInt(6, idMensalidade);
            
            this.stmt.execute();
            JOptionPane.showMessageDialog(null, "Registro Atualizado", "Atualizacao Pagamento", JOptionPane.INFORMATION_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e, "Atualizacao Pagamento", JOptionPane.ERROR_MESSAGE);
        } finally {
            try {
                if (this.conexao != null) this.conexao.close();
                if (this.stmt != null) this.stmt.close();
            } catch (SQLException er) {
                JOptionPane.showMessageDialog(null, er, "Atualizacao Pagamento", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    @Override
    public List<ModeloMensalidade> buscarMensalidade(String mes, int anoLectivo) {
        List<ModeloMensalidade> meses = new ArrayList<>();
        
        sql = "SELECT e.nome, e.classe, m.idMensalidade, m.montante, m.mesPago, m.dataPagamento, m.anoLectivo " +
            "FROM estudantes AS e INNER JOIN mensalidades AS m " +
            "ON e.id = m.idEstudante WHERE m.mesPago =? AND m.anoLectivo=? " +
            "ORDER BY mesPago";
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
                if (this.stm != null) this.stm.close();
            } catch (SQLException er) {
                JOptionPane.showMessageDialog(null, er, "Busca de Mensalidade", JOptionPane.ERROR_MESSAGE);
            }
        }
        return meses;
    }
 
    @Override
    public void deletarMensalidade(int id) {
        sql = "DELETE FROM mensalidades WHERE idMensalidade=?";
        try {
            this.conexao = FabricaConexao.criarConexao();
            this.stmt = this.conexao.prepareStatement(sql);
            this.stmt.setInt(1, id);
            this.stmt.execute();
            JOptionPane.showMessageDialog(null, "Registro Apagado", "Remocao Pagamento", JOptionPane.INFORMATION_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e, "Remocao Pagamento", JOptionPane.ERROR_MESSAGE);
        } finally {
            try {
                if (this.conexao != null) this.conexao.close();
                if (this.stmt != null) this.stmt.close();
            } catch (SQLException er) {
                JOptionPane.showMessageDialog(null, er, "Atualizacao Pagamento", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
}
