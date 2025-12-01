package pruebas;

import static org.junit.Assert.*;
import org.junit.Test;
import modelo.*;
import java.util.ArrayList;
import java.util.List;

public class ContenidoAudiovisualTest {

  
    @Test
    public void testCreacionPelicula() {
        Pelicula p = new Pelicula("Titanic", 195, "Romance", "Paramount");
        
        assertEquals("Titanic", p.getTitulo());
        assertEquals(195, p.getDuracionEnMinutos());
        assertEquals("Romance", p.getGenero());
        assertEquals("Paramount", p.getEstudio());
        assertEquals("PELICULA", p.getTipo()); // Verificamos que el tipo sea correcto
    }

   
    @Test
    public void testCreacionSerie() {
        SerieDeTV s = new SerieDeTV("Breaking Bad", 50, "Drama", 5);
        
        assertEquals(5, s.getTemporadas());
        assertEquals("SERIE", s.getTipo());
    }

    
    @Test
    public void testIdsUnicos() {
        // Creamos dos objetos nuevos
        Documental d1 = new Documental("Cosmos", 60, "Ciencia", "Universo");
        Documental d2 = new Documental("Planeta Tierra", 50, "Naturaleza", "Tierra");
        
       
        assertTrue(d2.getId() > d1.getId());
    }
}