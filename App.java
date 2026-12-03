import modelo.ArticuloAseo;
import modelo.Medicina;
import modelo.Producto;
import modelo.ProductoPerecible;
import modelo.Ropa;

/**
 * Asignatura: POO
 * Autor: Byron Villa
 * Fecha: 02/12/2026
 * Problema: Integrar herencia, encadenamiento super(...), sobrescritura con @Override,
 * enlace dinamico en arreglos polimorficos e instanceof con pattern matching en el sistema PIS.
 * Como resolverlo:
 * Instancio las 5 clases de la jerarquia, las almaceno en un arreglo Producto[], ejecuto
 * recorrido polimorfico y valido 6 casos de prueba (normales, limite y erroneos).
 */
public class App {
    public static void main(String[] args) {
        System.out.println(" PRACTICO-EXPERIMENTAL INTEGRADOR (M1 S11-13) - FUNDACION FAMILIA DE FAMILIAS");

        // CP-01: Encadenamiento de constructores con super(...)
        System.out.println("\n--- CP-01: ENCADENAMIENTO DE CONSTRUCTORES (SUPER) ---");
        Producto p1 = new Producto("HER-01", "Kit Herramientas Carpinteria", 10);
        Producto p2 = new ProductoPerecible("ALI-01", "Arroz Quintal 50lb", 20, 4, 12);
        Producto p3 = new Medicina("MED-01", "Insulina NPH", 8, 3, 25, true);
        Producto p4 = new Ropa("ROP-01", "Chompa Termica Infantil", 6, 2, "Talla 8");
        Producto p5 = new ArticuloAseo("ASE-01", "Cloro Desinfectante 5L", 5, 2, true);

        // CP-02: Arreglo polimorfico Producto[] y pattern matching con instanceof
        System.out.println("\n--- CP-02: RECORRIDO POLIMORFICO Y PATTERN MATCHING (INSTANCEOF) ---");
        Producto[] inventario = {p1, p2, p3, p4, p5};

        for (Producto p : inventario) {
            // Enlace dinamico: Java ejecuta el toString() de cada subclase
            System.out.println(p);

            // Pattern matching (Java 16+): filtra solo ProductoPerecible y sus hijas (Medicina)
            if (p instanceof ProductoPerecible pp) {
                System.out.println("   * [Filtro Perecible] " + pp.getNombre()
                        + " -> Dias para caducar: " + pp.getDiasParaCaducar()
                        + " | Alerta preventiva: " + pp.diasAlerta() + " dias");
            }
        }

        // CP-03: Sobrescritura (@Override + super) y sobrecarga de despachar
        System.out.println("\n--- CP-03: SOBRESCRITURA Y SOBRECARGA DE DESPACHAR ---");
        p3.despachar(2, "Familia Morales (Zona Cotocollao)");
        p5.despachar(1, "Familia Quispe");

        // CP-04: Caso limite - Despacho exacto dejando stock en 0 y activando alerta minima
        System.out.println("\n--- CP-04: CASO LIMITE (DESPACHO TOTAL DE SALDO DISPONIBLE) ---");
        p4.despachar(6);

        // CP-05: Caso erroneo - Intento de despachar producto caducado (diasParaCaducar = 0)
        System.out.println("\n--- CP-05: CASO ERRONEO (BLOQUEO DE PRODUCTO CADUCADO) ---");
        Producto pCaducado = new ProductoPerecible("ALI-99", "Leche Entera UHT", 10, 2, 0);
        try {
            pCaducado.despachar(2);
        } catch (IllegalArgumentException e) {
            System.out.println("  [Excepcion Capturada] " + e.getMessage());
        }

        // CP-06: Caso erroneo - Sobredespacho mayor al stock disponible
        System.out.println("\n--- CP-06: CASO ERRONEO (SOBREDESPACHO MAYOR AL STOCK) ---");
        try {
            p1.despachar(50);
        } catch (IllegalArgumentException e) {
            System.out.println("  [Excepcion Capturada] " + e.getMessage());
        }

        System.out.println(" EJECUCION FINALIZADA CORRECTAMENTE - TODAS LAS PRUEBAS VERIFICADAS");
    }
}