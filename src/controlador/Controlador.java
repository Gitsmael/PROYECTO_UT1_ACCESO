package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JComboBox;
import modelo.Ciudad;
import vista.Vista;

public class Controlador implements ActionListener {

    private Vista vista;
    private List<Ciudad> ciudades;
    private boolean actualizandoCombo = false;
    private String ciudadActual = null;

    public Controlador(Vista vista, List<Ciudad> ciudades) {
        this.vista = vista;
        this.ciudades = ciudades;

        // Añadir listeners a botones de ciudades
        vista.btnAfula.addActionListener(this);
        vista.btnBeersheba.addActionListener(this);
        vista.btnEilat.addActionListener(this);
        vista.btnHaifa.addActionListener(this);
        vista.btnJerusalem.addActionListener(this);
        vista.btnLod.addActionListener(this);
        vista.btnMizpeRamon.addActionListener(this);
        vista.btnNazaret.addActionListener(this);
        vista.btnTelAviv.addActionListener(this);
        vista.btnTiberias.addActionListener(this);
        vista.btnZefat.addActionListener(this);

        // Botón salir
        vista.btnSalir.addActionListener(this);

        // ComboBoxes de días
        vista.comboBoxDias.addActionListener(this);
        vista.comboBoxDiasInformacion.addActionListener(this);

        // Inicializar combos con fechas del JSON
        inicializarCombosConFechas();

        // Seleccionar primer día por defecto
        vista.comboBoxDias.setSelectedIndex(0);
        vista.comboBoxDiasInformacion.setSelectedIndex(0);

        // Actualizar iconos para el primer día
        actualizarImagenesPorDia(0);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        int diaSeleccionado = vista.comboBoxDias.getSelectedIndex();

        // Botones de ciudades
        if (e.getSource() == vista.btnAfula) mostrarInformacionCiudad("Afula", diaSeleccionado);
        else if (e.getSource() == vista.btnBeersheba) mostrarInformacionCiudad("Beersheba", diaSeleccionado);
        else if (e.getSource() == vista.btnEilat) mostrarInformacionCiudad("Eilat", diaSeleccionado);
        else if (e.getSource() == vista.btnHaifa) mostrarInformacionCiudad("Haifa", diaSeleccionado);
        else if (e.getSource() == vista.btnJerusalem) mostrarInformacionCiudad("Jerusalem", diaSeleccionado);
        else if (e.getSource() == vista.btnLod) mostrarInformacionCiudad("Lod", diaSeleccionado);
        else if (e.getSource() == vista.btnMizpeRamon) mostrarInformacionCiudad("Mizpe Ramon", diaSeleccionado);
        else if (e.getSource() == vista.btnNazaret) mostrarInformacionCiudad("Nazaret", diaSeleccionado);
        else if (e.getSource() == vista.btnTelAviv) mostrarInformacionCiudad("Tel Aviv", diaSeleccionado);
        else if (e.getSource() == vista.btnTiberias) mostrarInformacionCiudad("Tiberias", diaSeleccionado);
        else if (e.getSource() == vista.btnZefat) mostrarInformacionCiudad("Zefat", diaSeleccionado);

        // Botón salir
        else if (e.getSource() == vista.btnSalir) abrirMapa();

        // ComboBoxes de días
        else if (e.getSource() == vista.comboBoxDias) sincronizarCombos(vista.comboBoxDias);
        else if (e.getSource() == vista.comboBoxDiasInformacion) sincronizarCombos(vista.comboBoxDiasInformacion);
    }

    // ---------------------------------------
    // Inicializar combos con fechas reales del JSON
    // ---------------------------------------
    private void inicializarCombosConFechas() {
        if (ciudades == null || ciudades.isEmpty()) return;

        vista.comboBoxDias.removeAllItems();
        vista.comboBoxDiasInformacion.removeAllItems();

        // Tomamos la primera ciudad como referencia para obtener las fechas
        List<Ciudad.Pronostico> pronosticos = ciudades.get(0).getPronosticos();
        for (Ciudad.Pronostico p : pronosticos) {
            vista.comboBoxDias.addItem(p.getFecha());
            vista.comboBoxDiasInformacion.addItem(p.getFecha());
        }
    }

    // ---------------------------------------
    // Mostrar panel de información
    // ---------------------------------------
    private void abrirInformacion() {
        vista.panelMapa.setVisible(false);
        vista.panelInformacion.setVisible(true);
    }

    // ---------------------------------------
    // Volver al mapa
    // ---------------------------------------
    private void abrirMapa() {
        vista.panelMapa.setVisible(true);
        vista.panelInformacion.setVisible(false);
    }

    // ---------------------------------------
    // Sincronizar combos → actualizar iconos y datos sin cambiar panel
    // ---------------------------------------
    private void sincronizarCombos(JComboBox<String> origen) {
        if (actualizandoCombo) return;
        actualizandoCombo = true;

        String seleccionado = (String) origen.getSelectedItem();
        vista.comboBoxDias.setSelectedItem(seleccionado);
        vista.comboBoxDiasInformacion.setSelectedItem(seleccionado);

        int dia = vista.comboBoxDias.getSelectedIndex();

        // Actualizar iconos
        actualizarImagenesPorDia(dia);

        // Actualizar información de ciudad sin cambiar panel
        if (ciudadActual != null) {
            actualizarInformacionCiudad(ciudadActual, dia);
        }

        actualizandoCombo = false;
    }

    // ---------------------------------------
    // Actualizar iconos de todos los botones según el día
    // ---------------------------------------
    private void actualizarImagenesPorDia(int dia) {
        if (ciudades == null || ciudades.isEmpty()) return;

        Ciudad.Pronostico ref = ciudades.get(0).getPronosticos().get(dia);
        String icono = obtenerIconoSegunCodigo(ref.getCodigoIcono());

        vista.ponerImagenEnBoton(vista.btnAfula, icono);
        vista.ponerImagenEnBoton(vista.btnBeersheba, icono);
        vista.ponerImagenEnBoton(vista.btnEilat, icono);
        vista.ponerImagenEnBoton(vista.btnHaifa, icono);
        vista.ponerImagenEnBoton(vista.btnJerusalem, icono);
        vista.ponerImagenEnBoton(vista.btnLod, icono);
        vista.ponerImagenEnBoton(vista.btnMizpeRamon, icono);
        vista.ponerImagenEnBoton(vista.btnNazaret, icono);
        vista.ponerImagenEnBoton(vista.btnTelAviv, icono);
        vista.ponerImagenEnBoton(vista.btnTiberias, icono);
        vista.ponerImagenEnBoton(vista.btnZefat, icono);
    }

    // ---------------------------------------
    // Obtener icono según código de pronóstico
    // ---------------------------------------
    private String obtenerIconoSegunCodigo(int codigo) {
        if (codigo >= 2401 && codigo <= 2502) return "/img/sol.png";
        if (codigo >= 901  && codigo <= 2001) return "/img/lluvia.png";
        if (codigo >= 2101 && codigo <= 2302) return "/img/nublado.png";
        if (codigo >= 201  && codigo <= 801)  return "/img/tormenta.png";
        return "/img/desconocido.png";
    }

    // ---------------------------------------
    // Mostrar información de ciudad y abrir panel
    // ---------------------------------------
    private void mostrarInformacionCiudad(String nombreCiudad, int dia) {
        ciudadActual = nombreCiudad;
        actualizarInformacionCiudad(nombreCiudad, dia);
        abrirInformacion();
    }

    // ---------------------------------------
    // Actualizar solo los datos de la ciudad (sin cambiar panel)
    // ---------------------------------------
    private void actualizarInformacionCiudad(String nombreCiudad, int dia) {
        if (dia < 0 || nombreCiudad == null) return;

        Ciudad ciudad = null;
        for (Ciudad c : ciudades) {
            if (c.getNombre().equalsIgnoreCase(nombreCiudad)) {
                ciudad = c;
                vista.lblNombreCiudad.setText((nombreCiudad).toUpperCase());

                // NUEVO → actualizar la foto de la ciudad
                actualizarFotoCiudad(nombreCiudad);
                break;
            }
        }

        if (ciudad != null && dia < ciudad.getPronosticos().size()) {
            Ciudad.Pronostico pron = ciudad.getPronosticos().get(dia);

            vista.lblFecha.setText(pron.getFecha());
            vista.lblTempMAX.setText(pron.getMaxTemp() + "°C");
            vista.lblTempMIN.setText(pron.getMinTemp() + "°C");

            // icono del pronóstico
            String rutaIcono = obtenerIconoSegunCodigo(pron.getCodigoIcono());
            vista.ponerImagenEnLabel(vista.lblIconoInformacion, rutaIcono);
        }
    }

    
    
    private void actualizarFotoCiudad(String nombreCiudad) {
        if (nombreCiudad == null) return;

        String ruta = "/img/" + nombreCiudad.replace(" ", "") + ".jpg";

        vista.ponerImagenEnLabel(vista.lblFotoCiudad, ruta);
    }
}
