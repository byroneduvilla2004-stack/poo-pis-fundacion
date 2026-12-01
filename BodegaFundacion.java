import java.util.Scanner;

/**
 * Asignatura: POO
 * Autor: Byron Villa
 * Problema: ¿Cómo mejorar el programa de inventario de la bodega del Centro Familia de Familias
 * que usaba arreglos paralelos y un switch, pero estaba todo amontonado y repetido,
 * para que quede ordenado por partes y sin que se caiga cuando meten mal un dato?
 * Como resolverlo:
 * voy a sacar cada tarea a métodos static separados (listar, ingresar, despachar, alertas y resumen), pasando los arreglos por parámetros.
 * También se pone static final para quitar los números sueltos y un método con
 * hasNextInt() para validar las entradas del teclado sin repetir bucles.
 */
public class BodegaFundacion {

    // coloque el static final para eliminar los numeros magicos, osea para no andar
    // poniendo el 5, el 0 o el -1 a cada rato y saber que significa cada valor
    public static final int TOTAL_PRODUCTOS = 5;
    public static final int INDICE_MIN = 0;
    public static final int INDICE_MAX = 4;
    public static final int OPCION_MIN = 1;
    public static final int OPCION_SALIR = 5;
    public static final int SIN_CADUCIDAD = -1;
    public static final int DIAS_ALERTA_ALIMENTOS = 7;
    public static final int DIAS_ALERTA_MEDICINAS = 180;
    public static final int DIAS_ALERTA_HIGIENE = 0;
    public static final int UMBRAL_CRITICO_DIAS = 7;

    /**
     * aqui solo imprimo las opciones del menu principal para no tener este monton de prints en el main
     */
    public static void mostrarMenuPrincipal() {
        System.out.println("1. Listar");
        System.out.println("2. Ingresar");
        System.out.println("3. Despachar");
        System.out.println("4. Alertas");
        System.out.println("5. Salir");
    }

    /**
     * este metodo lo hice para leer enteros y controlar que no metan letras o numeros fuera de rango,
     * asi me ahorro estar escribiendo el mismo do-while cuatro veces
     *
     * @param sc el scanner para leer lo que escriben por teclado
     * @param mensaje el texto que le sale al usuario pidiendo el dato
     * @param min el numero minimo que puede ingresar
     * @param max el numero maximo que puede ingresar
     * @return devuelve el numero ya validado para usarlo en el menu o en las cantidades
     */
    public static int leerEnteroValidado(Scanner sc, String mensaje, int min, int max) {
        int valor = min - 1;
        boolean valido = false;
        do {
            System.out.print(mensaje);
            if (sc.hasNextInt()) {
                valor = sc.nextInt();
                if (valor >= min && valor <= max) {
                    valido = true;
                } else {
                    System.out.println("Ingresa un número válido");
                }
            } else {
                // si meten una letra entra aqui y limpia el scanner con sc.next() para que no se trabe
                System.out.println("Error: debes ingresar un número entero");
                sc.next();
            }
        } while (!valido);
        return valor;
    }

    /**
     * recorre los 4 arreglos al mismo tiempo para mostrar toda la info de los productos en bodega
     *
     * @param nombres arreglo donde estan los nombres de los productos
     * @param categorias arreglo con las letras de categoria (A, M o R)
     * @param cantidades arreglo con cuanto stock hay de cada cosa
     * @param caducidad arreglo con los dias que faltan para que caduque, o -1 si no caduca
     */
    public static void listarInventario(String[] nombres, char[] categorias, int[] cantidades, int[] caducidad) {
        for (int i = 0; i < TOTAL_PRODUCTOS; i++) {
            System.out.printf("Producto %s , Categoria %c , Cantidad %d , Caducidad %d\n",
                    nombres[i], categorias[i], cantidades[i], caducidad[i]);
        }
    }

    /**
     * muestra la lista numerada del 0 al 4 para elegir producto, asi reutilizo esto tanto para ingresar
     * como para retirar y no repito el mismo codigo dos veces
     *
     * @param nombres arreglo con los nombres de los productos
     * @param accion palabra que dice si vamos a "ingresar" o "retirar"
     */
    public static void mostrarOpcionesProductos(String[] nombres, String accion) {
        System.out.println("Para " + accion + " el producto, elige una opción: ");
        for (int i = 0; i < TOTAL_PRODUCTOS; i++) {
            System.out.println(i + ". " + accion.substring(0, 1).toUpperCase() + accion.substring(1)
                    + " unidades de: " + nombres[i]);
        }
    }

    /**
     * sirve para sumarle unidades a un producto que ya existe en el arreglo de cantidades
     *
     * @param sc el scanner para leer por consola
     * @param nombres arreglo con los nombres de los productos
     * @param cantidades arreglo donde se va a sumar el nuevo stock
     */
    public static void ingresarStock(Scanner sc, String[] nombres, int[] cantidades) {
        mostrarOpcionesProductos(nombres, "ingresar");
        int opcionIngreso = leerEnteroValidado(sc, "Opción (0-4): ", INDICE_MIN, INDICE_MAX);
        int cantidad = leerEnteroValidado(sc, "Ingresa la cantidad a sumar: ", 1, Integer.MAX_VALUE);

        cantidades[opcionIngreso] = cantidades[opcionIngreso] + cantidad;
        System.out.println("El nuevo stock es: " + cantidades[opcionIngreso]);
    }

    /**
     * resta unidades del stock cuando se entrega algo, pero primero revisa que alcance lo que hay en bodega
     *
     * @param sc el scanner para leer lo que pide el usuario
     * @param nombres arreglo con los nombres de los productos
     * @param cantidades arreglo del cual se va a restar el stock
     */
    public static void despacharStock(Scanner sc, String[] nombres, int[] cantidades) {
        mostrarOpcionesProductos(nombres, "retirar");
        int opcionRetiro = leerEnteroValidado(sc, "Opción (0-4): ", INDICE_MIN, INDICE_MAX);

        // si el stock ya esta en 0 sale directo para no quedarse atrapado pidiendo cantidad
        if (cantidades[opcionRetiro] <= 0) {
            System.out.println("No hay stock disponible de este producto.");
            return;
        }

        int cantidad = leerEnteroValidado(sc,
                "Ingrese la cantidad a retirar (máx " + cantidades[opcionRetiro] + "): ",
                1, cantidades[opcionRetiro]);

        cantidades[opcionRetiro] = cantidades[opcionRetiro] - cantidad;
        System.out.println("El nuevo stock es: " + cantidades[opcionRetiro]);
    }

    /**
     * aqui uso el switch mejorado para devolver cuantos dias de limite tiene cada categoria antes de caducar
     *
     * @param categoria la letra del producto ('A', 'M' o 'R')
     * @return los dias maximos para que salte la alerta
     */
    public static int obtenerDiasAlertaPorCategoria(char categoria) {
        return switch (categoria) {
            case 'A' -> DIAS_ALERTA_ALIMENTOS;
            case 'M' -> DIAS_ALERTA_MEDICINAS;
            case 'R' -> DIAS_ALERTA_HIGIENE;
            default -> 0;
        };
    }

    /**
     * revisa producto por producto y avisa cuales estan proximos a caducar, saltandose los que tienen -1
     *
     * @param nombres arreglo con los nombres de los productos
     * @param categorias arreglo con las categorias para saber sus dias limite
     * @param caducidad arreglo con los dias que le quedan a cada producto
     */
    public static void generarAlertasCaducidad(String[] nombres, char[] categorias, int[] caducidad) {
        for (int i = 0; i < TOTAL_PRODUCTOS; i++) {
            int diasUtiles = obtenerDiasAlertaPorCategoria(categorias[i]);
            if (caducidad[i] != SIN_CADUCIDAD && caducidad[i] <= diasUtiles) {
                System.out.println("El producto: " + nombres[i] + " caduca en " + caducidad[i] + " días.");
            }
        }
    }

    /**
     * saca el resumen final antes de cerrar el programa, sumando todo el stock y viendo cual tiene mas unidades
     *
     * @param nombres arreglo con los nombres de los productos
     * @param cantidades arreglo con las cantidades actuales
     * @param caducidad arreglo con los dias de caducidad para contar los criticos
     */
    public static void mostrarResumenFinal(String[] nombres, int[] cantidades, int[] caducidad) {
        int totalUnidades = 0;
        int cantidadMaxima = -1;
        int productoCritico = 0;
        String productoMayor = "";

        for (int i = 0; i < TOTAL_PRODUCTOS; i++) {
            totalUnidades = totalUnidades + cantidades[i];
            if (cantidades[i] > cantidadMaxima) {
                productoMayor = nombres[i];
                cantidadMaxima = cantidades[i];
            }
            if (caducidad[i] != SIN_CADUCIDAD && caducidad[i] <= UMBRAL_CRITICO_DIAS) {
                productoCritico++;
            }
        }

        System.out.println("Los productos totales son: " + totalUnidades);
        System.out.println("El producto con más unidades es: " + productoMayor);
        System.out.println("Los productos en estado críticos son: " + productoCritico);
    }
}