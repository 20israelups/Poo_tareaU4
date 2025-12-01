package persistencia;

import modelo.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class GestorArchivo {
    private String rutaArchivo = "datos.csv";

    public void guardar(List<ContenidoAudiovisual> lista) throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter(rutaArchivo));
        
        for (ContenidoAudiovisual c : lista) {
            // Construimos la base: TIPO,Titulo,Duracion,Genero
            StringBuilder linea = new StringBuilder();
            linea.append(c.getTipo()).append(",")
                 .append(c.getTitulo()).append(",")
                 .append(c.getDuracionEnMinutos()).append(",")
                 .append(c.getGenero());

            // Agregamos el dato extra dependiendo de la clase
            if (c instanceof Pelicula) {
                linea.append(",").append(((Pelicula) c).getEstudio());
            } else if (c instanceof SerieDeTV) {
                linea.append(",").append(((SerieDeTV) c).getTemporadas());
            } else if (c instanceof Documental) {
                linea.append(",").append(((Documental) c).getTema());
            }

            writer.write(linea.toString());
            writer.newLine();
        }
        writer.close();
    }

    public List<ContenidoAudiovisual> cargar() {
        List<ContenidoAudiovisual> lista = new ArrayList<>();
        File archivo = new File(rutaArchivo);
        
        if (!archivo.exists()) {
            return lista; // Retorna lista vacía si no hay archivo
        }

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(",");
                
                // Validación para saltar líneas vacías o corruptas
                if (datos.length < 4) continue;

                String tipo = datos[0];
                String titulo = datos[1];
                int duracion = Integer.parseInt(datos[2]);
                String genero = datos[3];
                
                // El dato específico está en la posición 4 (si existe)
                String datoExtra = (datos.length > 4) ? datos[4] : "";

                switch (tipo) {
                    case "PELICULA":
                        lista.add(new Pelicula(titulo, duracion, genero, datoExtra));
                        break;
                    case "SERIE":
                        // Convertimos el dato extra a entero para las temporadas
                        int temporadas = 0;
                        try { temporadas = Integer.parseInt(datoExtra); } catch (NumberFormatException e) {}
                        lista.add(new SerieDeTV(titulo, duracion, genero, temporadas));
                        break;
                    case "DOCUMENTAL":
                        lista.add(new Documental(titulo, duracion, genero, datoExtra));
                        break;
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
        return lista;
    }
}

