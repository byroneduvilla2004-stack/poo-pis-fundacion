package modelo;

/*
 * Nombre: Byron Villa
 * Problema: la comida se dana rapido y algunos productos necesitan refrigeracion en la fundacion.
 * Solución: hice que Alimento herede de Producto y calcule su propia alerta y prioridad segun si va al frio o no.
 */
public class Alimento extends Producto {
    protected boolean refrigerado;

    public Alimento(String codigo, String nombre, int cantidad, int diasVencimiento, boolean refrigerado) {
        super(codigo, nombre, cantidad, diasVencimiento);
        this.refrigerado = refrigerado;
    }

    @Override
    public String categoria() {
        return "Alimento";
    }

    @Override
    public int diasAlerta() {
        // si necesita frio aviso 5 dias antes, si es seco aviso con 10 dias
        return refrigerado ? 5 : 10;
    }

    @Override
    public boolean puedeDespacharse() {
        // no dejo entregar comida que ya tenga 0 dias o menos porque esta danada
        return diasVencimiento > 0 && cantidad > 0;
    }

    @Override
    public int prioridad() {
        // si ya esta cerca de vencerse le subo la prioridad a 4
        if (diasVencimiento <= diasAlerta()) return 4;
        return 2;
    }

    @Override
    public String almacenamiento() {
        return refrigerado ? "Cuarto frio (2C a 6C)" : "Estanteria seca ventilada";
    }
}