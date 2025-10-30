
package interfaces;

import models.ModeloMensalidade;
import java.util.List;
/**
 *
 * @author Julius Rapha
 */
public interface InterfaceMensalidadeDao {
    public abstract void gravarMensalidade(ModeloMensalidade m, int idEstudante);
    public abstract void atualizarMensalidade(ModeloMensalidade m, int idMensalidade);
    public abstract List<ModeloMensalidade> buscarMensalidade(String mes, int anoLectivo);
    //public abstract List<ModeloMensalidade> buscarMensalidade(String mes, boolean mesPago);
    public abstract void deletarMensalidade(int id);
}
