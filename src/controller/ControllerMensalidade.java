
package controller;

import dao.MensalidadeDao;
import java.util.List;
import models.ModeloMensalidade;
/**
 * @author Julius Rapha
 */
public class ControllerMensalidade {
    
    
    public void salvarPagamento(ModeloMensalidade m, int idEstudante) {
        MensalidadeDao admin = new MensalidadeDao();
        admin.gravarMensalidade(m,idEstudante);
    }
    
    public void atualizarMensalidade(ModeloMensalidade m, int id) {
        MensalidadeDao admin = new MensalidadeDao();
        admin.atualizarMensalidade(m, id);
    }
    
    public List<ModeloMensalidade> buscarMensalidade(String mes, int anoLectivo) {
        MensalidadeDao admin = new MensalidadeDao();
        return admin.buscarMensalidade(mes, anoLectivo);
    }
    /*
    public List<ModeloMensalidade> buscarMensalidade(String mes, boolean mesPago) {
        MensalidadeDao admin = new MensalidadeDao();
        return admin.buscarMensalidade(mes, mesPago);
    }
    */
    
    public void deletarMensalidade(int id) {
        MensalidadeDao admin = new MensalidadeDao();
        admin.deletarMensalidade(id);
    }
}
