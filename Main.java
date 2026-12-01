import java.util.Scanner;

/**
 * Asignatura: POO
 * Autor: Byron Villa
 * Problema: Coordinar el menu principal de la bodega sin tener toda la logica metida dentro del main,
 * manteniendo los arreglos paralelos limpios y llamando a cada metodo segun la opcion elegida.
 * Como resolverlo:
 * Deje el main unicamente como controlador usando un bucle do-while y un switch mejorado
 * que delega cada accion a los metodos static de la clase BodegaFundacion.
 */
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // estos son los 4 arreglos paralelos con los datos iniciales de la bodega
        String[] nombres = {"Leche", "Toallas higienicas", "Atún", "Paracetamol", "Manzanas"};
        char[] categorias = {'A', 'R', 'A', 'M', 'A'};
        int[] cantidades = {25, 100, 23, 67, 45};
        int[] caducidad = {30, -1, 126, 100, 8};

        int opciones;
        do {
            BodegaFundacion.mostrarMenuPrincipal();
            opciones = BodegaFundacion.leerEnteroValidado(sc, "Seleccione una opción (1-5): ",
                    BodegaFundacion.OPCION_MIN, BodegaFundacion.OPCION_SALIR);

            // segun lo que elija el usuario llama al metodo static que toca
            switch (opciones) {
                case 1 -> BodegaFundacion.listarInventario(nombres, categorias, cantidades, caducidad);
                case 2 -> BodegaFundacion.ingresarStock(sc, nombres, cantidades);
                case 3 -> BodegaFundacion.despacharStock(sc, nombres, cantidades);
                case 4 -> BodegaFundacion.generarAlertasCaducidad(nombres, categorias, caducidad);
                case 5 -> BodegaFundacion.mostrarResumenFinal(nombres, cantidades, caducidad);
            }
            System.out.println();
        } while (opciones != BodegaFundacion.OPCION_SALIR);

        sc.close();
    }
}