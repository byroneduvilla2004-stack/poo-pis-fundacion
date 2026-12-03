package modelo;

/**
 * Asignatura: POO
 * Autor: Byron Villa
 * Fecha: 02/12/2026
 * Problema: Gestionar alimentos e insumos con fecha de vencimiento aplicando rotacion FEFO.
 * Como resolverlo:
 * Extiendo Producto, encadeno super(...) en el constructor y sobrescribo diasAlerta(),
 * despachar() y toString() reutilizando la logica del padre con super.
 */
public class ProductoPerecible extends Producto {
    private int diasParaCaducar;

    public ProductoPerecible(String codigo, String nombre, int stock, int stockMinimo, int diasParaCaducar) {
        super(codigo, nombre, stock, stockMinimo);
        this.diasParaCaducar = diasParaCaducar;
        System.out.println("    [2. Constructor ProductoPerecible] Caducidad asignada: " + this.diasParaCaducar + " dias");
    }

    public int getDiasParaCaducar() {
        return diasParaCaducar;
    }

    @Override
    public int diasAlerta() {
        // Reutiliza la alerta base del padre (5) y suma 10 dias para control de alimentos
        return super.diasAlerta() + 10;
    }

    @Override
    public boolean despachar(int cantidad) {
        if (diasParaCaducar <= 0) {
            throw new IllegalArgumentException("BLOQUEADO: El producto perecible " + nombre + " ya esta caducado.");
        }
        boolean exito = super.despachar(cantidad);
        if (exito) {
            System.out.println("     [Rotacion FEFO] Despachado con " + diasParaCaducar + " dias vigentes antes de vencer.");
        }
        return exito;
    }

    @Override
    public String toString() {
        return super.toString() + " | Vence en: " + diasParaCaducar + " dias | Alerta: " + diasAlerta() + " dias";
    }
}