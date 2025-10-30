/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package interfaces;

import java.util.List;
import models.ModeloEstudante;

/**
 *
 * @author Julius Rapha
 */
public interface InterfaceEstudanteDao {
    public abstract void gravarAluno(ModeloEstudante estudante);
    public abstract void editarAluno(ModeloEstudante estudante, int id);
    public abstract void deletarAluno(int id);
    public abstract List<ModeloEstudante> buscarAluno(String nome);
    public abstract List<ModeloEstudante> buscarAluno(int classe);
    public abstract List<ModeloEstudante> buscarAluno(char sexo);
    public abstract List<ModeloEstudante> buscarAluno(int classe, char sexo);
    public abstract List<ModeloEstudante> buscarAluno(String nome, int classe);
    public abstract ModeloEstudante buscarAluno(String nome, int classe, String sexo);
    
    public abstract void gravarAlunoCurso(ModeloEstudante estudante);
    public abstract void editarAlunoCurso(ModeloEstudante estudante, int id);
    public abstract void eliminarAlunoCurso(int id);
    public abstract List<ModeloEstudante> buscarAlunoCurso(String nomeAluno);
    public abstract List<ModeloEstudante> buscarAlunoPorCurso(String curso);
    public abstract List<ModeloEstudante> buscarAlunoCurso(String curso, int nivel);
    public abstract List<ModeloEstudante> buscarAlunoCurso(char sexo, String curso);
}
