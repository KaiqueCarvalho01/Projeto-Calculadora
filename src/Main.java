import javax.swing.SwingUtilities;

/**
 * Ponto de Inicialização da Aplicação.
 * Garante que a GUI seja construída na Thread de Despacho de Eventos (EDT) do Swing.
 */
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // Instancia e torna visível a interface do usuário.
            CalculadoraGUI interfaceCalculadora = new CalculadoraGUI();
            interfaceCalculadora.setVisible(true);
        });
    }
}