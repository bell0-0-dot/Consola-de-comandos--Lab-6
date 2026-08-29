package cmd;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class ConsolaGUI extends JFrame {

    private static final Color FONDO = new Color(12, 12, 12);
    private static final Color TEXTO = new Color(220, 220, 220);
    private static final Font FUENTE = new Font("Consolas", Font.PLAIN, 14);

    private JTextArea salida;
    private JTextField entrada;
    private JLabel etiquetaPrompt;
    private String rutaActual;

    public ConsolaGUI() {
        super("Simulador de Consola de Comandos");
        rutaActual = "C:\\ConsolaSimulada";
        armarVentana();
    }

    private void armarVentana() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(820, 520);
        setMinimumSize(new Dimension(700, 450));
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(FONDO);

        salida = new JTextArea();
        salida.setEditable(false);
        salida.setBackground(FONDO);
        salida.setForeground(TEXTO);
        salida.setFont(FUENTE);
        salida.setLineWrap(true);
        salida.setWrapStyleWord(true);
        salida.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));

        JScrollPane scroll = new JScrollPane(salida);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(FONDO);
        add(scroll, BorderLayout.CENTER);

        etiquetaPrompt = new JLabel(rutaActual + ">");
        etiquetaPrompt.setForeground(TEXTO);
        etiquetaPrompt.setFont(FUENTE);

        entrada = new JTextField();
        entrada.setBackground(FONDO);
        entrada.setForeground(TEXTO);
        entrada.setCaretColor(TEXTO);
        entrada.setFont(FUENTE);
        entrada.setBorder(null);
        entrada.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evento) {
                leerEntrada();
            }
        });

        JPanel panelEntrada = new JPanel(new BorderLayout());
        panelEntrada.setBackground(FONDO);
        panelEntrada.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));
        panelEntrada.add(etiquetaPrompt, BorderLayout.WEST);
        panelEntrada.add(entrada, BorderLayout.CENTER);
        add(panelEntrada, BorderLayout.SOUTH);
    }

    public void mostrarVentana() {
        setVisible(true);
        entrada.requestFocusInWindow();
    }

    private void leerEntrada() {
        String comando = entrada.getText().trim();
        salida.append(etiquetaPrompt.getText() + comando + "\n");
        if (comando.length() > 0) {
            String resultado = procesar(comando);
            if (resultado.length() > 0) {
                salida.append(resultado + "\n");
            }
        }
        entrada.setText("");
        salida.setCaretPosition(salida.getDocument().getLength());
        entrada.requestFocusInWindow();
    }

    private String procesar(String comando) {
        return "'" + comando + "' no se reconoce como un comando interno o externo.";
    }

    public void setPrompt(String ruta) {
        rutaActual = ruta;
        etiquetaPrompt.setText(rutaActual + ">");
    }
}
