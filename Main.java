// Asignatura: POO
// Autor: Byron Villa
// Problema: como probar todos los casos del deber integrador en consola (polimorfismo de librerias Java, sobrecarga, interfaces y casos de control)
// Como resolverlo: armo el main con pruebas ordenadas para verificar que el sistema responda bien con datos normales y tambien cuando le metemos errores a proposito

package app;

import modelo.Alimento;
import modelo.Medicina;
import modelo.ResumenInventario;
import modelo.Ropa;
import servicio.Inventario;
import java.awt.Graphics;
import java.awt.image.BufferedImage;

public class Main {
    public static void main(String[] args) {

        Inventario gestor = new Inventario();

        // creo objetos de distintas subclases de Producto
        Alimento arroz = new Alimento("ALI-01", "Quintal de Arroz", 12, 15, 4);
        Medicina paracetamol = new Medicina("MED-01", "Paracetamol 500mg", 8, 10, false, 25);
        Ropa chompa = new Ropa("ROP-01", "Chompa termica infantil", 30, 10, "M");

        gestor.agregarProducto(arroz);
        gestor.agregarProducto(paracetamol);
        gestor.agregarProducto(chompa);

        System.out.println(" 1. PRUEBA DE SOBRECARGA DE METODOS (REGISTRAR ENTRADA");
        arroz.registrarEntrada(5); // version 1: solo cantidad
        System.out.println("Stock de arroz luego de entrada simple: " + arroz.consultarStockActual() + " uds.");
        paracetamol.registrarEntrada(10, "Donacion Cruz Roja Quito"); // version 2: cantidad + motivo

        System.out.println(" 2. POLIMORFISMO Y ENLACE DINAMICO (toString Y PRIORIDADES)");
        gestor.mostrarReportePolimorfico();

        System.out.println("3. POLIMORFISMO EN LIBRERIA SWING (paintComponent) ");
        ResumenInventario panel = new ResumenInventario(gestor.getListaProductos().size());
        BufferedImage lienzo = new BufferedImage(300, 120, BufferedImage.TYPE_INT_RGB);
        Graphics g = lienzo.getGraphics();
        panel.paint(g); // JComponent llama polimorficamente a paintComponent(g)

        System.out.println(" 4. PRUEBA DE CONTRATOS (INTERFACES Y CASOS DE CONTROL)");
        // caso valido: retirar 10 unidades de arroz
        gestor.procesarSalidaPorContrato(arroz, 10);
        // caso de control 1: intentar retirar mas de lo que hay en stock
        gestor.procesarSalidaPorContrato(paracetamol, 50);
        // caso de control 2: intentar retirar cantidad negativa (dispara excepcion controlada)
        gestor.procesarSalidaPorContrato(chompa, -3);

        System.out.println();
        gestor.revisarAlertasUrgentes("bodega@unafamiliadefamilias.org");
    }
}