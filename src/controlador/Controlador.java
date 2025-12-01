package controlador;

import modelo.ContenidoAudiovisual;
import persistencia.GestorArchivo;
import vista.VistaConsola;
import java.util.List;

public class Controlador {
    private VistaConsola vista;
    private GestorArchivo gestor;
    private List<ContenidoAudiovisual> listaContenidos;

    public Controlador() {
        this.vista = new VistaConsola();
        this.gestor = new GestorArchivo();
        this.listaContenidos = gestor.cargar(); // Cargar datos al iniciar
    }

    public void iniciar() {
        vista.mostrarMensaje("Iniciando sistema...");
        // Aquí podrías agregar lógica para añadir cosas nuevas
        vista.mostrarLista(listaContenidos);
    }
    
    public void guardarYSalir() {
        try {
            gestor.guardar(listaContenidos);
        } catch (Exception e) {
            vista.mostrarMensaje("Error al guardar");
        }
    }
}