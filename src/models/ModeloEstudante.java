
package models;

/**
 *
 * @author Julius Rapha
 */
public class ModeloEstudante {
    private int id;
    private String nome;
    private String sexo;
    private int classe;
    private String curso;
    private int nivel;
    private double mensalidade;
    private String encarregado;
    private int contacto1;
    private int contacto2;
    private String dataInicio;

    public int getId() {
        return this.id;
    }
    
    public void setId(int i) {
        this.id = i;
    }
    
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public int getClasse() {
        return classe;
    }

    public void setClasse(int classe) {
        this.classe = classe;
    }

    public double getMensalidade() {
        return mensalidade;
    }

    public void setMensalidade(double mensalidade) {
        this.mensalidade = mensalidade;
    }

    public String getEncarregado() {
        return encarregado;
    }

    public void setEncarregado(String encarregado) {
        this.encarregado = encarregado;
    }

    public int getContacto1() {
        return contacto1;
    }

    public void setContacto1(int contacto1) {
        this.contacto1 = contacto1;
    }

    public int getContacto2() {
        return contacto2;
    }

    public void setContacto2(int contacto2) {
        this.contacto2 = contacto2;
    }

    public String getDataInicio() {
        return dataInicio;
    }

    public void setDataInicio(String dataInicio) {
        this.dataInicio = dataInicio;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public int getNivel() {
        return nivel;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }
    
    
}
