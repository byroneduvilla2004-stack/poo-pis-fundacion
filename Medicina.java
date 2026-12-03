package modelo;

/**
 * Asignatura: POO
 * Autor: Byron Villa
 * Fecha: 02/12/2026
 * Problema: Especializar los productos perecibles para medicamentos que exigen mayor
 * anticipacion de alerta y control de cadena de frio.
 * Como resolverlo:
 * Heredo de ProductoPerecible, encadeno super(...) y sobrescribo diasAlerta(), despachar()
 * y toString() apoyandome en super.
 */
public class Medicina extends ProductoPerecible {
    private boolean requiereRefrigeracion;

    public Medicina(String codigo, String nombre, int stock, int stockMinimo, int diasParaCaducar, boolean requiereRefrigeracion) {
        super(codigo, nombre, stock, stockMinimo, diasParaCaducar);
        this.requiereRefrigeracion = requiereRefrigeracion;
        System.out.println("      [3. Constructor Medicina] Refrigeracion: " + (this.requiereRefrigeracion ? "Si (2-8 C)" : "No"));
    }

    @Override
    public int diasAlerta() {
        // Aumenta en 15 dias la alerta de ProductoPerecible (total 30 dias)
        return super.diasAlerta() + 15;
    }

    @Override
    public boolean despachar(int cantidad) {
        boolean exito = super.despachar(cantidad);
        if (exito && requiereRefrigeracion) {
            System.out.println("     [Protocolo Medico] Entregar en empaque termico refrigerado (2-8 C).");
        }
        return exito;
    }

    @Override
    public String toString() {
        return super.toString() + " | Cadena frio: " + (requiereRefrigeracion ? "Si" : "No");
    }
}