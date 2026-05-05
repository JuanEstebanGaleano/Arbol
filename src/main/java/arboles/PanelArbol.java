package arboles;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;

public class PanelArbol extends JPanel {

    private ArbolBinarioBusqueda arbol;

    public PanelArbol(ArbolBinarioBusqueda arbol) {
        this.arbol = arbol;
        setBackground(new Color(245, 245, 255));
        setBorder(BorderFactory.createTitledBorder("Árbol Binario de Búsqueda"));
    }

    public void setArbol(ArbolBinarioBusqueda arbol) {
        this.arbol = arbol;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (arbol == null || arbol.estaVacio()) {
            g.setColor(Color.GRAY);
            g.setFont(new Font("Arial", Font.ITALIC, 14));
            g.drawString("El árbol está vacío", getWidth() / 2 - 70, getHeight() / 2);
            return;
        }
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        dibujarNodo(g2, arbol.getRaiz(), getWidth() / 2, 40, getWidth() / 4);
    }

    private void dibujarNodo(Graphics2D g, Nodo nodo, int x, int y, int offset) {
        if (nodo == null) return;
        int radio = 22;
        if (nodo.izq != null) {
            int xHijo = x - offset;
            int yHijo = y + 70;
            g.setColor(new Color(80, 80, 200));
            g.setStroke(new BasicStroke(2));
            g.drawLine(x, y + radio, xHijo, yHijo - radio);
            dibujarNodo(g, nodo.izq, xHijo, yHijo, offset / 2);
        }
        if (nodo.der != null) {
            int xHijo = x + offset;
            int yHijo = y + 70;
            g.setColor(new Color(80, 80, 200));
            g.setStroke(new BasicStroke(2));
            g.drawLine(x, y + radio, xHijo, yHijo - radio);
            dibujarNodo(g, nodo.der, xHijo, yHijo, offset / 2);
        }
        g.setColor(new Color(100, 149, 237));
        g.fillOval(x - radio, y - radio, radio * 2, radio * 2);
        g.setColor(new Color(30, 30, 180));
        g.setStroke(new BasicStroke(2));
        g.drawOval(x - radio, y - radio, radio * 2, radio * 2);
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 13));
        FontMetrics fm = g.getFontMetrics();
        String texto = String.valueOf(nodo.dato);
        g.drawString(texto, x - fm.stringWidth(texto) / 2, y + fm.getAscent() / 2 - 2);
    }
}