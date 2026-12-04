package modelo;

/*
 * Nombre: Byron Villa
 * Problema: aveces llegan donaciones anonimas o sin fecha y necesito registrarlas sin llenar todo a mano.
 * Solución: hice 3 constructores sobrecargados que se llaman entre ellos con this() hasta el mas completo.
 */
public class Donacion {
    private String idDonacion;
    private String donante;
    private Producto producto;
    private String fecha;

    // constructor 1: si solo me dan el id y el producto, yo le pongo anonimo y la fecha de hoy
    public Donacion(String idDonacion, Producto producto) {
        this(idDonacion, "Donante Anonimo", producto, "04/12/2026");
    }

    // constructor 2: si me dan el nombre del donante, igual le mando al tercer constructor con la fecha
    public Donacion(String idDonacion, String donante, Producto producto) {
        this(idDonacion, donante, producto, "04/12/2026");
    }

    // constructor 3: este es el completo donde guardo ya todos los atributos
    public Donacion(String idDonacion, String donante, Producto producto, String fecha) {
        this.idDonacion = idDonacion;
        this.donante = donante;
        this.producto = producto;
        this.fecha = fecha;
    }

    @Override
    public String toString() {
        return "Donacion #" + idDonacion + " | De: " + donante + " | Fecha: " + fecha + " | Item: " + producto.getNombre();
    }
}