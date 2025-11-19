package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JComboBox;
import modelo.Ciudad;
import vista.Vista;

public class Controlador implements ActionListener {

    private Vista vista;
    private static List<Ciudad> ciudades;
    private boolean actualizandoCombo = false;
    private String ciudadActual = null;

    public Controlador(Vista vista, List<Ciudad> ciudades) {
        this.vista = vista;
        this.ciudades = ciudades;

        // Botones de ciudades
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
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        int diaSeleccionado = vista.comboBoxDias.getSelectedIndex(); // 0 = Día 1

        // Botones ciudades
        if (e.getSource() == vista.btnAfula) mostrarInformacionCiudad("Afula", diaSeleccionado);
        if (e.getSource() == vista.btnBeersheba) mostrarInformacionCiudad("Beersheba", diaSeleccionado);
        if (e.getSource() == vista.btnEilat) mostrarInformacionCiudad("Eilat", diaSeleccionado);
        if (e.getSource() == vista.btnHaifa) mostrarInformacionCiudad("Haifa", diaSeleccionado);
        if (e.getSource() == vista.btnJerusalem) mostrarInformacionCiudad("Jerusalem", diaSeleccionado);
        if (e.getSource() == vista.btnLod) mostrarInformacionCiudad("Lod", diaSeleccionado);
        if (e.getSource() == vista.btnMizpeRamon) mostrarInformacionCiudad("Mizpe Ramon", diaSeleccionado);
        if (e.getSource() == vista.btnNazaret) mostrarInformacionCiudad("Nazaret", diaSeleccionado);
        if (e.getSource() == vista.btnTelAviv) mostrarInformacionCiudad("Tel Aviv", diaSeleccionado);
        if (e.getSource() == vista.btnTiberias) mostrarInformacionCiudad("Tiberias", diaSeleccionado);
        if (e.getSource() == vista.btnZefat) mostrarInformacionCiudad("Zefat", diaSeleccionado);

        // Botón salir
        if (e.getSource() == vista.btnSalir) {
        	vista.lblNombreCiudad.setText("");
            vista.lblFecha.setText("");
            vista.lblTempMAX.setText("°C");
            vista.lblTempMIN.setText("°C");        	
            abrirMapa();
        }

        // Sincronización de ComboBoxes
        if (e.getSource() == vista.comboBoxDias) sincronizarCombos(vista.comboBoxDias);
        if (e.getSource() == vista.comboBoxDiasInformacion) sincronizarCombos(vista.comboBoxDiasInformacion);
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
    // Sincronizar ComboBoxes
    // ---------------------------------------
    private void sincronizarCombos(JComboBox<String> origen) {
        if (actualizandoCombo) return;
        actualizandoCombo = true;

        String seleccionado = (String) origen.getSelectedItem();

        vista.comboBoxDias.setSelectedItem(seleccionado);
        vista.comboBoxDiasInformacion.setSelectedItem(seleccionado);

        // Actualizar iconos
        actualizarImagenesPorDia(seleccionado);

        // Actualizar info de ciudad sin cambiar panel
        int indice = vista.comboBoxDiasInformacion.getSelectedIndex();
        if (ciudadActual != null) {
            actualizarInformacionCiudad(ciudadActual, indice);
        }

        actualizandoCombo = false;
    }





    // ---------------------------------------
    // Actualizar iconos según día
    // ---------------------------------------
    private void actualizarImagenesPorDia(String dia) {
        String rutaIcono = "";
        switch (dia) {
            case "Día 1": rutaIcono = "/img/sol.png"; break;
            case "Día 2": rutaIcono = "/img/lluvia.png"; break;
            case "Día 3": rutaIcono = "/img/nublado.png"; break;
            case "Día 4": rutaIcono = "/img/tormenta.png"; break;
        }

        vista.ponerImagenEnBoton(vista.btnAfula, rutaIcono);
        vista.ponerImagenEnBoton(vista.btnBeersheba, rutaIcono);
        vista.ponerImagenEnBoton(vista.btnEilat, rutaIcono);
        vista.ponerImagenEnBoton(vista.btnHaifa, rutaIcono);
        vista.ponerImagenEnBoton(vista.btnJerusalem, rutaIcono);
        vista.ponerImagenEnBoton(vista.btnLod, rutaIcono);
        vista.ponerImagenEnBoton(vista.btnMizpeRamon, rutaIcono);
        vista.ponerImagenEnBoton(vista.btnNazaret, rutaIcono);
        vista.ponerImagenEnBoton(vista.btnTelAviv, rutaIcono);
        vista.ponerImagenEnBoton(vista.btnTiberias, rutaIcono);
        vista.ponerImagenEnBoton(vista.btnZefat, rutaIcono);
    }

 // ---------------------------------------
 // Mostrar información de ciudad y abrir panel
 // ---------------------------------------
 private void mostrarInformacionCiudad(String nombreCiudad, int dia) {
     ciudadActual = nombreCiudad;  // Guardamos ciudad seleccionada
     actualizarInformacionCiudad(nombreCiudad, dia);
     abrirInformacion();
 }

 // ---------------------------------------
 // Actualizar datos de ciudad
 // ---------------------------------------
 private void actualizarInformacionCiudad(String nombreCiudad, int dia) {
     if (dia < 0 || nombreCiudad == null) return;

     Ciudad ciudad = null;
     for (Ciudad c : ciudades) {
         if (c.getNombre().equalsIgnoreCase(nombreCiudad)) {
             ciudad = c;
             vista.lblNombreCiudad.setText(nombreCiudad);
             break;
         }
     }

     if (ciudad != null && dia < ciudad.getPronosticos().size()) {
         Ciudad.Pronostico pron = ciudad.getPronosticos().get(dia);
         vista.lblFecha.setText(pron.getFecha());
         vista.lblTempMAX.setText(pron.getMaxTemp() + "°C");
         vista.lblTempMIN.setText(pron.getMinTemp() + "°C");
     }
 }


    

}
