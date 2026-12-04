package app;

import modelo.*;
import servicio.ServicioDespacho;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/*
 * Nombre: Byron Villa
 * Problema: tengo que unir todas las clases, el menu por consola y las pruebas en un solo programa.
 * Solución: arme el menu principal con datos ya cargados y una opcion para correr todos los casos de prueba de una.
 */
public class Main {
    private static List<Producto> inventario = new ArrayList<>();
    private static List<Beneficiario> beneficiarios = new ArrayList<>();
    private static ServicioDespacho servicio = new ServicioDespacho();

    public static void main(String[] args) {
        cargarDatosIniciales();
        Scanner sc = new Scanner(System.in);
        int opcion;

        // si quito las barras de abajo me sale error rojo porque Producto es abstracta y no se puede instanciar:
        // Producto pError = new Producto("P00", "Prueba", 5, 10);

        do {
            System.out.println("  SISTEMA DE INVENTARIO ");
            System.out.println("1. Registrar nuevo producto (Alimento / Medicamento / Infantil)");
            System.out.println("2. Despachar producto (Metodo plantilla y sobrecargas)");
            System.out.println("3. Listar inventario ordenado (Prioridad Comparable o Cantidad Lambda)");
            System.out.println("4. Exportar inventario y beneficiarios a CSV en pantalla");
            System.out.println("5. Validar beneficiarios registrados");
            System.out.println("6. Ejecutar todas las pruebas automaticas (S14 + S16 + Casos Limite)");
            System.out.println("0. Salir");
            opcion = leerEntero(sc, "Elige una opcion: ");

            switch (opcion) {
                case 1:
                    registrarProductoMenu(sc);
                    break;
                case 2:
                    despacharMenu(sc);
                    break;
                case 3:
                    listarOrdenadoMenu(sc);
                    break;
                case 4:
                    exportarTodoCSV();
                    break;
                case 5:
                    validarBeneficiarios();
                    break;
                case 6:
                    ejecutarSuitePruebas();
                    break;
                case 0:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
        } while (opcion != 0);

        sc.close();
    }

    // cargo 8 productos de los 3 tipos y 3 beneficiarios (uno malo a proposito) para probar rapido
    private static void cargarDatosIniciales() {
        inventario.add(new Alimento("ALM-01", "Arroz Quintal", 15, 60, false));
        inventario.add(new Alimento("ALM-02", "Leche Entera", 20, 3, true));
        inventario.add(new Alimento("ALM-03", "Yogurt Natural", 8, 0, true)); // caso limite/vencido
        inventario.add(new Medicamento("MED-01", "Paracetamol 500mg", 30, 12, false, false));
        inventario.add(new Medicamento("MED-02", "Insulina Humana", 5, 10, true, true));
        inventario.add(new Medicamento("MED-03", "Amoxicilina", 12, 2, false, true)); // caso limite 2 dias
        inventario.add(new ProductoInfantil("INF-01", "Panales Etapa 3", 25, 180, 6));
        inventario.add(new ProductoInfantil("INF-02", "Formula Lactea", 10, 8, 0));

        beneficiarios.add(new Beneficiario("1723456789", "Maria Zambrano", 4));
        beneficiarios.add(new Beneficiario("1798765432", "Carlos Mendoza", 3));
        beneficiarios.add(new Beneficiario("12345", "Registro Erroneo", 0)); // beneficiario invalido
    }

    private static void registrarProductoMenu(Scanner sc) {
        System.out.println("\nTipo: 1. Alimento | 2. Medicamento | 3. Producto Infantil");
        int tipo = leerEntero(sc, "Seleccione tipo: ");
        System.out.print("Codigo: ");
        String cod = sc.nextLine();
        System.out.print("Nombre: ");
        String nom = sc.nextLine();
        int cant = leerEntero(sc, "Cantidad: ");
        int dias = leerEntero(sc, "Dias para vencer: ");

        if (tipo == 1) {
            System.out.print("Es refrigerado? (true/false): ");
            boolean ref = Boolean.parseBoolean(sc.nextLine());
            inventario.add(new Alimento(cod, nom, cant, dias, ref));
        } else if (tipo == 2) {
            System.out.print("Es refrigerado? (true/false): ");
            boolean ref = Boolean.parseBoolean(sc.nextLine());
            System.out.print("Requiere receta? (true/false): ");
            boolean rec = Boolean.parseBoolean(sc.nextLine());
            inventario.add(new Medicamento(cod, nom, cant, dias, ref, rec));
        } else {
            int edad = leerEntero(sc, "Edad minima en meses: ");
            inventario.add(new ProductoInfantil(cod, nom, cant, dias, edad));
        }
        System.out.println("Producto agregado correctamente.");
    }

    private static void despacharMenu(Scanner sc) {
        System.out.println("\n--- PRODUCTOS DISPONIBLES ---");
        for (int i = 0; i < inventario.size(); i++) {
            System.out.println(i + ". " + inventario.get(i));
        }
        int idx = leerEntero(sc, "Indice del producto: ");
        if (idx < 0 || idx >= inventario.size()) {
            System.out.println("Indice incorrecto.");
            return;
        }
        int cant = leerEntero(sc, "Cantidad a despachar: ");
        servicio.despachar(inventario.get(idx), cant);
    }

    private static void listarOrdenadoMenu(Scanner sc) {
        Producto[] arreglo = inventario.toArray(new Producto[0]);
        System.out.println("\nOrdenar por: 1. Prioridad descendente (Comparable) | 2. Cantidad ascendente (Lambda)");
        int modo = leerEntero(sc, "Elige modo: ");
        if (modo == 1) {
            servicio.ordenarConComparable(arreglo);
            System.out.println("\n--- INVENTARIO ORDENADO POR PRIORIDAD (COMPARABLE) ---");
        } else {
            servicio.ordenarPorCantidadLambda(arreglo);
            System.out.println("\n--- INVENTARIO ORDENADO POR CANTIDAD (LAMBDA) ---");
        }
        for (Producto p : arreglo) {
            System.out.println(p + " | Almacen: " + p.almacenamiento());
        }
    }

    private static void exportarTodoCSV() {
        System.out.println("\n--- EXPORTACION CSV: PRODUCTOS ---");
        System.out.println("CODIGO;CATEGORIA;NOMBRE;CANTIDAD;DIAS_VENC;PRIORIDAD");
        for (Producto p : inventario) {
            System.out.println(p.exportarCSV());
        }
        System.out.println("\n--- EXPORTACION CSV: BENEFICIARIOS ---");
        System.out.println("CEDULA;NOMBRE;INTEGRANTES;ESTADO");
        for (Beneficiario b : beneficiarios) {
            System.out.println(b.exportarCSV());
        }
    }

    private static void validarBeneficiarios() {
        System.out.println("\n--- VALIDACION DE BENEFICIARIOS ---");
        for (Beneficiario b : beneficiarios) {
            System.out.println(b.getNombre() + " -> Valido: " + b.validar() + " (" + b.getMensajeValidacion() + ")");
        }
    }

    // este metodo corre seguidos los 6 casos de prueba para sacar las capturas del informe
    private static void ejecutarSuitePruebas() {
        System.out.println("\n SUITE DE CASOS DE PRUEBA ");

        // caso 1: las 4 sobrecargas de despachar incluyendo varargs
        System.out.println("\n[CASO 1 - NORMAL] Prueba de las 4 sobrecargas de ServicioDespacho:");
        Beneficiario maria = beneficiarios.get(0);
        servicio.despachar(inventario.get(0));
        servicio.despachar(inventario.get(3), 2);
        servicio.despachar(inventario.get(6), 3, maria);
        servicio.despachar(maria, inventario.get(0), inventario.get(3), inventario.get(6));

        // caso 2: los 3 constructores delegados con this() en Donacion
        System.out.println("\n[CASO 2 - NORMAL] Delegacion de constructores en Donacion:");
        Donacion d1 = new Donacion("DON-101", inventario.get(0));
        Donacion d2 = new Donacion("DON-102", "Supermaxi Quito", inventario.get(1));
        Donacion d3 = new Donacion("DON-103", "Cruz Roja", inventario.get(4), "03/12/2026");
        System.out.println("  " + d1);
        System.out.println("  " + d2);
        System.out.println("  " + d3);

        // caso 3: limite de caducidad (alimento con 0 dias y medicamento con 2 dias)
        System.out.println("\n[CASO 3 - LIMITE] Intento de despacho de productos en limite de vencimiento:");
        servicio.despachar(inventario.get(2), 1); // Yogurt 0 dias -> bloqueado
        servicio.despachar(inventario.get(5), 1); // Amoxicilina 2 dias -> bloqueado

        // caso 4: error de stock excesivo y beneficiario invalido
        System.out.println("\n[CASO 4 - ERRONEO] Stock mayor al disponible y beneficiario con cedula mala:");
        servicio.despachar(inventario.get(4), 999);
        servicio.despachar(inventario.get(0), 1, beneficiarios.get(2));

        // caso 5: comparativa instanceof vs polimorfismo (Principio Abierto/Cerrado)
        System.out.println("\n[CASO 5 - OCP] Comparativa instanceof vs Polimorfismo con ProductoInfantil:");
        Producto infantil = inventario.get(6);
        System.out.println("  Prioridad con instanceof (requiere editar servicio +2 lineas): " + servicio.calcularPrioridadConInstanceof(infantil));
        System.out.println("  Prioridad polimorfica (0 lineas editadas en servicio): " + servicio.calcularPrioridadPolimorfica(infantil));

        // caso 6: trampa del constructor
        System.out.println();
        TrampaConstructorDemo.ejecutarPrueba();
    }

    // uso este metodo para que no se me caiga el programa si alguien escribe letras en vez de numeros
    private static int leerEntero(Scanner sc, String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Ingresa un numero entero valido.");
            }
        }
    }
}