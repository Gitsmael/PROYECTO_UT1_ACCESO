package vista;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class Vista extends JFrame {

    private static final long serialVersionUID = 1L;
    public JPanel contentPane; // público para que el controlador pueda acceder

    /**
     * Create the frame.
     */
    public Vista() {
        setTitle("Mi ventana"); // título de la ventana
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 450, 300);
        
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        
        // Aquí podrías agregar más componentes desde el controlador
    }
    
    /**
     * Opcional: main para probar la vista directamente
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                Vista frame = new Vista();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }
}
