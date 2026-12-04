package servicio;

import modelo.*;
import java.util.Arrays;

/*
 * Nombre: Byron Villa
 * Problema: necesito varias formas de despachar productos, ordenar el arreglo y comparar instanceof contra polimorfismo.
 * Solución: junte en esta clase las 4 sobrecargas de despachar, los ordenamientos y la comparacion de lineas de codigo.
 */
public class ServicioDespacho {

    // sobrecarga 1: cuando solo mando el producto, despacho 1 unidad por defecto
    public void despachar(Producto p) {
        System.out.println("-> Invocando sobrecarga 1: despachar(Producto)");
        p.despachar(1);
    }

    // sobrecarga 2: aqui ya mando el producto y la cantidad exacta que quiero sacar
    public void despachar(Producto p, int cantidad) {
        System.out.println("-> Invocando sobrecarga 2: despachar(Producto, int)");
        p.despachar(cantidad);
    }

    // sobrecarga 3: antes de entregar reviso que el beneficiario este validado
    public void despachar(Producto p, int cantidad, Beneficiario b) {
        System.out.println("-> Invocando sobrecarga 3: despachar(Producto, int, Beneficiario)");
        if (!b.validar()) {
            System.out.println("  [Rechazado] Beneficiario no valido: " + b.getMensajeValidacion());
            return;
        }
        System.out.println("  Entregando a: " + b.getNombre());
        p.despachar(cantidad);
    }

    // sobrecarga 4: uso varargs (...) para poder mandar varios productos seguidos a una misma familia
    public void despachar(Beneficiario b, Producto... productos) {
        System.out.println("-> Invocando sobrecarga 4: despachar(Beneficiario, Producto... varargs)");
        if (!b.validar()) {
            System.out.println("  [Rechazado] Beneficiario no valido: " + b.getMensajeValidacion());
            return;
        }
        System.out.println("  Kit familiar para: " + b.getNombre() + " (" + productos.length + " productos)");
        for (Producto p : productos) {
            p.despachar(1);
        }
    }

    // ordeno de mayor a menor prioridad usando el metodo burbuja
    public void ordenarPorPrioridadBurbuja(Producto[] lista) {
        for (int i = 0; i < lista.length - 1; i++) {
            for (int j = 0; j < lista.length - 1 - i; j++) {
                if (lista[j].prioridad() < lista[j + 1].prioridad()) {
                    Producto temp = lista[j];
                    lista[j] = lista[j + 1];
                    lista[j + 1] = temp;
                }
            }
        }
    }

    // aqui uso Arrays.sort aprovechando el Comparable que puse en Producto
    public void ordenarConComparable(Producto[] lista) {
        Arrays.sort(lista);
    }

    // ordeno de menor a mayor stock usando una expresion lambda
    public void ordenarPorCantidadLambda(Producto[] lista) {
        Arrays.sort(lista, (p1, p2) -> Integer.compare(p1.getCantidad(), p2.getCantidad()));
    }

    // forma mala con instanceof: cada vez que creo un producto nuevo me toca venir a aumentar un else if aqui
    public int calcularPrioridadConInstanceof(Producto p) {
        if (p instanceof Medicamento) {
            return 5;
        } else if (p instanceof ProductoInfantil) { // me toco agregar estas 2 lineas nuevas
            return 3;
        } else if (p instanceof Alimento) {
            return 2;
        }
        return 1;
    }

    // forma buena con polimorfismo: no toco ni una linea aqui porque cada producto sabe su prioridad
    public int calcularPrioridadPolimorfica(Producto p) {
        return p.prioridad();
    }
}