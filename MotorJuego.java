import java.awt.Rectangle;
import java.util.Random;

public class MotorJuego implements Runnable {
    private Modelo modelo;
    private Random random = new Random();
    private int ultimoScoreAumento = 0;

    public MotorJuego(Modelo modelo) {
        this.modelo = modelo;
        // obstáculos y distancias seguras
        crearObstaculo(800);
        crearObstaculo(1200);
        crearObstaculo(1600);
    }

    @Override
    public void run() {
        while (modelo.jActivo) {
            actualizarSalto();    // calcular física dino
            moverTerreno();       // mover suelo
            moverObstaculos();    // mover obstáculos
            
            // velocidad x1.25 cada 500 puntos
            if (modelo.score >= ultimoScoreAumento + 500) {
                modelo.velocidadGlobal *= 1.25; 
                ultimoScoreAumento = modelo.score;
            }

            modelo.score++;
            
            try { 
                Thread.sleep(20); 
            } catch (InterruptedException e) { 
                Thread.currentThread().interrupt(); 
            }
        }
    }

    public void saltar() {
        // solo salta en suelo
        if (!modelo.saltando && modelo.jActivo) {
            modelo.velocidadSalto = -16;
            modelo.saltando = true;
        }
    }

    private void actualizarSalto() {
        if (modelo.saltando) {
            modelo.dinoY += modelo.velocidadSalto;
            modelo.velocidadSalto += 1; // gravedad constante
            
            // al tocar suelo detiene el salto
            if (modelo.dinoY >= modelo.piso) {
                modelo.dinoY = modelo.piso;
                modelo.saltando = false;
                modelo.velocidadSalto = 0;
            }
        }
    }

    //logica entorno
    private void moverTerreno() {
        int velocidadTerreno = (int)(4 * modelo.velocidadGlobal);
        modelo.xTerreno1 -= velocidadTerreno;
        modelo.xTerreno2 -= velocidadTerreno;
        
        if (modelo.xTerreno1 + 800 <= 0) modelo.xTerreno1 = modelo.xTerreno2 + 800;
        if (modelo.xTerreno2 + 800 <= 0) modelo.xTerreno2 = modelo.xTerreno1 + 800;
    }

    private void moverObstaculos() {
        synchronized(modelo.obstaculos) {
            int velocidadObs = (int)(7 * modelo.velocidadGlobal);
            
            for (int i = 0; i < modelo.obstaculos.size(); i++) {
                Rectangle r = modelo.obstaculos.get(i);
                r.x -= velocidadObs;
                
                if (r.x + r.width < 0) {
                    modelo.obstaculos.remove(i);
                    
                    int maxDistanciaX = 800;
                    for (Rectangle obs : modelo.obstaculos) {
                        if (obs.x > maxDistanciaX) {
                            maxDistanciaX = obs.x;
                        }
                    }
                    
                    int nuevaPosicion = maxDistanciaX + 350 + random.nextInt(200);
                    crearObstaculo(nuevaPosicion);
                    
                    i--;
                }
            }
        }
    }

    private void crearObstaculo(int xInicial) {
        int ancho = 25 + random.nextInt(35); 
        int alto = 45 + random.nextInt(45);
        
        synchronized(modelo.obstaculos) {
            modelo.obstaculos.add(new Rectangle(xInicial, modelo.piso + 50 - alto, ancho, alto));
        }
    }
}