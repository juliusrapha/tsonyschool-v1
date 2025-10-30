
package controller;

import java.util.List;
import models.ModeloEstudante;
import dao.InfoEstudanteDao;
import models.ModeloMensalidade;
/**
 * @author Julius Rapha
 */
public class ControlleInfoEstudante {
    
    public ModeloEstudante getSingleStudent(int id) {
        InfoEstudanteDao admin = new InfoEstudanteDao();
        return admin.getSingleStudent(id);
    }
    
    public List<ModeloMensalidade> getAllMonths(int estudanteId) {
        InfoEstudanteDao admin = new InfoEstudanteDao();
        return admin.getAllMonthlyFee(estudanteId);
    }
    
}
