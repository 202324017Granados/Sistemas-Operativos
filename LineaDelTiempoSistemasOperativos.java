import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Línea del tiempo simple de la evolución de los Sistemas Operativos
 */
public class LineaDelTiempoSistemasOperativos extends JFrame {

    private final List<TimelineItem> items = new ArrayList<>();

    public LineaDelTiempoSistemasOperativos() {
        super("Línea del Tiempo | Sistemas Operativos");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(700, 500);
        setLocationRelativeTo(null);

        cargarDatos();
        initUI();
    }

    private void initUI() {
        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(Color.WHITE);

        JLabel title = new JLabel("Evolución histórica de los Sistemas Operativos", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setBorder(new EmptyBorder(20, 0, 20, 0));

        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBackground(Color.WHITE);

        for (TimelineItem it : items) {
            content.add(buildCard(it));
        }

        JScrollPane scroll = new JScrollPane(content);
        scroll.setBorder(null);

        root.add(title, BorderLayout.NORTH);
        root.add(scroll, BorderLayout.CENTER);
        setContentPane(root);
    }

    private JComponent buildCard(TimelineItem it) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBorder(new EmptyBorder(10, 10, 10, 10));
        card.setBackground(new Color(230, 240, 255));

        JLabel year = new JLabel(String.valueOf(it.year));
        year.setFont(new Font("Arial", Font.BOLD, 18));
        year.setForeground(new Color(0, 51, 102));

        JLabel heading = new JLabel(it.title);
        heading.setFont(new Font("Arial", Font.BOLD, 16));

        JTextArea desc = new JTextArea(it.description);
        desc.setLineWrap(true);
        desc.setWrapStyleWord(true);
        desc.setEditable(false);
        desc.setOpaque(false);

        JPanel head = new JPanel(new GridLayout(2,1));
        head.setOpaque(false);
        head.add(year);
        head.add(heading);

        card.add(head, BorderLayout.NORTH);
        card.add(desc, BorderLayout.CENTER);

        return card;
    }

    private void cargarDatos() {
        items.add(new TimelineItem(1969, "UNIX",
                "Creación de UNIX en Bell Labs, base de muchos sistemas posteriores."));
        items.add(new TimelineItem(1981, "MS-DOS",
                "Microsoft lanza MS-DOS, popular en computadoras personales."));
        items.add(new TimelineItem(1985, "Windows 1.0",
                "Primera versión gráfica de Windows sobre MS-DOS."));
        items.add(new TimelineItem(1991, "Linux",
                "Linus Torvalds crea el kernel Linux de código abierto."));
        items.add(new TimelineItem(2001, "Mac OS X",
                "Apple lanza Mac OS X basado en UNIX con interfaz Aqua."));
        items.add(new TimelineItem(2008, "Android",
                "Google lanza Android, sistema operativo móvil basado en Linux."));
        
         items.add(new TimelineItem(2015, "Windows 10",
                "Unificación de plataformas y mejoras de seguridad y rendimiento sobre NT."));
        items.add(new TimelineItem(2020, "Windows 11 y macOS Sequoia" , "Windows 11 continúa con actualizaciones en seguridad, productividad e integración con IA.\n" +
"Apple lanza macOS Sequoia con mejoras de rendimiento e inteligencia artificial integrada."));
         items.add(new TimelineItem(2021, "Windows 11",
                "Revisión visual y mejoras en seguridad, contenedores (WSL2) e integración moderna."));    }

    static class TimelineItem {
        int year; String title; String description;
        TimelineItem(int y, String t, String d) { year = y; title = t; description = d; }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LineaDelTiempoSistemasOperativos().setVisible(true));
    }
}
