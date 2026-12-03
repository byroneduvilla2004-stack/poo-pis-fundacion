package modelo;

/**
 * Asignatura: POO
 * Autor: Byron Villa
 * Fecha: 02/12/2026
 * Problema: Definir la clase base del inventario de la Fundacion Una Familia de Familias
 * con encapsulacion, sobrecarga de constructores y metodos base sobrescribibles.
 * Como resolverlo:
 * Declaro atributos protected para compartirlos con las subclases, sobrecargo constructores
 * con this(...) y defino diasAlerta(), despachar() y toString() como base polimorfica.
 */
public class Producto {
    protected String codigo;
    protected String nombre;
    protected int stock;
    protected int stockMinimo;

    // Sobrecarga de constructor 1: delega con this(...) asignando stock minimo por defecto
    public Producto(String codigo, String nombre, int stock) {
        this(codigo, nombre, stock, 5);
    }

    // Sobrecarga de constructor 2: constructor principal
    public Producto(String codigo, String nombre, int stock, int stockMinimo) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.stock = Math.max(0, stock);
        this.stockMinimo = Math.max(1, stockMinimo);
        System.out.println("  [1. Constructor Producto] Inicializado: " + this.codigo + " - " + this.nombre);
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getStock() {
        return stock;
    }

    // Metodo base sobrescribible para dias de alerta preventiva
    public int diasAlerta() {
        return 5;
    }

    // Metodo base sobrescribible para despachar unidades validando saldo
    public boolean despachar(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad a despachar debe ser mayor a cero.");
        }
        if (cantidad > stock) {
            throw new IllegalArgumentException("Stock insuficiente para " + nombre + " (disponible: " + stock + ").");
        }
        stock -= cantidad;
        System.out.println("  -> [Despacho Base] " + nombre + ": -" + cantidad + " u. | Stock restante: " + stock);
        if (stock <= stockMinimo) {
            System.out.println("     [AVISO STOCK MINIMO] El producto " + codigo + " quedo en " + stock + " unidades.");
        }
        return true;
    }

    // Polimorfismo estatico (sobrecarga): despachar asignando familia beneficiaria
    public boolean despachar(int cantidad, String familiaBeneficiaria) {
        boolean exito = despachar(cantidad);
        if (exito) {
            System.out.println("     [Beneficiario] Entregado a: " + familiaBeneficiaria);
        }
        return exito;
    }

    @Override
    public String toString() {
        return "[" + codigo + "] " + nombre + " | Stock: " + stock + " u.";
    }
}