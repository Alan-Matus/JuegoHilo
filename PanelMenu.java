import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class PanelMenu extends JPanel {
    private JButton btnJugar, btnRanking, btnSalir;

    public PanelMenu(ActionListener iniciarJuegoAction, ActionListener rankingAction, ActionListener salirAction) {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(new Color(43, 45, 66)); // Fondo oscuro elegante para resaltar los elementos

        // --- MODIFICACIÓN DE TIPOGRAFÍA (Estilo más lúdico y llamativo) ---
        Font fuenteTitulo = new Font("Comic Sans MS", Font.BOLD, 52);
        Font fuenteBoton = new Font("Comic Sans MS", Font.BOLD, 22);

        // Título llamativo con color verde bosque brillante
        JLabel titulo = new JLabel("BIENVENIDO");
        titulo.setFont(fuenteTitulo);
        titulo.setForeground(new Color(76, 185, 99)); 
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Separador decorativo
        JPanel separador = new JPanel();
        separador.setBackground(new Color(76, 185, 99));
        separador.setMaximumSize(new Dimension(350, 4));
        separador.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Crear botones estilizados con el nuevo diseño redondo
        btnJugar = crearBotonRedondeado("JUGAR", fuenteBoton);
        btnRanking = crearBotonRedondeado("RANKING", fuenteBoton);
        btnSalir = crearBotonRedondeado("SALIR", fuenteBoton);

        // Asignar las acciones correspondientes
        btnJugar.addActionListener(iniciarJuegoAction);
        btnRanking.addActionListener(rankingAction);
        btnSalir.addActionListener(salirAction);

        // Distribución y espaciado en la pantalla
        add(Box.createVerticalGlue());
        add(titulo);
        add(Box.createRigidArea(new Dimension(0, 10)));
        add(separador);
        add(Box.createRigidArea(new Dimension(0, 40)));
        add(btnJugar);
        add(Box.createRigidArea(new Dimension(0, 20)));
        add(btnRanking);
        add(Box.createRigidArea(new Dimension(0, 20)));
        add(btnSalir);
        add(Box.createVerticalGlue());
    }

    // --- MODIFICACIÓN DE BOTONES (Esquinas redondeadas personalizadas) ---
    private JButton crearBotonRedondeado(String texto, Font fuente) {
        // Heredamos de JButton pero sobreescribimos el comportamiento gráfico
        JButton boton = new JButton(texto) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Pintar el fondo del botón con esquinas redondeadas (Arco de 25 píxeles)
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);
                
                g2.dispose();
                super.paintComponent(g); // Pinta el texto por encima
            }
        };

        boton.setFont(fuente);
        boton.setBackground(new Color(141, 153, 174));
        boton.setForeground(new Color(43, 45, 66));
        
        // Quitar los molestos bordes cuadrados grises por defecto de Swing
        boton.setContentAreaFilled(false); 
        boton.setFocusPainted(false);
        boton.setBorderPainted(false);
        
        boton.setAlignmentX(Component.CENTER_ALIGNMENT);
        boton.setMaximumSize(new Dimension(240, 50)); // Un poco más amplios para el estilo curvo
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Efectos visuales de animación sutil cuando pasas el mouse por encima (Hover)
        boton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) { 
                boton.setBackground(new Color(237, 242, 244)); // Se ilumina
            }
            @Override
            public void mouseExited(MouseEvent e) { 
                boton.setBackground(new Color(141, 153, 174)); // Vuelve al color original
            }
        });
        
        return boton;
    }
}