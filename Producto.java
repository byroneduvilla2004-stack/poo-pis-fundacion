package modelo;

/*
 * Nombre: Byron Villa
 * Problema: todos los articulos de la bodega tienen cosas en comun pero cada uno se vence y se entrega diferente.
 * Solución: volvi abstracta la clase Producto y puse un metodo plantilla final para que nadie se salte los controles al despachar.
 */
public abstract class Producto implements Exportable, Validable, Comparable<Producto> {
    protected String codigo;
    protected String nombre;
    protected int cantidad;
    protected int diasVencimiento;

    public Producto(String codigo, String nombre, int cantidad, int diasVencimiento) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.diasVencimiento = diasVencimiento;
    }

    // estos metodos los dejo abstractos porque cada clase hija los llena diferente
    public abstract String categoria();
    public abstract int diasAlerta();
    public abstract boolean puedeDespacharse();

    // estos dos los dejo normales para sobrescribirlos en las clases hijas
    public int prioridad() {
        return 1;
    }

    public String almacenamiento() {
        return "Bodega general a temperatura ambiente";
    }

    // este es el metodo plantilla final, lo puse asi para que ninguna hija cambie el orden de validacion
    public final boolean despachar(int cantidadSolicitada) {
        // primero reviso que el producto no tenga datos vacios o negativos
        if (!validar()) {
            System.out.println("  [Error] Producto invalido: " + getMensajeValidacion());
            return false;
        }
        // luego veo si todavia sirve o si ya se caduco
        if (!puedeDespacharse()) {
            System.out.println("  [Bloqueado] El producto " + nombre + " no esta apto para entrega (vencido o restringido).");
            return false;
        }
        // reviso que me alcance el stock que estan pidiendo
        if (cantidadSolicitada <= 0 || cantidadSolicitada > cantidad) {
            System.out.println("  [Stock insuficiente] Solo hay " + cantidad + " unidades de " + nombre);
            return false;
        }

        // si paso todo, ya le resto del inventario y aviso
        this.cantidad -= cantidadSolicitada;
        System.out.println("  [OK] Despachado " + cantidadSolicitada + " de " + nombre + ". Quedan: " + cantidad);
        return true;
    }

    @Override
    public boolean validar() {
        // aqui valido que no vengan campos en blanco ni numeros negativos
        return codigo != null && !codigo.isEmpty() && nombre != null && !nombre.isEmpty() && cantidad >= 0;
    }

    @Override
    public String getMensajeValidacion() {
        if (codigo == null || codigo.isEmpty()) return "el codigo esta vacio";
        if (nombre == null || nombre.isEmpty()) return "falta el nombre del producto";
        if (cantidad < 0) return "la cantidad no puede ser negativa";
        return "Producto valido";
    }

    @Override
    public String exportarCSV() {
        // armo la linea CSV con los datos principales de este producto
        return codigo + ";" + categoria() + ";" + nombre + ";" + cantidad + ";" + diasVencimiento + ";" + prioridad();
    }

    // uso compareTo para que al ordenar me salgan primero los de mayor prioridad
    @Override
    public int compareTo(Producto otro) {
        return Integer.compare(otro.prioridad(), this.prioridad());
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public int getCantidad() { return cantidad; }
    public int getDiasVencimiento() { return diasVencimiento; }

    @Override
    public String toString() {
        return "[" + codigo + "] " + nombre + " (" + categoria() + ") | Stock: " + cantidad
                + " | Vence en: " + diasVencimiento + " dias | Prioridad: " + prioridad();
    }
}