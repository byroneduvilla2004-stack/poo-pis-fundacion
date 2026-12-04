package modelo;

/*
 * Nombre: Byron Villa
 * Problema: en la fundacion tambien llegan panales y formulas de bebe que toca separar por edad.
 * Solución: cree ProductoInfantil heredando de Producto para demostrar que puedo agregar clases nuevas sin tocar lo que ya funciona.
 */
public class ProductoInfantil extends Producto {
    private int edadMinimaMeses;

    public ProductoInfantil(String codigo, String nombre, int cantidad, int diasVencimiento, int edadMinimaMeses) {
        super(codigo, nombre, cantidad, diasVencimiento);
        this.edadMinimaMeses = edadMinimaMeses;
    }

    @Override
    public String categoria() {
        return "Infantil (" + edadMinimaMeses + "+ meses)";
    }

    @Override
    public int diasAlerta() {
        // aviso 12 dias antes de que se caduque
        return 12;
    }

    @Override
    public boolean puedeDespacharse() {
        return diasVencimiento > 0 && cantidad > 0;
    }

    @Override
    public int prioridad() {
        // si esta dentro de los dias de alerta sube a prioridad maxima
        return (diasVencimiento <= diasAlerta()) ? 5 : 3;
    }

    @Override
    public String almacenamiento() {
        return "Zona limpia infantil libre de humedad";
    }
}