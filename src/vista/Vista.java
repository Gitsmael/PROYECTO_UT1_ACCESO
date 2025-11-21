package vista;

import java.awt.CardLayout;
import java.awt.EventQueue;
import java.awt.Image;
import java.util.List;
import java.awt.Color;
import java.awt.Font;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import controlador.Controlador;
import controlador.LeerConfig;
import modelo.Ciudad;

import javax.swing.SwingConstants;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Vista extends JFrame {

    private static final long serialVersionUID = 1L;
    public JPanel contentPane;

    // Paneles
    public JPanel panelCards; // contenedor principal con CardLayout
    public JPanel panelMapa;
    public JPanel panelInformacion;

    // Constantes para CardLayout
    public final String PANEL_MAPA = "MAPA";
    public final String PANEL_INFO = "INFO";

    // Componentes panelMapa
    public JLabel lblimgIsrael;
    public JButton btnLod, btnTelAviv, btnHaifa, btnZefat, btnJerusalem, btnNazaret, btnTiberias, btnBeersheba, btnEilat;
    public JComboBox<String> comboBoxDias;

    // Componentes panelInformacion
    public JComboBox<String> comboBoxDiasInformacion;
    public JLabel lblInformacionFecha, lblInformacionTempMAX, lblInformacionTempMIN;
    public JLabel lblFecha, lblTempMAX, lblTempMIN;
    public JLabel lblAfula;
    public JButton btnAfula;
    public JLabel lblMizpeRamon;
    public JButton btnMizpeRamon;
    public JButton btnSalir;
    public JLabel lblNombreCiudad;
    public JLabel label;
    public JLabel lblTelAviv;
    public JLabel lblHaifa;
    public JLabel lblZefat;
    public JLabel lblJerusalem;
    public JLabel lblNazaret;
    public JLabel lblTiberia;
    public JLabel lblBeersheba;
    public JLabel lblEliat;
    private JLabel lblLod;
    public JLabel lblIconoInformacion;
    public JLabel lblFotoCiudad;

    /**
     * Constructor
     */
    public Vista() {
        setTitle("Mi ventana");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 837, 794);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        // -------------------------
        // Paneles
        // -------------------------

        // panelMapa
        panelMapa = new JPanel();
        panelMapa.setLayout(null);

        // panelInformacion
        panelInformacion = new JPanel();
        panelInformacion.setLayout(null);
        panelInformacion.setBackground(new Color(0, 128, 192));

        // -------------------------
        // Panel Cards con CardLayout
        // -------------------------
        panelCards = new JPanel();
        panelCards.setBounds(0, 0, 824, 774);
        panelCards.setLayout(new CardLayout());
        contentPane.add(panelCards);

        // Agregar paneles
        panelCards.add(panelMapa, PANEL_MAPA);
        panelCards.add(panelInformacion, PANEL_INFO);

        // -------------------------
        // Controles panelMapa
        // -------------------------
        comboBoxDias = new JComboBox<>();
        comboBoxDias.setBounds(10, 10, 184, 26);
        
        for (int i = 1; i <= 4; i++) {
            comboBoxDias.addItem("Día " + i);
        }
        
        btnMizpeRamon = new JButton("");
        btnMizpeRamon.setBounds(297, 500, 40, 35);
        panelMapa.add(btnMizpeRamon);
        
        lblMizpeRamon = new JLabel("MIZPE RAMON");
        lblMizpeRamon.setBackground(new Color(255, 255, 255));
        lblMizpeRamon.setHorizontalAlignment(SwingConstants.CENTER);
        lblMizpeRamon.setForeground(new Color(0, 0, 0));
        lblMizpeRamon.setFont(new Font("Arial", Font.BOLD, 18));
        lblMizpeRamon.setBounds(241, 538, 150, 31);
        panelMapa.add(lblMizpeRamon);
        
        btnAfula = new JButton("");
        btnAfula.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        	}
        });
        btnAfula.setBounds(427, 80, 40, 35);
        panelMapa.add(btnAfula);
        
        lblAfula = new JLabel("AFULA");
        lblAfula.setHorizontalAlignment(SwingConstants.CENTER);
        lblAfula.setForeground(new Color(0, 0, 0));
        lblAfula.setFont(new Font("Arial", Font.BOLD, 18));
        lblAfula.setBounds(373, 117, 150, 31);
        panelMapa.add(lblAfula);
        panelMapa.add(comboBoxDias);

        btnTelAviv = new JButton("");
        btnTelAviv.setBounds(279, 193, 40, 35);
        panelMapa.add(btnTelAviv);
        
        lblTelAviv = new JLabel("TEL AVIV");
        lblTelAviv.setHorizontalAlignment(SwingConstants.CENTER);
        lblTelAviv.setForeground(Color.BLACK);
        lblTelAviv.setFont(new Font("Arial", Font.BOLD, 18));
        lblTelAviv.setBackground(Color.WHITE);
        lblTelAviv.setBounds(223, 231, 150, 31);
        panelMapa.add(lblTelAviv);

        btnLod = new JButton("");
        btnLod.setBounds(258, 284, 40, 35);
        panelMapa.add(btnLod);
        
        lblLod = new JLabel("LOD");
        lblLod.setHorizontalAlignment(SwingConstants.CENTER);
        lblLod.setForeground(Color.BLACK);
        lblLod.setFont(new Font("Arial", Font.BOLD, 18));
        lblLod.setBackground(Color.WHITE);
        lblLod.setBounds(205, 329, 150, 31);
        panelMapa.add(lblLod);

        btnHaifa = new JButton("");
        btnHaifa.setBounds(511, 46, 40, 35);
        panelMapa.add(btnHaifa);
        
        lblHaifa = new JLabel("HAIFA");
        lblHaifa.setHorizontalAlignment(SwingConstants.CENTER);
        lblHaifa.setForeground(Color.BLACK);
        lblHaifa.setFont(new Font("Arial", Font.BOLD, 18));
        lblHaifa.setBackground(Color.WHITE);
        lblHaifa.setBounds(455, 80, 150, 31);
        panelMapa.add(lblHaifa);

        btnZefat = new JButton("");
        btnZefat.setBounds(319, 113, 40, 35);
        panelMapa.add(btnZefat);
        
        lblZefat = new JLabel("ZEFAT");
        lblZefat.setHorizontalAlignment(SwingConstants.CENTER);
        lblZefat.setForeground(Color.BLACK);
        lblZefat.setFont(new Font("Arial", Font.BOLD, 18));
        lblZefat.setBackground(Color.WHITE);
        lblZefat.setBounds(267, 152, 150, 31);
        panelMapa.add(lblZefat);

        btnJerusalem = new JButton("");
        btnJerusalem.setBounds(406, 284, 40, 35);
        panelMapa.add(btnJerusalem);
        
        lblJerusalem = new JLabel("JERUSALEM");
        lblJerusalem.setHorizontalAlignment(SwingConstants.CENTER);
        lblJerusalem.setForeground(Color.BLACK);
        lblJerusalem.setFont(new Font("Arial", Font.BOLD, 18));
        lblJerusalem.setBackground(Color.WHITE);
        lblJerusalem.setBounds(351, 325, 150, 31);
        panelMapa.add(lblJerusalem);

        btnNazaret = new JButton("");
        btnNazaret.setBounds(507, 121, 40, 35);
        panelMapa.add(btnNazaret);
        
        lblNazaret = new JLabel("NAZARET");
        lblNazaret.setHorizontalAlignment(SwingConstants.CENTER);
        lblNazaret.setForeground(Color.BLACK);
        lblNazaret.setFont(new Font("Arial", Font.BOLD, 18));
        lblNazaret.setBackground(Color.WHITE);
        lblNazaret.setBounds(455, 166, 150, 31);
        panelMapa.add(lblNazaret);

        btnTiberias = new JButton("");
        btnTiberias.setBounds(407, 152, 40, 35);
        panelMapa.add(btnTiberias);
        
        lblTiberia = new JLabel("TIBERIA");
        lblTiberia.setHorizontalAlignment(SwingConstants.CENTER);
        lblTiberia.setForeground(Color.BLACK);
        lblTiberia.setFont(new Font("Arial", Font.BOLD, 18));
        lblTiberia.setBackground(Color.WHITE);
        lblTiberia.setBounds(351, 197, 150, 31);
        panelMapa.add(lblTiberia);

        btnBeersheba = new JButton("");
        btnBeersheba.setBounds(241, 392, 40, 35);
        panelMapa.add(btnBeersheba);
        
        lblBeersheba = new JLabel("BEERSHEBA");
        lblBeersheba.setHorizontalAlignment(SwingConstants.CENTER);
        lblBeersheba.setForeground(Color.BLACK);
        lblBeersheba.setFont(new Font("Arial", Font.BOLD, 18));
        lblBeersheba.setBackground(Color.WHITE);
        lblBeersheba.setBounds(189, 437, 150, 31);
        panelMapa.add(lblBeersheba);

        btnEilat = new JButton("");
        btnEilat.setBounds(391, 450, 40, 35);
        panelMapa.add(btnEilat);
        
        lblEliat = new JLabel("ELIAT");
        lblEliat.setHorizontalAlignment(SwingConstants.CENTER);
        lblEliat.setForeground(Color.BLACK);
        lblEliat.setFont(new Font("Arial", Font.BOLD, 18));
        lblEliat.setBackground(Color.WHITE);
        lblEliat.setBounds(337, 495, 150, 31);
        panelMapa.add(lblEliat);

        lblimgIsrael = new JLabel("");
        lblimgIsrael.setBounds(-101, 0, 915, 834);
        panelMapa.add(lblimgIsrael);
        ImageIcon icon = new ImageIcon(getClass().getResource("/img/israel3.png"));
        Image img = icon.getImage().getScaledInstance(
                lblimgIsrael.getWidth(),
                lblimgIsrael.getHeight(),
                Image.SCALE_SMOOTH
        );
        lblimgIsrael.setIcon(new ImageIcon(img));
        
        label = new JLabel("New label");
        label.setBounds(0, 0, 45, 13);
        panelMapa.add(label);

        // -------------------------
        // Controles panelInformacion
        // -------------------------
        comboBoxDiasInformacion = new JComboBox<>();
        comboBoxDiasInformacion.setBounds(252, 25, 279, 31);
        for (int i = 1; i <= 4; i++) {
            comboBoxDiasInformacion.addItem("Día " + i);
        }
        panelInformacion.add(comboBoxDiasInformacion);

        lblInformacionFecha = new JLabel("Fecha:");
        lblInformacionFecha.setFont(new Font("Arial", Font.BOLD, 25));
        lblInformacionFecha.setForeground(new Color(0, 255, 51));
        lblInformacionFecha.setBounds(123, 100, 150, 31);
        lblInformacionFecha.setHorizontalAlignment(JLabel.CENTER);
        panelInformacion.add(lblInformacionFecha);

        lblInformacionTempMAX = new JLabel("Temperatura MAX:");
        lblInformacionTempMAX.setFont(new Font("Arial", Font.BOLD, 25));
        lblInformacionTempMAX.setForeground(Color.RED);
        lblInformacionTempMAX.setBounds(47, 226, 300, 85);
        lblInformacionTempMAX.setHorizontalAlignment(JLabel.CENTER);
        panelInformacion.add(lblInformacionTempMAX);

        lblInformacionTempMIN = new JLabel("Temperatura MIN:");
        lblInformacionTempMIN.setFont(new Font("Arial", Font.BOLD, 25));
        lblInformacionTempMIN.setForeground(new Color(102, 255, 255));
        lblInformacionTempMIN.setBounds(47, 424, 300, 85);
        lblInformacionTempMIN.setHorizontalAlignment(JLabel.CENTER);
        panelInformacion.add(lblInformacionTempMIN);

        Color colorValores = new Color(50, 50, 50);

        lblFecha = new JLabel(" ");
        lblFecha.setFont(new Font("Arial", Font.BOLD, 25));
        lblFecha.setForeground(colorValores);
        lblFecha.setBounds(47, 133, 300, 50);
        lblFecha.setHorizontalAlignment(JLabel.CENTER);
        panelInformacion.add(lblFecha);

        lblTempMAX = new JLabel("");
        lblTempMAX.setFont(new Font("Arial", Font.BOLD, 27));
        lblTempMAX.setForeground(colorValores);
        lblTempMAX.setBounds(47, 298, 300, 59);
        lblTempMAX.setHorizontalAlignment(JLabel.CENTER);
        panelInformacion.add(lblTempMAX);

        lblTempMIN = new JLabel(" ");
        lblTempMIN.setFont(new Font("Arial", Font.BOLD, 27));
        lblTempMIN.setForeground(colorValores);
        lblTempMIN.setBounds(47, 489, 300, 59);
        lblTempMIN.setHorizontalAlignment(JLabel.CENTER);
        panelInformacion.add(lblTempMIN);
        
        btnSalir = new JButton("Salir");
        btnSalir.setBounds(0, 0, 141, 41);
        btnSalir.setFont(new Font("Arial", Font.BOLD, 16));
        btnSalir.setForeground(Color.WHITE);
        btnSalir.setBackground(new Color(200, 0, 0)); // rojo oscuro
        btnSalir.setFocusPainted(false);
        btnSalir.setBorderPainted(false);
        btnSalir.setContentAreaFilled(true); // si quieres que se vea el color de fondo
        btnSalir.setOpaque(true);
        btnSalir.setHorizontalAlignment(SwingConstants.CENTER);
        panelInformacion.add(btnSalir);
        
        lblNombreCiudad = new JLabel("Nombre Ciudad");
        lblNombreCiudad.setBackground(new Color(255, 255, 255));
        lblNombreCiudad.setForeground(new Color(0, 0, 0));
        lblNombreCiudad.setHorizontalAlignment(SwingConstants.CENTER);
        lblNombreCiudad.setFont(new Font("Arial", Font.BOLD, 30));
        lblNombreCiudad.setBounds(384, 195, 385, 49);
        panelInformacion.add(lblNombreCiudad);
        
        lblIconoInformacion = new JLabel("");
        lblIconoInformacion.setBounds(688, 167, 85, 77);
        panelInformacion.add(lblIconoInformacion);
        
        lblFotoCiudad = new JLabel("");
        lblFotoCiudad.setBounds(384, 254, 385, 266);
        panelInformacion.add(lblFotoCiudad);

    }

    /**
     * Método para mostrar panel por nombre
     */
    public void mostrarPanel(String nombrePanel) {
        CardLayout cl = (CardLayout) (panelCards.getLayout());
        cl.show(panelCards, nombrePanel);
    }

    /**
     * Método para poner imagen en un botón
     */
    public void ponerImagenEnBoton(JButton boton, String rutaImagen) {
        ImageIcon icon = new ImageIcon(getClass().getResource(rutaImagen));
        Image img = icon.getImage().getScaledInstance(
                boton.getWidth() > 0 ? boton.getWidth() : 50,
                boton.getHeight() > 0 ? boton.getHeight() : 50,
                Image.SCALE_SMOOTH
        );
        boton.setIcon(new ImageIcon(img));
        boton.setBorderPainted(false);
        boton.setContentAreaFilled(false);
        boton.setFocusPainted(false);
    }
    
    /**
     * Método para poner imagen en un lbl
     */
    public void ponerImagenEnLabel(JLabel lbl, String ruta) {
        ImageIcon icon = new ImageIcon(getClass().getResource(ruta));
        Image img = icon.getImage().getScaledInstance(lbl.getWidth(), lbl.getHeight(), Image.SCALE_SMOOTH);
        lbl.setIcon(new ImageIcon(img));
    }


    /**
     * Main para probar la vista
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                Vista frame = new Vista();

                // Cargar ciudades desde JSON
                List<Ciudad> listaCiudades = LeerConfig.cargarDatosCiudades(); // Método que devuelve List<Ciudad>

                // Crear controlador con vista y lista de ciudades
                Controlador controlador = new Controlador(frame, listaCiudades);

                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }
}
