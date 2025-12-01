package vista;

import modelo.ContenidoAudiovisual;
import java.util.List;
import java.util.Scanner; // Importante para leer el teclado

public class VistaConsola {
    private Scanner scanner;

    // Constructor: Inicializamos el lector de teclado
    public VistaConsola() {
        this.scanner = new Scanner(System.in);
    }

    // Muestra las opciones disponibles
    public void mostrarMenu() {
        System.out.println("\n--- SISTEMA DE GESTIÓN AUDIOVISUAL ---");
        System.out.println("1. Mostrar lista de contenidos");
        System.out.println("2. Agregar Película de prueba");
        System.out.println("3. Guardar y Salir");
        System.out.print("Seleccione una opción: ");
    }

    // Lee el número que escribe el usuario
    public int leerOpcion() {
        try {
            String input = scanner.nextLine();
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            return -1; // Si escribe letras en vez de números, retornamos error
        }
    }

    // Muestra la lista formateada
    public void mostrarLista(List<ContenidoAudiovisual> lista) {
        System.out.println("\n---- LISTA DE CONTENIDOS ----");
        if (lista.isEmpty()) {
            System.out.println("No hay contenidos registrados aún.");
        } else {
            for (ContenidoAudiovisual c : lista) {
                System.out.println("ID: " + c.getId() + " | [" + c.getTipo() + "] " + c.getTitulo() + 
                                   " | Duración: " + c.getDuracionEnMinutos() + " min");
            }
        }
    }

    // Para mensajes generales
    public void mostrarMensaje(String msg) {
        System.out.println(">> " + msg);
    }
    
    // Cerrar el scanner al salir para liberar memoria
    public void cerrarScanner() {
        scanner.close();
    }
}