package modelo;

/*
 * Nombre: Byron Villa
 * Problema: los remedios necesitan mucho mas cuidado que un alimento comun y tienen fecha critica.
 * Solución: herede de Alimento para armar la cadena Producto -> Alimento -> Medicamento con mas control.
 */
public class Medicamento extends Alimento {
    private boolean requiereReceta;

    public Medicamento(String codigo, String nombre, int cantidad, int diasVencimiento, boolean refrigerado, boolean requiereReceta) {
        super(codigo, nombre, cantidad, diasVencimiento, refrigerado);
        this.requiereReceta = requiereReceta;
    }

    @Override
    public String categoria() {
        return "Medicamento";
    }

    @Override
    public int diasAlerta() {
        // a los medicamentos les puse alerta de 15 dias para alcanzar a repartirlos
        return 15;
    }

    @Override
    public boolean puedeDespacharse() {
        // por seguridad pido que tengan mas de 2 dias antes de caducar para poder entregarlos
        return diasVencimiento > 2 && cantidad > 0;
    }

    @Override
    public int prioridad() {
        // les doy prioridad 5 si estan por vencer o 4 normal porque son de salud
        return (diasVencimiento <= diasAlerta()) ? 5 : 4;
    }

    @Override
    public String almacenamiento() {
        String recetaTxt = requiereReceta ? "bajo llave con receta" : "botiquin general";
        return (refrigerado ? "Cadena de frio farmaceutica - " : "Lugar fresco y seco - ") + recetaTxt;
    }
}