package modelo;

/*
 * Nombre: Byron Villa
 * Problema: cuando el constructor padre llama a un metodo sobrescrito, la hija todavia no carga sus variables.
 * Solución: arme este ejemplo rapido para provocar el fallo y mostrar por que sale null en pantalla.
 */
public class TrampaConstructorDemo {

    static class PadreTrampa {
        public PadreTrampa() {
            // aqui cometo el error a proposito de llamar un metodo sobrescrito dentro del constructor padre
            imprimirEstado();
        }

        public void imprimirEstado() {
            System.out.println("Estado desde el padre");
        }
    }

    static class HijaTrampa extends PadreTrampa {
        private String etiqueta = "ETIQUETA_LISTA";

        public HijaTrampa() {
            super();
        }

        @Override
        public void imprimirEstado() {
            // cuando se ejecuta super(), esta variable todavia no se inicializa y por eso imprime null
            System.out.println("  Valor de etiqueta dentro del constructor padre: " + etiqueta);
        }
    }

    public static void ejecutarPrueba() {
        System.out.println("--- PRUEBA TRAMPA DEL CONSTRUCTOR ---");
        new HijaTrampa();
        System.out.println("Explicacion: Java ejecuta primero el constructor padre antes de asignar 'ETIQUETA_LISTA', por eso sale null.");
    }
}