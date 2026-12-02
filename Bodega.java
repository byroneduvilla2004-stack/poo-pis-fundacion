package modelo;

import java.util.Arrays;

/**
 * Asignatura: POO
 * Autor: Byron Villa
 * Problema: Como gestionar el inventario con capacidad fija, registrar movimientos inmutables y evitar fuga de representacion.
 * Como resolverlo:
 * Uso un arreglo interno privado de Productos, registro cada operacion en Movimiento y devuelvo copias con Arrays.copyOf.
 */
public class Bodega {

    private int capacidadMaxima;
    private Producto[] inventario;
    private int cantidadProductos;
    private Movimiento[] historial;
    private int cantidadMovimientos;

    public Bodega(int capacidadMaxima) {
        if (capacidadMaxima <= 0) {
            throw new IllegalArgumentException("La capacidad de la bodega debe ser positiva.");
        }
        this.capacidadMaxima = capacidadMaxima;
        this.inventario = new Producto[capacidadMaxima];
        this.cantidadProductos = 0;
        this.historial = new Movimiento[100];
        this.cantidadMovimientos = 0;
    }

    // agrega un producto nuevo y registra su movimiento de ingreso
    public void agregarProducto(Producto producto, Donante donante) {
        if (producto == null) {
            throw new IllegalArgumentException("El producto no puede ser nulo.");
        }
        if (cantidadProductos >= capacidadMaxima) {
            throw new IllegalStateException("Bodega llena: capacidad maxima de " + capacidadMaxima + " alcanzada.");
        }
        inventario[cantidadProductos] = producto;
        cantidadProductos++;

        registrarMovimiento("INGRESO", producto.getCodigo(), producto.getCantidad(),
                "Aporte de " + donante.getNombre());
    }

    // busca el producto por codigo, descuenta unidades y registra el movimiento
    public void despacharProducto(String codigo, int cantidad, Beneficiario beneficiario) {
        Producto encontrado = buscarPorCodigo(codigo);
        if (encontrado == null) {
            throw new IllegalArgumentException("No existe un producto con codigo: " + codigo);
        }
        encontrado.despachar(cantidad);

        registrarMovimiento("DESPACHO", codigo, cantidad,
                "Entrega a " + beneficiario.getNombreFamilia() + " (CI: " + beneficiario.getCedulaEnmascarada() + ")");
    }

    // metodo dentro del paquete 'modelo' que si puede invocar el acceso de paquete de Beneficiario
    public void actualizarCensoFamiliar(Beneficiario beneficiario, int nuevosIntegrantes) {
        beneficiario.actualizarIntegrantes(nuevosIntegrantes);
    }

    private Producto buscarPorCodigo(String codigo) {
        for (int i = 0; i < cantidadProductos; i++) {
            if (inventario[i].getCodigo().equalsIgnoreCase(codigo)) {
                return inventario[i];
            }
        }
        return null;
    }

    private void registrarMovimiento(String tipo, String codigoProd, int cant, String detalle) {
        if (cantidadMovimientos < historial.length) {
            String idMov = "MOV-" + (cantidadMovimientos + 1);
            historial[cantidadMovimientos] = new Movimiento(idMov, tipo, codigoProd, cant, detalle);
            cantidadMovimientos++;
        }
    }

    // Sin el Arrays.copyOf. Nos devuelve la referencia directa
    public Producto[] getInventarioInseguro() {
        return inventario;
    }

    // Con el Arrays.copyOf. Nos devuelve una copia defensiva para proteger el arreglo interno
    public Producto[] getInventario() {
        return Arrays.copyOf(inventario, cantidadProductos);
    }

    public Movimiento[] getHistorial() {
        return Arrays.copyOf(historial, cantidadMovimientos);
    }

    public int getCantidadProductos() {
        return cantidadProductos;
    }
}