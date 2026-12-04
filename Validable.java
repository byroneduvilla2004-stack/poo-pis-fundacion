package modelo;

/*
 * Nombre: Byron Villa
 * Problema: aveces me meten datos malos en los productos o cedulas mal escritas en los beneficiarios.
 * Solución: hice esta interfaz para revisar que todo este bien antes de guardar o entregar algo.
 */
public interface Validable {
    // reviso si los datos estan correctos
    boolean validar();

    // devuelvo el mensaje explicando que fue lo que fallo
    String getMensajeValidacion();
}