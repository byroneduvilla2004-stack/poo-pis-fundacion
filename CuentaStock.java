package modelo;

/**
 * Asignatura: POO
 * Autor: Byron Villa
 * Problema: Como evitar que el stock de un producto quede en negativo o se despache mas de lo que hay.
 * Como resolverlo:
 * Encapsulo la cantidad en privado y valido cada ingreso o despacho lanzando excepcion si se rompe la regla.
 */
public class CuentaStock {

    // atributo privado para proteger la invariante (cantidad >= 0)
    private int cantidad;

    public CuentaStock(int cantidadInicial) {
        if (cantidadInicial < 0) {
            throw new IllegalArgumentException("El stock inicial no puede ser negativo.");
        }
        this.cantidad = cantidadInicial;
    }

    // suma unidades solo si el monto es mayor a cero
    public void ingresar(int monto) {
        if (monto <= 0) {
            throw new IllegalArgumentException("No se puede ingresar una cantidad negativa o cero: " + monto);
        }
        this.cantidad += monto;
    }

    // resta unidades verificando que alcance el stock disponible
    public void despachar(int monto) {
        if (monto <= 0) {
            throw new IllegalArgumentException("La cantidad a despachar debe ser mayor a cero.");
        }
        if (monto > this.cantidad) {
            throw new IllegalArgumentException("Stock insuficiente: disponible " + this.cantidad + ", solicitado " + monto);
        }
        this.cantidad -= monto;
    }

    public int getCantidad() {
        return cantidad;
    }
}