// Asignatura: POO
// Autor: Byron Villa
// Problema: como demostrar el polimorfismo real de las librerias graficas Swing de Java que pide la parte 1 del deber
// Como resolverlo: extiendo JPanel y sobrescribo paintComponent(Graphics) para que Java llame automaticamente a mi dibujo cuando se pinta el componente

package modelo;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Graphics;

public class ResumenInventario extends JPanel {

    private int totalProductos;

    public ResumenInventario(int totalProductos) {
        this.totalProductos = totalProductos;
    }

    // sobrescritura del metodo de JComponent en la libreria javax.swing
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(new Color(45, 85, 130));
        g.fillRect(10, 10, 260, 80);
        g.setColor(Color.WHITE);
        g.drawString("Fundacion Una Familia de Familias", 20, 35);
        g.drawString("Productos activos en memoria: " + totalProductos, 20, 60);
        System.out.println("[Swing Polimorfismo] paintComponent(Graphics) ejecutado -> Productos dibujados: " + totalProductos);
    }
}