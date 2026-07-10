import javax.swing.*;
import java.awt.*;
import java.util.List;

public class PanelRanking extends JPanel {
    private GestorRanking gestorRanking;
    private JPanel panelLista;

    public PanelRanking(GestorRanking gestorRanking, Runnable accionVolver) {
        this.gestorRanking = gestorRanking;
        
        setLayout(new BorderLayout());
        setBackground(new Color(43, 45, 66)); // Mismo fondo elegante

        // Título
        JLabel titulo = new JLabel("TOP 5 PUNTAJES");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 40));
        titulo.setForeground(Color.WHITE);
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        titulo.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        add(titulo, BorderLayout.NORTH);

        // Panel central para los puntajes
        panelLista = new JPanel();
        panelLista.setLayout(new BoxLayout(panelLista, BoxLayout.Y_AXIS));
        panelLista.setBackground(new Color(43, 45, 66));
        add(panelLista, BorderLayout.CENTER);

        // Botón Volver
        JButton btnVolver = new JButton("VOLVER AL MENÚ");
        btnVolver.setFont(new Font("SansSerif", Font.BOLD, 20));
        btnVolver.setBackground(new Color(141, 153, 174));
        btnVolver.setForeground(new Color(43, 45, 66));
        btnVolver.setFocusPainted(false);
        btnVolver.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnVolver.addActionListener(e -> accionVolver.run());
        
        JPanel panelInferior = new JPanel();
        panelInferior.setBackground(new Color(43, 45, 66));
        panelInferior.add(btnVolver);
        add(panelInferior, BorderLayout.SOUTH);
    }

    // Este método se llamará cada vez que entremos a la pantalla para refrescar los datos
    public void actualizarRankingVisual() {
        panelLista.removeAll();
        List<Integer> topScores = gestorRanking.obtenerTopPuntajes();
        
        if (topScores.isEmpty()) {
            agregarEtiquetaPuntaje("Aún no hay partidas jugadas.");
        } else {
            for (int i = 0; i < topScores.size(); i++) {
                agregarEtiquetaPuntaje((i + 1) + ".- " + topScores.get(i) + " pts");
            }
        }
        
        panelLista.revalidate();
        panelLista.repaint();
    }

    private void agregarEtiquetaPuntaje(String texto) {
        JLabel lbl = new JLabel(texto);
        lbl.setFont(new Font("SansSerif", Font.BOLD, 24));
        lbl.setForeground(new Color(237, 242, 244));
        lbl.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelLista.add(lbl);
        panelLista.add(Box.createRigidArea(new Dimension(0, 10)));
    }
}