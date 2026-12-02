package modelo;

/**
 * Asignatura: POO
 * Autor: Byron Villa
 * Problema: Como asegurar que el historial de ingresos y despachos no pueda alterarse despues de registrarse.
 * Como resolverlo:
 * Implemento una clase final e inmutable con todos sus atributos private final y sin ningun setter.
 */
public final class Movimiento {

    private final String idMovimiento;
    private final String tipo;
    private final String codigoProducto;
    private final int cantidad;
    private final String detalle;

    public Movimiento(String idMovimiento, String tipo, String codigoProducto, int cantidad, String detalle) {
        this.idMovimiento = idMovimiento;
        this.tipo = tipo;
        this.codigoProducto = codigoProducto;
        this.cantidad = cantidad;
        this.detalle = detalle;
    }

    public String getIdMovimiento() {
        return idMovimiento;
    }

    public String getTipo() {
        return tipo;
    }

    public String getCodigoProducto() {
        return codigoProducto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public String getDetalle() {
        return detalle;
    }

    @Override
    public String toString() {
        return idMovimiento + " | " + tipo + " | Prod: " + codigoProducto + " | Cant: " + cantidad + " | " + detalle;
    }
}