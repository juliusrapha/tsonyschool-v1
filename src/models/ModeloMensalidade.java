
package models;

/**
 *
 * @author Julius Rapha
 */
public class ModeloMensalidade {
    private int id;
    private String alunoNome;
    private int alunoId;
    private double valor;
    private String dataPagamento;
    private String ordenante;
    private String mesPago;
    private int anolectivo;
    private int Alunoclasse;

    public int getId() {
        return this.id;
    }
    
    public void setId(int i) {
        this.id = i;
    }
    
    public int getAlunoId() {
        return this.alunoId;
    }

    public void setAlunoId(int id) {
        this.alunoId = id;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public String getDataPagamento() {
        return dataPagamento;
    }

    public void setDataPagamento(String dataPagamento) {
        this.dataPagamento = dataPagamento;
    }

    public String getOrdenante() {
        return ordenante;
    }

    public void setOrdenante(String ordenante) {
        this.ordenante = ordenante;
    }
    
    public String getMesPago() {
        return this.mesPago;
    }   
    
    public void setMesPago(String mesPago) {
        this.mesPago = mesPago;
    }

    public int getAnolectivo() {
        return anolectivo;
    }

    public void setAnolectivo(int anolectivo) {
        this.anolectivo = anolectivo;
    }

    public String getAlunoNome() {
        return alunoNome;
    }

    public void setAlunoNome(String alunoNome) {
        this.alunoNome = alunoNome;
    }

    public int getAlunoclasse() {
        return Alunoclasse;
    }

    public void setAlunoclasse(int Alunoclasse) {
        this.Alunoclasse = Alunoclasse;
    }
    
    

}
