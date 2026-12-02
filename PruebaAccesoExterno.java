package servicio;

import modelo.Beneficiario;
import modelo.Producto;

/**
 * Asignatura: POO
 * Autor: Byron Villa
 * Problema: Como comprobar que el compilador bloquea el acceso a miembros private y de paquete desde otro paquete.
 * Como resolverlo:
 * Intento acceder desde 'servicio' hacia 'modelo' y documento los errores de compilacion esperados.
 */
public class PruebaAccesoExterno {

    public void verificarRestricciones(Beneficiario b, Producto p) {
        // accesos permitidos porque son public
        System.out.println("Acceso publico permitido -> Cedula enmascarada: " + b.getCedulaEnmascarada());
        System.out.println("Acceso publico permitido -> Producto: " + p.getNombre());
// String rawCedula=b.cedula;
// b.actualizarIntegrantes(6);
    }
}