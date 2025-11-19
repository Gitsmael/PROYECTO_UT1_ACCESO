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

        // Combos
        vista.comboBoxDias.addActionListener(this);
        vista.comboBoxDiasInformacion.addActionListener(this);
        
        vista.comboBoxDias.setSelectedIndex(0);               // Día 1
        vista.comboBoxDiasInformacion.setSelectedIndex(0);   // Día 1
        actualizarImagenesPorDia(0);                         // Cargar iconos del día 1
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        // Para actualizar iconos
        int diaSeleccionado = vista.comboBoxDias.getSelectedIndex();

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

        // Botón Salir
        if (e.getSource() == vista.btnSalir) {
            abrirMapa();
        }

        // Sincronizar combos → también actualiza iconos
        if (e.getSource() == vista.comboBoxDias) sincronizarCombos(vista.comboBoxDias);
        if (e.getSource() == vista.comboBoxDiasInformacion) sincronizarCombos(vista.comboBoxDiasInformacion);
    }

    // -------------------------------------------------------
    // Mostrar panel de información
    // -------------------------------------------------------
    private void abrirInformacion() {
        vista.panelMapa.setVisible(false);
        vista.panelInformacion.setVisible(true);
    }

    // -------------------------------------------------------
    // Volver al mapa
    // -------------------------------------------------------
    private void abrirMapa() {
        vista.panelMapa.setVisible(true);
        vista.panelInformacion.setVisible(false);
    }

    // -------------------------------------------------------
    // Sincronizar combos + actualizar iconos + refrescar info
    // -------------------------------------------------------
    private void sincronizarCombos(JComboBox<String> origen) {
        if (actualizandoCombo) return;
        actualizandoCombo = true;

        String seleccionado = (String) origen.getSelectedItem();

        vista.comboBoxDias.setSelectedItem(seleccionado);
        vista.comboBoxDiasInformacion.setSelectedItem(seleccionado);

        int dia = vista.comboBoxDias.getSelectedIndex();

        // 🔄 actualizar iconos según el día
        actualizarImagenesPorDia(dia);

        // 🔄 refrescar la ciudad seleccionada (si existía)
        if (ciudadActual != null) {
            mostrarInformacionCiudad(ciudadActual, dia);
        // Actualizar iconos
        actualizarImagenesPorDia(seleccionado);

        // Actualizar info de ciudad sin cambiar panel
        int indice = vista.comboBoxDiasInformacion.getSelectedIndex();
        if (ciudadActual != null) {
            actualizarInformacionCiudad(ciudadActual, indice);
        }

        actualizandoCombo = false;
    }

    // -------------------------------------------------------
    // Obtener icono según el código (rangos del clima)
    // -------------------------------------------------------
    private String obtenerIconoSegunCodigo(int codigo) {

        if (codigo >= 2401 && codigo <= 2502) return "/img/lluvia.png";         // SOL
        if (codigo >= 901  && codigo <= 2001) return "/img/lluvia.png";      // LLUVIA
        if (codigo >= 2101 && codigo <= 2302) return "/img/nublado.png";     // NUBLADO
        if (codigo >= 201  && codigo <= 801)  return "/img/tormenta.png";    // TORMENTA

        return "/img/desconocido.png";
    }

    // -------------------------------------------------------
    // 🔥 Actualiza las imágenes de TODOS los botones del mapa
    // -------------------------------------------------------
    private void actualizarImagenesPorDia(int dia) {

        if (ciudades == null || ciudades.isEmpty()) return;

        // Usamos AFULA como referencia (todas las ciudades tienen mismos días)
        Ciudad.Pronostico ref = ciudades.get(0).getPronosticos().get(dia);
        int codigo = ref.getCodigoIcono();

        String icono = obtenerIconoSegunCodigo(codigo);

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

    // -------------------------------------------------------
    // Mostrar información al seleccionar una ciudad
    // -------------------------------------------------------
    private void mostrarInformacionCiudad(String nombreCiudad, int dia) {

        ciudadActual = nombreCiudad;

        Ciudad ciudad = null;
        for (Ciudad c : ciudades) {
            if (c.getNombre().equalsIgnoreCase(nombreCiudad)) {
                ciudad = c;
                vista.lblNombreCiudad.setText(nombreCiudad);
                break;
            }
        }

        if (ciudad != null && dia < ciudad.getPronosticos().size()) {
            Ciudad.Pronostico p = ciudad.getPronosticos().get(dia);

            vista.lblFecha.setText(p.getFecha());
            vista.lblTempMAX.setText(p.getMaxTemp() + "°C");
            vista.lblTempMIN.setText(p.getMinTemp() + "°C");
        }

        abrirInformacion();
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
