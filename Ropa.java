package modelo;

/**
 * Asignatura: POO
 * Autor: Byron Villa
 * Fecha: 02/12/2026
 * Problema: Clasificar las donaciones de vestimenta por talla sin mezclar atributos de caducidad.
 * Como resolverlo:
 * Heredo directamente de Producto, llamo a super(...) en el constructor y sobrescribo
 * diasAlerta(), despachar() y toString() reutilizando el comportamiento base.
 */
public class Ropa extends Producto {
    private String talla;

    public Ropa(String codigo, String nombre, int stock, int stockMinimo, String talla) {
        super(codigo, nombre, stock, stockMinimo);
        this.talla = talla;
        System.out.println("    [2. Constructor Ropa] Talla registrada: " + this.talla);
    }

    @Override
    public int diasAlerta() {
        return super.diasAlerta() + 2;
    }

    @Override
    public boolean despachar(int cantidad) {
        boolean exito = super.despachar(cantidad);
        if (exito) {
            System.out.println("     [Control Textil] Prenda verificada en talla: " + talla);
        }
        return exito;
    }

    @Override
    public String toString() {
        return super.toString() + " | Talla: " + talla;
    }
}