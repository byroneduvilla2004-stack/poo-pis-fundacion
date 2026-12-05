// Asignatura: POO
// Autor: Byron Villa
// Problema: como manejar todos los productos juntos en una sola lista usando polimorfismo e interfaces sin depender de clases fijas
// Como resolverlo: creo un gestor que recibe referencias de tipo Producto, Inventariable y Notificable para procesar entregas y alertas de forma general

package servicio;

import contrato.Inventariable;
import contrato.Notificable;
import modelo.Producto;
import java.util.ArrayList;
import java.util.List;

public class Inventario {

    private List<Producto> listaProductos = new ArrayList<>();

    public void agregarProducto(Producto producto) {
        listaProductos.add(producto);
    }

    public List<Producto> getListaProductos() {
        return listaProductos;
    }

    // aca se ve el enlace dinamico: cada objeto ejecuta su propia version de toString y calcularPrioridadEntrega
    public void mostrarReportePolimorfico() {
        System.out.println("--- REPORTE GENERAL DE INVENTARIO (ENLACE DINAMICO) ---");
        for (Producto p : listaProductos) {
            System.out.println(p.toString()); // Java llama al toString sobrescrito de cada subclase
            System.out.println("   -> Prioridad de entrega: " + p.calcularPrioridadEntrega());
        }
    }

    // metodo que trabaja directo contra la interfaz Inventariable (separa el que del como)
    public void procesarSalidaPorContrato(Inventariable item, int cantidad) {
        try {
            boolean exito = item.retirarStock(cantidad);
            if (exito) {
                System.out.println("Salida aprobada de " + cantidad + " uds. Stock restante: " + item.consultarStockActual());
            } else {
                System.out.println("Salida rechazada: stock insuficiente (disponible: " + item.consultarStockActual() + ").");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error controlado por contrato: " + e.getMessage());
        }
    }

    // metodo que filtra solo los objetos que cumplen el contrato Notificable
    public void revisarAlertasUrgentes(String correoResponsable) {
        System.out.println("--- REVISION DE ALERTAS URGENTES (INTERFAZ NOTIFICABLE) ---");
        for (Producto p : listaProductos) {
            if (p instanceof Notificable) {
                Notificable aviso = (Notificable) p;
                if (aviso.requiereAtencionUrgente()) {
                    aviso.enviarNotificacion(correoResponsable);
                }
            }
        }
    }
}