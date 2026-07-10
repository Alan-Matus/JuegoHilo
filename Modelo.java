import java.awt.Rectangle;
import java.util.ArrayList;

public class Modelo {
    // estado juego
    public volatile boolean jActivo = false;
    public int score = 0;
    public double velocidadGlobal = 1.0; // multiplicar velocidad

    // personaje
    public int dinoX = 80;
    public int dinoY = 250;
    public final int piso = 250;
    public int velocidadSalto = 0;
    public boolean saltando = false;

    // entorno
    public int xTerreno1 = 0;
    public int xTerreno2 = 800;
    public final ArrayList<Rectangle> obstaculos = new ArrayList<>();
}