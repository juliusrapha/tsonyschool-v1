
package models;

/**
 * @author Julius Rapha
 */
public class ModeloContabilidade {
   
    private int quantiaPaga;
    private int quantiaDivida;
    private int quantiaTotal;

    
    public int getQuantiaPaga() {
        return quantiaPaga;
    }

    public void setQuantiaPaga(int quantiaPaga) {
        this.quantiaPaga = quantiaPaga;
    }

    public int getQuantiaDivida() {
        return quantiaDivida;
    }

    public void setQuantiaDivida(int quantiaDivida) {
        this.quantiaDivida = quantiaDivida;
    }

    public int getQuantiaTotal() {
        return quantiaTotal;
    }

    public void setQuantiaTotal(int quantiaTotal) {
        this.quantiaTotal = quantiaTotal;
    }
    
    public double getPorcentoPaga() {
        double x = Math.floor((this.getQuantiaPaga() * 100) / this.getQuantiaTotal());
        return x;
    }
    
    public double getPorcentoDivida() {
        double y = getPorcentoTotal() - getPorcentoPaga();
        return y;
    }
    
    public double getPorcentoTotal() {
        double z = 100;
        return z;
    }
    
}
