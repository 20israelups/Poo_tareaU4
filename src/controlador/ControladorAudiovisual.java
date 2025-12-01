package controlador;

import modelo.*;
import persistencia.GestorArchivo;
import vista.VistaConsola;
import java.io.IOException;
import java.util.List;
import java.util.ArrayList;

public class ControladorAudiovisual {
    private VistaConsola vista;
    private GestorArchivo gestor;
    private List<ContenidoAudiovisual> listaContenidos;

    public ControladorAudiovisual() {
        this.vista = new VistaConsola();
        this.gestor = new GestorArchivo();
        this.listaContenidos = gestor.cargar();
    }

    public void iniciar() {
        boolean continuar = true;

        while (continuar) {
            vista.mostrarMenu();
            int opcion = vista.leerOpcion();

            switch (opcion) {
                case 1:
                    
                    vista.mostrarLista(listaContenidos);
                    break;

                case 2:
                   
                    agregarContenidoPrueba(); 
                    break;

                case 3:
                  
                    guardarDatos();
                    vista.mostrarMensaje("Saliendo del sistema...");
                    continuar = false;
                    break;

                default:
                    vista.mostrarMensaje("Opción incorrecta, intente de nuevo.");
            }
        }
        vista.cerrarScanner();
    }

   
    private void guardarDatos() {
        try {
            gestor.guardar(listaContenidos);
            vista.mostrarMensaje("¡Datos guardados exitosamente en datos.csv!");
        } catch (IOException e) {
            vista.mostrarMensaje("Error al guardar los datos: " + e.getMessage());
        }
    }

  
    private void agregarContenidoPrueba() {
        Pelicula p = new Pelicula("Matrix", 136, "Ciencia Ficcion", "Warner Bros");
        listaContenidos.add(p);
        vista.mostrarMensaje("Se ha agregado la película 'Matrix' como prueba.");
    }
}