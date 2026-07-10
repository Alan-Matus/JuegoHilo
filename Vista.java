import javax.swing.*;
import java.awt.*;

public class Vista extends JFrame {
    private Modelo modelo;
    private Controlador controlador;
    private CardLayout gestorTarjetas = new CardLayout();
    private JPanel contenedorPrincipal = new JPanel(gestorTarjetas);
    
    private PanelJuego panelJuego;
    private PanelMenu panelMenu;
    private PanelRanking panelRanking;
    private GestorRanking gestorRanking;

    public Vista() {
        modelo = new Modelo();
        controlador = new Controlador(modelo, this);
        gestorRanking = new GestorRanking();

        setTitle("DINOSAURIO DE GOOGLE, RABBIT DELUX EDITION");
        setSize(800, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // inicializar paneles
        panelJuego = new PanelJuego(modelo, controlador);
        
        // Panel de ranking con acción para volver al menú
        panelRanking = new PanelRanking(gestorRanking, () -> {
            gestorTarjetas.show(contenedorPrincipal, "MENU");
        });

        // Panel de menú con las 3 acciones completas
        panelMenu = new PanelMenu(
            e -> { 
                gestorTarjetas.show(contenedorPrincipal, "JUEGO"); 
                modelo.jActivo = true;
                controlador.iniciarJuego(); 
                panelJuego.requestFocusInWindow(); // Asegura el foco para el teclado
            }, 
            e -> {
                panelRanking.actualizarRankingVisual(); // Cargar datos antes de mostrar
                gestorTarjetas.show(contenedorPrincipal, "RANKING");
            },
            e -> System.exit(0)
        );

        contenedorPrincipal.add(panelMenu, "MENU");
        contenedorPrincipal.add(panelJuego, "JUEGO");
        contenedorPrincipal.add(panelRanking, "RANKING");

        add(contenedorPrincipal);
        gestorTarjetas.show(contenedorPrincipal, "MENU");
        setVisible(true);
    }

    public void regresarAlMenu() {
        gestorTarjetas.show(contenedorPrincipal, "MENU");
    }

    public void repintarJuego() { 
        panelJuego.repaint(); 
    }
    
    public void actualizarScore(int s) { 
        panelJuego.actualizarScore(s); 
    }
    
    public void mostrarGameOver() {
        // Guardar el puntaje automáticamente antes de preguntar
        gestorRanking.guardarPuntaje(modelo.score);
        
        Object[] opciones = {"Reintentar", "Volver al menú"};
        int res = JOptionPane.showOptionDialog(this, "Chocaste, ¿Que deseas hacer?", "GAME OVER", 
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE, null, opciones, opciones[0]);
        
        if (res == JOptionPane.YES_OPTION) {
            controlador.reiniciarJuego();
            panelJuego.requestFocusInWindow();
        } else {
            regresarAlMenu();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Vista());
    }
}