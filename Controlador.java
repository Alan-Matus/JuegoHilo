import java.awt.Rectangle;
import javax.swing.SwingUtilities;

public class Controlador {
    private Modelo modelo;
    private Vista vista;
    private MotorJuego motorJuegoObj;
    private Thread hiloRender;

    public Controlador(Modelo modelo, Vista vista) {
        this.modelo = modelo;
        this.vista = vista;
    }

    public void iniciarJuego() {
        motorJuegoObj = new MotorJuego(modelo);

        // hilo lógica
        new Thread(motorJuegoObj).start();

        // renderizado y detecta choques
        hiloRender = new Thread(() -> {
            while (modelo.jActivo) {
                detectarChoque();
                vista.actualizarScore(modelo.score);
                vista.repintarJuego();
                try {
                    Thread.sleep(20);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        });
        hiloRender.start();
    }

    public void saltar() {
        //salto
        if (motorJuegoObj != null) {
            motorJuegoObj.saltar();
        }
    }

    private void detectarChoque() {
        // hitbox
        Rectangle dinoBounds = new Rectangle(modelo.dinoX, modelo.dinoY - 20, 60, 70);
        
        synchronized(modelo.obstaculos) {
            for (Rectangle r : modelo.obstaculos) {
                if (dinoBounds.intersects(r)) {
                    modelo.jActivo = false;
                    SwingUtilities.invokeLater(() -> vista.mostrarGameOver());
                }
            }
        }
    }

    public void reiniciarJuego() {
        // reintentar
        modelo.jActivo = true;
        modelo.score = 0;
        modelo.velocidadGlobal = 1.0; // restablecer velocidad
        modelo.dinoY = modelo.piso;
        modelo.saltando = false;
        modelo.velocidadSalto = 0;
        
        synchronized(modelo.obstaculos) {
            modelo.obstaculos.clear();
        }
        
        iniciarJuego();
    }
}