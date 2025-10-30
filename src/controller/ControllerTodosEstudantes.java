
package controller;

import dao.TodosEstudantesDao;
import java.util.List;
import models.ModeloEstudante;
/**
 *
 * @author Julius Rapha
 */
public class ControllerTodosEstudantes {
    
    public List<ModeloEstudante> pegarTodoEstudantes() {
        TodosEstudantesDao all = new TodosEstudantesDao();
        return all.getAllStudent();
    }
    
    
    public List<ModeloEstudante> pegarTodoEstudantes(String sexo, int classe) {
        TodosEstudantesDao all = new TodosEstudantesDao();
        return all.getAllStudent(sexo, classe);
    }
    
}
