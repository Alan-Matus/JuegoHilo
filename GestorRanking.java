import java.io.*;
import java.util.*;

public class GestorRanking {
    private final String ARCHIVO_RANKING = "ranking.txt";

    public void guardarPuntaje(int score) {
        try (FileWriter fw = new FileWriter(ARCHIVO_RANKING, true);
             PrintWriter pw = new PrintWriter(fw)) {
            pw.println(score);
        } catch (IOException e) {
            System.out.println("Error al guardar el puntaje: " + e.getMessage());
        }
    }

    public List<Integer> obtenerTopPuntajes() {
        List<Integer> puntajes = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(ARCHIVO_RANKING))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                puntajes.add(Integer.parseInt(linea.trim()));
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("No se pudo leer el ranking o el archivo no existe aún.");
        }
        
        // Ordenar de mayor a menor
        puntajes.sort(Collections.reverseOrder());
        
        // Devolver solo los top 5
        return puntajes.subList(0, Math.min(5, puntajes.size()));
    }
}