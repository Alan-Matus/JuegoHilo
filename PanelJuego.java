import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class PanelJuego extends JPanel {
    private Modelo modelo;
    private Controlador controlador;
    
    private int scoreActual = 0; 
    private Image imgConejo;
    private Image imgPaisaje;
    private Image imgTronco; 
    
    // Ruta a tu carpeta
    private final String RUTA_IMAGENES = "C:/Users/alanm/OneDrive/Desktop/DinoGame/"; 

    public PanelJuego(Modelo modelo, Controlador controlador) {
        this.modelo = modelo;
        this.controlador = controlador;
        
        setLayout(null); 
        setBackground(new Color(178, 222, 245)); // Color azul cielo de fondo por defecto
        
        // Carga de imágenes (Fondo actualizado a .jpeg)
        try {
            imgPaisaje = ImageIO.read(new File(RUTA_IMAGENES + "paisaje.jpeg"));
        } catch (IOException e) {
            System.out.println("No se pudo cargar paisaje.jpeg por ImageIO, intentando método alterno...");
            imgPaisaje = new ImageIcon(RUTA_IMAGENES + "paisaje.jpeg").getImage();
        }

        try {
            imgTronco = ImageIO.read(new File(RUTA_IMAGENES + "tronco.png"));
        } catch (IOException e) {
            System.out.println("No se pudo cargar tronco.png por ImageIO, intentando método alterno...");
            imgTronco = new ImageIcon(RUTA_IMAGENES + "tronco.png").getImage();
        }

        // El conejo animado
        imgConejo = new ImageIcon(RUTA_IMAGENES + "conejo.gif").getImage();

        setFocusable(true);
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE || e.getKeyCode() == KeyEvent.VK_UP) {
                    controlador.saltar();
                }
            }
        });
        
        addHierarchyListener(e -> {
            if ((e.getChangeFlags() & HierarchyEvent.SHOWING_CHANGED) != 0 && isShowing()) {
                requestFocusInWindow();
            }
        });
    }

    public void actualizarScore(int score) {
        this.scoreActual = score;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;

        // ACTIVAR ANTIALIASING
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);

        // --- ESCALADO AUTOMÁTICO ---
        double scaleX = (double) getWidth() / 800.0;
        double scaleY = (double) getHeight() / 400.0;
        g2.scale(scaleX, scaleY);

        // 1. DIBUJAR PAISAJE DE FONDO (.jpeg)
        if (imgPaisaje != null && imgPaisaje.getWidth(null) > 0) {
            g2.drawImage(imgPaisaje, 0, 0, 800, 400, this);
        } else {
            g2.setColor(Color.RED);
            g2.setFont(new Font("Arial", Font.BOLD, 12));
            g2.drawString("⚠️ Archivo 'paisaje.jpeg' no detectado. Verifica el nombre o extensión.", 10, 40);
        }

        // 2. DIBUJAR TERRENO (LÍNEA VERDE ELIMINADA)
        // Se ha borrado el código que dibujaba la línea recta para aprovechar el suelo del propio paisaje

        // 3. DIBUJAR CONEJO ANIMADO (GIF)
        if (imgConejo != null && imgConejo.getWidth(null) > 0) {
            g2.drawImage(imgConejo, modelo.dinoX, modelo.dinoY, 50, 50, this);
        } else {
            g2.setColor(Color.BLUE);
            g2.fillRect(modelo.dinoX, modelo.dinoY, 50, 50);
        }

        // 4. DIBUJAR OBSTÁCULOS (Tronco)
        synchronized (modelo.obstaculos) {
            for (Rectangle r : modelo.obstaculos) {
                if (imgTronco != null && imgTronco.getWidth(null) > 0) {
                    g2.drawImage(imgTronco, r.x, r.y, r.width, r.height, this);
                } else {
                    g2.setColor(Color.RED);
                    g2.fillRect(r.x, r.y, r.width, r.height);
                }
            }
        }

        // 5. DIBUJAR SCORE
        g2.setFont(new Font("SansSerif", Font.BOLD, 28));
        g2.setColor(new Color(0, 0, 0, 100)); // Sombra del texto
        g2.drawString("Score: " + scoreActual, 602, 42);
        g2.setColor(Color.WHITE); // Texto principal
        g2.drawString("Score: " + scoreActual, 600, 40);

        // 6. MENSAJE GAME OVER EN PANTALLA
        if (!modelo.jActivo) {
            g2.setColor(new Color(214, 40, 40));
            g2.setFont(new Font("SansSerif", Font.BOLD, 60));
            g2.drawString("GAME OVER", 210, 190);
        }
    }
}