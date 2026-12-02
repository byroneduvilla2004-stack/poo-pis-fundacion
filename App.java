import modelo.Beneficiario;
import modelo.Bodega;
import modelo.Donante;
import modelo.Movimiento;
import modelo.Producto;
import servicio.PruebaAccesoExterno;

/**
 * Asignatura: POO
 * Autor: Byron Villa
 * Problema: Como integrar y validar en consola la encapsulacion, excepciones, alias y copia defensiva del sistema PIS.
 * Como resolverlo:
 * Creo la bodega con capacidad 10, agrego 5 productos, ejecuto 3 despachos, pruebo try-catch, == vs alias y fuga de representacion.
 */
public class App {

    public static void main(String[] args) {
        System.out.println(" SISTEMA DE INVENTARIO PIS - FUNDACION UNA FAMILIA DE FAMILIAS (M1 S7-10)");

        // 1. creo la bodega con capacidad 10, donante y beneficiario
        Bodega bodega = new Bodega(10);
        Donante donante1 = new Donante("DON-01", "Ferreteria Industrial Quito", "022456789", "Empresa");
        Beneficiario familia1 = new Beneficiario("1718293045", "Familia Quispe", 4);

        System.out.println("\n--- 1. REGISTRO DE DONANTE, BENEFICIARIO Y 5 PRODUCTOS ---");
        System.out.println(donante1);
        System.out.println(familia1);
        bodega.actualizarCensoFamiliar(familia1, 5);
        System.out.println("Actualizacion interna en modelo -> " + familia1);

        // agrego 5 productos usando los constructores sobrecargados
        Producto p1 = new Producto("ALI-01", "Arroz 1 kg", 50);
        Producto p2 = new Producto("ALI-02", "Aceite vegetal 1 L", 20);
        Producto p3 = new Producto("MED-01", "Paracetamol 500 mg", 15);
        Producto p4 = new Producto("HER-01", "Martillo de carpinteria", 8);
        Producto p5 = new Producto("ALI-03", "Leche en polvo (lote antiguo)", 5, true);

        bodega.agregarProducto(p1, donante1);
        bodega.agregarProducto(p2, donante1);
        bodega.agregarProducto(p3, donante1);
        bodega.agregarProducto(p4, donante1);
        bodega.agregarProducto(p5, donante1);

        System.out.println("Total de productos creados (atributo static): " + Producto.getTotalProductosCreados());

        // 2. ejecuto 3 despachos (2 validos y 1 invalido) + prueba de ingreso negativo con try-catch
        System.out.println("\n--- 2. PRUEBAS DE DESPACHO E INVARIANTE DE STOCK (TRY-CATCH) ---");
        try {
            bodega.despacharProducto("ALI-01", 10, familia1); // despacho 1: valido
            System.out.println("Despacho 1 exitoso -> Nuevo stock ALI-01: " + p1.getCantidad());

            bodega.despacharProducto("ALI-02", 5, familia1);  // despacho 2: valido
            System.out.println("Despacho 2 exitoso -> Nuevo stock ALI-02: " + p2.getCantidad());

            // despacho 3: invalido (pide 30 cuando solo quedan 15)
            System.out.println("Intentando despacho 3 invalido (30 unidades de MED-01)...");
            bodega.despacharProducto("MED-01", 30, familia1);
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Excepcion capturada correctamente: " + e.getMessage());
        }

        // prueba adicional de invariante: intentar ingresar cantidad negativa
        try {
            System.out.println("Intentando ingresar -5 unidades en HER-01...");
            p4.ingresar(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("Excepcion capturada correctamente: " + e.getMessage());
        }

        // 3. diferencia entre == y alias (dos referencias al mismo objeto)
        System.out.println("\n--- 3. DIFERENCIA ENTRE == Y ALIAS DE REFERENCIA ---");
        Producto aliasP1 = p1; // apunta al mismo objeto en memoria que p1
        Producto p1MismosDatos = new Producto("ALI-01", "Arroz 1 kg", 40); // objeto distinto en memoria

        System.out.println("p1 == aliasP1 (misma referencia): " + (p1 == aliasP1));
        System.out.println("p1 == p1MismosDatos (objetos distintos): " + (p1 == p1MismosDatos));
        aliasP1.ingresar(5); // al modificar el alias, tambien cambia p1
        System.out.println("Stock de p1 tras ingresar 5 mediante aliasP1: " + p1.getCantidad());

        // 4. demostracion de fuga de representacion vs copia defensiva
        System.out.println("\n--- 4. FUGA DE REPRESENTACION VS COPIA DEFENSIVA ---");
        Producto[] copiaSegura = bodega.getInventario();
        copiaSegura[0] = null; // modifico la copia devuelta
        System.out.println("Tras anular copia[0] con copia defensiva, inventario real[0] sigue intacto: "
                + bodega.getInventario()[0].getCodigo());

        Producto[] fugaDirecta = bodega.getInventarioInseguro();
        Producto respaldo = fugaDirecta[0];
        fugaDirecta[0] = null; // altero directamente el arreglo interno
        System.out.println("Tras anular fuga[0] sin copia defensiva, inventario real[0] quedo en: "
                + bodega.getInventario()[0]);
        fugaDirecta[0] = respaldo; // restauro el elemento para listar el inventario completo

        // 5. verificacion de acceso entre paquetes y listado final
        System.out.println("\n--- 5. VERIFICACION ENTRE PAQUETES E INVENTARIO FINAL ---");
        PruebaAccesoExterno pruebaExterna = new PruebaAccesoExterno();
        pruebaExterna.verificarRestricciones(familia1, p1);

        System.out.println("\nInventario actual en Bodega:");
        for (Producto prod : bodega.getInventario()) {
            System.out.println("  * " + prod);
        }

        System.out.println("\nHistorial inmutable de Movimientos:");
        for (Movimiento mov : bodega.getHistorial()) {
            System.out.println("  * " + mov);
        }
    }
}