package modelo;

/**
 * Asignatura: POO
 * Autor: Byron Villa
 * Problema: Como modelar los bienes de la fundacion con encapsulacion estricta y conteo global de creacion.
 * Como resolverlo:
 * Uso atributos privados, constructores sobrecargados con this(...), un contador static y delego el stock a CuentaStock.
 */
public class Producto {

    // todos los atributos son privados
    private String codigo;
    private String nombre;
    private CuentaStock stock;
    private boolean caducado;

    // atributo static para contar cuantos productos se han instanciado
    private static int totalProductosCreados = 0;

    // constructor sobrecargado 1: delega al segundo asumiendo que no esta caducado
    public Producto(String codigo, String nombre, int cantidadInicial) {
        this(codigo, nombre, cantidadInicial, false);
    }

    // constructor sobrecargado 2: inicializa todos los datos y valida entradas
    public Producto(String codigo, String nombre, int cantidadInicial, boolean caducado) {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("El codigo del producto es obligatorio.");
        }
        this.codigo = codigo.trim();
        setNombre(nombre);
        this.stock = new CuentaStock(cantidadInicial);
        this.caducado = caducado;
        totalProductosCreados++;
    }

    // metodos de negocio que protegen el estado (no existe setCantidad)
    public void ingresar(int monto) {
        this.stock.ingresar(monto);
    }

    public void despachar(int monto) {
        if (this.caducado) {
            throw new IllegalStateException("No se puede despachar un producto caducado: " + this.nombre);
        }
        this.stock.despachar(monto);
    }

    public boolean estaCaducado() {
        return caducado;
    }

    // getters justificados para consulta sin permitir alterar la invariante
    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCantidad() {
        return stock.getCantidad();
    }

    public static int getTotalProductosCreados() {
        return totalProductosCreados;
    }

    // unico setter permitido, con validacion para corregir errores de digitacion
    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del producto no puede estar vacio.");
        }
        this.nombre = nombre.trim();
    }

    @Override
    public String toString() {
        String estado = caducado ? "CADUCADO" : "Vigente";
        return "[" + codigo + "] " + nombre + " | Stock: " + getCantidad() + " | Estado: " + estado;
    }
}