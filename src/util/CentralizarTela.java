package util;

import javax.swing.JInternalFrame;
import javax.swing.JDesktopPane;
/**
 *
 * @author Julius Rapha
 */
public class CentralizarTela {
    
    // --Abrir o formulario centralizado na tela
    
    public void abrirFormulario(JInternalFrame janela, JDesktopPane desktop) {
        int lDesk = desktop.getWidth();
        int aDesk = desktop.getHeight();
        int lIFrame = janela.getWidth();
        int aIFrame = janela.getHeight();
        
        janela.setLocation(lDesk / 2 - lIFrame / 2, aDesk / 2 - aIFrame / 2);
        desktop.add(janela);
        janela.setVisible(true);
    }
}