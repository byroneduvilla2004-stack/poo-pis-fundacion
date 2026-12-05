// Asignatura: POO
// Autor: Byron Villa
// Problema: como registrar ropa o cobijas donadas que no caducan pero igual deben controlarse en el inventairo
// Como resolverlo: heredo de Producto sin implementar Notificable porque la ropa no se daña por fecha, solo controlo la talla y el stock minimo

package modelo;

public class Ropa extends Producto {

    private String talla;

    public Ropa(String codigo, String nombre, int stock, int stockMinimo, String talla) {
        super(codigo, nombre, stock, stockMinimo);
        this.talla = talla;
    }

    @Override
    public String calcularPrioridadEntrega() {
        if (necesitaReposicion()) {
            return "MEDIA (pocas prendas en bodega, pedir donacion)";
        }
        return "BAJA (producto no perecible, talla " + talla + ")";
    }

    @Override
    public String toString() {
        return super.toString() + " | Tipo: Ropa | Talla: " + talla;
    }
}