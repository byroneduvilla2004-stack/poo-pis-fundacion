package modelo;

/**
 * Asignatura: POO
 * Autor: Byron Villa
 * Fecha: 02/12/2026
 * Problema: Diferenciar insumos de limpieza que requieren separacion fisica de los alimentos
 * cuando contienen quimicos o desinfectantes.
 * Como resolverlo:
 * Extiendo Producto incorporando el indicador esToxico y sobrescribo despachar() y toString()
 * para emitir advertencias de bioseguridad en bodega.
 */
public class ArticuloAseo extends Producto {
    private boolean esToxico;

    public ArticuloAseo(String codigo, String nombre, int stock, int stockMinimo, boolean esToxico) {
        super(codigo, nombre, stock, stockMinimo);
        this.esToxico = esToxico;
        System.out.println("    [2. Constructor ArticuloAseo] Quimico/Toxico: " + (this.esToxico ? "Si" : "No"));
    }

    @Override
    public int diasAlerta() {
        return super.diasAlerta() + 5;
    }

    @Override
    public boolean despachar(int cantidad) {
        boolean exito = super.despachar(cantidad);
        if (exito && esToxico) {
            System.out.println("     [Seguridad Bodega] ATENCION: Empacar separado de alimentos y medicinas.");
        }
        return exito;
    }

    @Override
    public String toString() {
        return super.toString() + " | Toxico: " + (esToxico ? "Si" : "No");
    }
}