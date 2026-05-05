package arboles;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class VentanaPrincipal extends JFrame {

    private ArbolBinarioBusqueda arbol;
    private PanelArbol panelArbol;
    private JTextArea areaResultado;
    private JTextField txtDato;

    private static final int[] DATOS_INICIALES = {50, 30, 70, 20, 40, 60, 80, 10, 25, 35, 45};

    public VentanaPrincipal() {
        arbol = new ArbolBinarioBusqueda();
        cargarDatosIniciales();
        initUI();
    }

    private void cargarDatosIniciales() {
        for (int d : DATOS_INICIALES) arbol.agregar(d);
    }

    private void initUI() {
        setTitle("Árbol Binario de Búsqueda - Visualizador");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));
        getContentPane().setBackground(new Color(235, 235, 250));

        JLabel lblBanner = new JLabel(
                "<html><center><b>Datos precargados:</b> 50, 30, 70, 20, 40, 60, 80, 10, 25, 35, 45</center></html>"
        );
        lblBanner.setFont(new Font("Arial", Font.PLAIN, 12));
        lblBanner.setBackground(new Color(200, 230, 255));
        lblBanner.setOpaque(true);
        lblBanner.setBorder(new EmptyBorder(5, 10, 5, 10));
        lblBanner.setHorizontalAlignment(SwingConstants.CENTER);
        add(lblBanner, BorderLayout.NORTH);

        JPanel panelControles = new JPanel();
        panelControles.setLayout(new BoxLayout(panelControles, BoxLayout.Y_AXIS));
        panelControles.setBackground(new Color(220, 220, 240));
        panelControles.setBorder(new EmptyBorder(10, 8, 10, 8));

        JPanel panelInput = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 0));
        panelInput.setBackground(new Color(220, 220, 240));
        panelInput.setMaximumSize(new Dimension(210, 36));
        JLabel lblDatoLbl = new JLabel("Dato:");
        lblDatoLbl.setFont(new Font("Arial", Font.BOLD, 12));
        panelInput.add(lblDatoLbl);
        txtDato = new JTextField(8);
        txtDato.setFont(new Font("Arial", Font.PLAIN, 13));
        panelInput.add(txtDato);
        panelControles.add(panelInput);
        panelControles.add(Box.createVerticalStrut(8));

        addSep(panelControles, "── Operaciones ──");
        for (String t : new String[]{"Agregar dato","Eliminar dato","Existe dato","Obtener Nivel"})
            addBtn(panelControles, t, new Color(100, 100, 200));

        panelControles.add(Box.createVerticalStrut(8));

        addSep(panelControles, "── Info del Árbol ──");
        for (String t : new String[]{"Obtener Peso","Obtener Altura","Contar Hojas",
                "Obtener Menor","Obtener Mayor","Obtener Nodo Mayor","Obtener Nodo Menor","Está Vacío"})
            addBtn(panelControles, t, new Color(70, 120, 185));

        panelControles.add(Box.createVerticalStrut(8));

        addSep(panelControles, "──── Recorridos ────");
        for (String t : new String[]{"Inorden","Postorden","Preorden","Imprimir Amplitud"})
            addBtn(panelControles, t, new Color(50, 135, 110));

        panelControles.add(Box.createVerticalStrut(12));

        addSep(panelControles, "──── Gestión ────");
        addBtn(panelControles, "Borrar Árbol",            new Color(180, 50, 50));
        addBtn(panelControles, "Restaurar Datos Iniciales", new Color(50, 140, 60));

        panelControles.add(Box.createVerticalStrut(10));

        JScrollPane scrollLateral = new JScrollPane(panelControles,
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollLateral.setPreferredSize(new Dimension(215, 100));
        scrollLateral.getVerticalScrollBar().setUnitIncrement(12);
        scrollLateral.setBorder(null);

        panelArbol = new PanelArbol(arbol);
        panelArbol.setPreferredSize(new Dimension(640, 440));

        areaResultado = new JTextArea(5, 50);
        areaResultado.setEditable(false);
        areaResultado.setFont(new Font("Monospaced", Font.PLAIN, 13));
        areaResultado.setBackground(new Color(28, 28, 28));
        areaResultado.setForeground(new Color(160, 255, 160));
        areaResultado.setBorder(new EmptyBorder(8, 10, 8, 10));
        JScrollPane scrollRes = new JScrollPane(areaResultado);
        scrollRes.setBorder(BorderFactory.createTitledBorder("Resultado"));
        scrollRes.setPreferredSize(new Dimension(100, 110));

        add(scrollLateral, BorderLayout.WEST);
        add(panelArbol,    BorderLayout.CENTER);
        add(scrollRes,     BorderLayout.SOUTH);

        setSize(970, 720);
        setLocationRelativeTo(null);
    }

    private void addSep(JPanel p, String texto) {
        JLabel lbl = new JLabel(texto);
        lbl.setFont(new Font("Arial", Font.PLAIN, 11));
        lbl.setForeground(new Color(70, 70, 120));
        lbl.setAlignmentX(Component.CENTER_ALIGNMENT);
        p.add(lbl);
        p.add(Box.createVerticalStrut(4));
    }

    private void addBtn(JPanel p, String texto, Color color) {
        JButton btn = new JButton(texto);
        btn.setMaximumSize(new Dimension(198, 30));
        btn.setPreferredSize(new Dimension(198, 30));
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Arial", Font.PLAIN, 12));
        btn.addActionListener(e -> ejecutarAccion(texto));
        p.add(btn);
        p.add(Box.createVerticalStrut(4));
    }

    private boolean requiereDato(String a) {
        return a.equals("Agregar dato") || a.equals("Eliminar dato")
                || a.equals("Existe dato")  || a.equals("Obtener Nivel");
    }

    private void ejecutarAccion(String accion) {
        try {
            int dato = 0;
            if (requiereDato(accion)) {
                String txt = txtDato.getText().trim();
                if (txt.isEmpty()) {
                    mostrar("⚠ Escribe un número en el campo 'Dato' para usar: " + accion);
                    txtDato.requestFocus();
                    return;
                }
                dato = Integer.parseInt(txt);
            }

            switch (accion) {
                case "Agregar dato":
                    arbol.agregar(dato);
                    mostrar("✔ Dato " + dato + " agregado.");
                    break;
                case "Eliminar dato":
                    arbol.eliminar(dato);
                    mostrar("✔ Dato " + dato + " eliminado.");
                    break;
                case "Existe dato":
                    mostrar("¿Existe " + dato + "? → " + (arbol.existe(dato) ? "SÍ ✔" : "NO ✘"));
                    break;
                case "Obtener Nivel":
                    int niv = arbol.obtenerNivel(dato);
                    mostrar(niv == -1
                            ? "El dato " + dato + " no se encontró en el árbol."
                            : "Nivel del dato " + dato + ": " +niv);
                    break;
                case "Obtener Peso":
                    mostrar("Peso (total nodos): " + arbol.obtenerPeso());
                    break;
                case "Obtener Altura":
                    mostrar("Altura del árbol: " + arbol.obtenerAltura());
                    break;
                case "Contar Hojas":
                    mostrar("Número de hojas: " + arbol.contarHojas());
                    break;
                case "Obtener Menor":
                    mostrar("Valor menor: " + arbol.obtenerMenor());
                    break;
                case "Obtener Mayor":
                    mostrar("Valor mayor: " + arbol.obtenerNodoMayor());
                    break;
                case "Obtener Nodo Mayor":
                    mostrar("Nodo Mayor: " + arbol.obtenerNodoMayor());
                    break;
                case "Obtener Nodo Menor":
                    mostrar("Nodo Menor: " + arbol.obtenerNodoMenor());
                    break;
                case "Está Vacío":
                    mostrar("¿Está vacío? → " + (arbol.estaVacio() ? "SÍ" : "NO"));
                    break;
                case "Inorden":
                    mostrar("Inorden:    " + arbol.inorden());
                    break;
                case "Postorden":
                    mostrar("Postorden:  " + arbol.postorden());
                    break;
                case "Preorden":
                    mostrar("Preorden:   " + arbol.preorden());
                    break;
                case "Imprimir Amplitud":
                    mostrar("Amplitud (BFS): " + arbol.imprimirAmplitud());
                    break;
                case "Borrar Árbol":
                    int ok = JOptionPane.showConfirmDialog(this,
                            "¿Seguro que deseas borrar todo el árbol?",
                            "Confirmar borrado", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
                    if (ok == JOptionPane.YES_OPTION) {
                        arbol.borrarArbol();
                        mostrar("✔ Árbol borrado.");
                    }
                    break;
                case "Restaurar Datos Iniciales":
                    arbol.borrarArbol();
                    cargarDatosIniciales();
                    mostrar("✔ Árbol restaurado: 50, 30, 70, 20, 40, 60, 80, 10, 25, 35, 45");
                    break;
            }
            panelArbol.setArbol(arbol);

        } catch (NumberFormatException ex) {
            mostrar("⚠ Valor inválido. Ingresa solo números enteros.");
        } catch (RuntimeException ex) {
            mostrar("⚠ " + ex.getMessage());
        }
    }

    private void mostrar(String msg) {
        areaResultado.setText(msg);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VentanaPrincipal().setVisible(true));
    }
}