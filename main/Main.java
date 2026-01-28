import javax.swing.SwingUtilities;
import controller.AutorManager;
import controller.BibliotecaManager;
import view.BibliotecaGUI;

/**
 * Classe principal para executar o sistema de biblioteca.
 */
public class Main {
    public static void main(String[] args) {
        // Executa a interface gráfica no Event Dispatch Thread
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                // Criar os gerenciadores
                AutorManager autorManager = new AutorManager();
                BibliotecaManager bibliotecaManager = new BibliotecaManager();
                
                // Criar e exibir a janela principal
                BibliotecaGUI bibliotecaGUI = new BibliotecaGUI(autorManager, bibliotecaManager);
                bibliotecaGUI.setVisible(true);
            }
        });
    }
}
