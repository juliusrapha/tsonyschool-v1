
package controller;

import java.util.List;
import dao.RelatorioMensalidadeDao;
import models.ModeloMensalidade;
/**
 * @author Julius Rapha
 */
public class ControllerRelatorioMensalidade {
    
    public List<ModeloMensalidade> todasMensalidades(String mes, int anoLectivo) {
        RelatorioMensalidadeDao report = new RelatorioMensalidadeDao();
        return report.getAllMonths(mes, anoLectivo);
    }
    
    public List<ModeloMensalidade> todasMensalidades(int anoLectivo) {
        RelatorioMensalidadeDao report = new RelatorioMensalidadeDao();
        return report.getAllMonths(anoLectivo);
    } 
}
