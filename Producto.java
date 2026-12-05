// Asignatura: POO
// Autor: Byron Villa
// Problema: como evitar repetir codigo en todos los productos de la fundacion y obligar a que cada uno calcule su propia prioridad de entrega
// Como resolverlo: armo una clase abstracta Producto que implementa Inventariable, tiene metodos sobrecargados para registrar entradas y deja abstracto el calculo de prioridad

package modelo;

import contrato.Inventariable;

public abstract class Producto implements Inventariable {

    // atributos protegidos para que las clases hijas los puedan usar directo
    protected String codigo;
    protected String nombre;
    protected int stock;
    protected int stockMinimo;

    public Producto(String codigo, String nombre, int stock, int stockMinimo) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.stock = stock;
        this.stockMinimo = stockMinimo;
    }

    // implementacion del metodo de la interfaz Inventariable
    @Override
    public void registrarEntrada(int cantidad) throws IllegalArgumentException {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("la cantidad a ingresar debe ser mayor a cero");
        }
        this.stock += cantidad;
    }

    // sobrecarga de metodo: mismo nombre pero recibe tambien una observacion
    public void registrarEntrada(int cantidad, String observacion) throws IllegalArgumentException {
        registrarEntrada(cantidad);
        System.out.println("Ingreso registrado [" + nombre + "]: +" + cantidad + " uds. Motivo: " + observacion);
    }

    @Override
    public boolean retirarStock(int cantidad) throws IllegalArgumentException {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("no se puede retirar cero o cantidades negativas");
        }
        if (cantidad > this.stock) {
            return false; // no alcanza lo que hay en bodega
        }
        this.stock -= cantidad;
        return true;
    }

    @Override
    public int consultarStockActual() {
        return this.stock;
    }

    @Override
    public boolean necesitaReposicion() {
        return this.stock <= this.stockMinimo;
    }

    // metodo abstracto para que cada subclase lo sobrescriba a su manera
    public abstract String calcularPrioridadEntrega();

    public String getNombre() {
        return nombre;
    }

    // sobrescritura del metodo toString de la clase Object de Java
    @Override
    public String toString() {
        return "[" + codigo + "] " + nombre + " | Stock: " + stock + " uds (Min: " + stockMinimo + ")";
    }
}