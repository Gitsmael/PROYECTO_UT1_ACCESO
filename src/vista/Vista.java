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

    /**
     * Constructor
     */
    public Vista() {
        setTitle("Mi ventana");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 838, 577);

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
        panelCards.setBounds(0, 0, 824, 530);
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
        btnMizpeRamon.setBounds(524, 354, 70, 55);
        ponerImagenEnBoton(btnMizpeRamon, "/img/sol.png");
        panelMapa.add(btnMizpeRamon);
        
        lblMizpeRamon = new JLabel("Mizpe Ramon");
        lblMizpeRamon.setBackground(new Color(255, 255, 255));
        lblMizpeRamon.setHorizontalAlignment(SwingConstants.CENTER);
        lblMizpeRamon.setForeground(new Color(0, 0, 0));
        lblMizpeRamon.setFont(new Font("Arial", Font.BOLD, 18));
        lblMizpeRamon.setBounds(487, 419, 150, 31);
        panelMapa.add(lblMizpeRamon);
        
        btnAfula = new JButton("");
        btnAfula.setBounds(578, 176, 70, 55);
        ponerImagenEnBoton(btnAfula, "/img/sol.png");
        panelMapa.add(btnAfula);
        
        lblAfula = new JLabel("AFULA");
        lblAfula.setHorizontalAlignment(SwingConstants.CENTER);
        lblAfula.setForeground(new Color(0, 0, 0));
        lblAfula.setFont(new Font("Arial", Font.BOLD, 18));
        lblAfula.setBounds(538, 244, 150, 31);
        panelMapa.add(lblAfula);
        panelMapa.add(comboBoxDias);

        btnTelAviv = new JButton("");
        btnTelAviv.setBounds(239, 128, 70, 46);
        ponerImagenEnBoton(btnTelAviv, "/img/sol.png");
        panelMapa.add(btnTelAviv);

        btnLod = new JButton("");
        btnLod.setBounds(192, 255, 55, 46);
        ponerImagenEnBoton(btnLod, "/img/sol.png");
        panelMapa.add(btnLod);

        btnHaifa = new JButton("");
        btnHaifa.setBounds(283, 41, 70, 55);
        ponerImagenEnBoton(btnHaifa, "/img/sol.png");
        panelMapa.add(btnHaifa);

        btnZefat = new JButton("");
        btnZefat.setBounds(444, 0, 70, 55);
        ponerImagenEnBoton(btnZefat, "/img/sol.png");
        panelMapa.add(btnZefat);

        btnJerusalem = new JButton("");
        btnJerusalem.setBounds(374, 176, 70, 55);
        ponerImagenEnBoton(btnJerusalem, "/img/sol.png");
        panelMapa.add(btnJerusalem);

        btnNazaret = new JButton("");
        btnNazaret.setBounds(444, 89, 70, 55);
        ponerImagenEnBoton(btnNazaret, "/img/sol.png");
        panelMapa.add(btnNazaret);

        btnTiberias = new JButton("");
        btnTiberias.setBounds(604, 89, 70, 55);
        ponerImagenEnBoton(btnTiberias, "/img/sol.png");
        panelMapa.add(btnTiberias);

        btnBeersheba = new JButton("");
        btnBeersheba.setBounds(317, 295, 70, 55);
        ponerImagenEnBoton(btnBeersheba, "/img/sol.png");
        panelMapa.add(btnBeersheba);

        btnEilat = new JButton("");
        btnEilat.setBounds(389, 457, 55, 46);
        ponerImagenEnBoton(btnEilat, "/img/sol.png");
        panelMapa.add(btnEilat);

        lblimgIsrael = new JLabel("");
        lblimgIsrael.setBounds(0, 0, 824, 530);
        panelMapa.add(lblimgIsrael);
        ImageIcon icon = new ImageIcon(getClass().getResource("/img/Israel.png"));
        Image img = icon.getImage().getScaledInstance(
                lblimgIsrael.getWidth(),
                lblimgIsrael.getHeight(),
                Image.SCALE_SMOOTH
        );
        lblimgIsrael.setIcon(new ImageIcon(img));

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
        lblInformacionFecha.setFont(new Font("Arial", Font.BOLD, 18));
        lblInformacionFecha.setForeground(new Color(0, 255, 51));
        lblInformacionFecha.setBounds(323, 204, 150, 31);
        lblInformacionFecha.setHorizontalAlignment(JLabel.CENTER);
        panelInformacion.add(lblInformacionFecha);

        lblInformacionTempMAX = new JLabel("Temperatura MAX:");
        lblInformacionTempMAX.setFont(new Font("Arial", Font.BOLD, 18));
        lblInformacionTempMAX.setForeground(Color.RED);
        lblInformacionTempMAX.setBounds(105, 292, 200, 31);
        lblInformacionTempMAX.setHorizontalAlignment(JLabel.CENTER);
        panelInformacion.add(lblInformacionTempMAX);

        lblInformacionTempMIN = new JLabel("Temperatura MIN:");
        lblInformacionTempMIN.setFont(new Font("Arial", Font.BOLD, 18));
        lblInformacionTempMIN.setForeground(new Color(102, 255, 255));
        lblInformacionTempMIN.setBounds(505, 292, 200, 31);
        lblInformacionTempMIN.setHorizontalAlignment(JLabel.CENTER);
        panelInformacion.add(lblInformacionTempMIN);

        Color colorValores = new Color(50, 50, 50);

        lblFecha = new JLabel(" ");
        lblFecha.setFont(new Font("Arial", Font.BOLD, 18));
        lblFecha.setForeground(colorValores);
        lblFecha.setBounds(323, 235, 150, 31);
        lblFecha.setHorizontalAlignment(JLabel.CENTER);
        panelInformacion.add(lblFecha);

        lblTempMAX = new JLabel("");
        lblTempMAX.setFont(new Font("Arial", Font.BOLD, 27));
        lblTempMAX.setForeground(colorValores);
        lblTempMAX.setBounds(105, 372, 200, 59);
        lblTempMAX.setHorizontalAlignment(JLabel.CENTER);
        panelInformacion.add(lblTempMAX);

        lblTempMIN = new JLabel(" ");
        lblTempMIN.setFont(new Font("Arial", Font.BOLD, 27));
        lblTempMIN.setForeground(colorValores);
        lblTempMIN.setBounds(505, 372, 200, 59);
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
        lblNombreCiudad.setHorizontalAlignment(SwingConstants.CENTER);
        lblNombreCiudad.setFont(new Font("Arial", Font.BOLD, 26));
        lblNombreCiudad.setBounds(252, 66, 279, 49);
        panelInformacion.add(lblNombreCiudad);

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
