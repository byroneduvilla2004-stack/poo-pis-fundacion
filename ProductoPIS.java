package integradorpis;

/**
 * Asignatura: POO
 * Autor: Byron Villa
 * Problema: ¿Cómo controlar en la bodega qué productos se despachan primero según su fecha
 * de caducidad (regla FEFO) y permitir varias formas de despachar (por unidades, por familia,
 * por kilos o en kit) sin llenar el programa de condicionales?
 * Como resolverlo:
 * voy a hacer una jerarquía de productos (ProductoPIS -> AlimentoPIS -> MedicamentoPIS)
 * con sobrecarga de constructores usando this(...) y sobrescritura de diasAlerta() y prioridadFEFO().
 * También creo GestorBodegaPIS con el método despachar sobrecargado varias veces.
 */
public class ProductoPIS {

    protected String codigo;
    protected String nombre;
    protected int stock;
    protected int stockMinimo;

    // aplique sobrecarga de constructores y use this(...) para poner stock minimo 2 por defecto sin repetir codigo
    public ProductoPIS(String codigo, String nombre, int stock) {
        this(codigo, nombre, stock, 2);
    }

    public ProductoPIS(String codigo, String nombre, int stock, int stockMinimo) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.stock = stock;
        this.stockMinimo = stockMinimo;
    }

    // valores base para productos normales que no caducan (herramientas o materiales)
    public int diasAlerta() {
        return 0;
    }

    public int prioridadFEFO() {
        return 1;
    }

    public String almacenamiento() {
        return "Estanteria general, lugar seco";
    }

    @Override
    public String toString() {
        return codigo + " - " + nombre + " (Stock: " + stock + ")";
    }
}

// AlimentoPIS hereda de ProductoPIS porque tambien es un producto pero tiene dias para caducar
class AlimentoPIS extends ProductoPIS {
    protected int diasParaCaducar;

    public AlimentoPIS(String codigo, String nombre, int stock, int diasParaCaducar) {
        super(codigo, nombre, stock, 5);
        this.diasParaCaducar = diasParaCaducar;
    }

    // sobrescribo porque los alimentos avisan 15 dias antes de vencerse
    @Override
    public int diasAlerta() {
        return 15;
    }

    @Override
    public int prioridadFEFO() {
        return (diasParaCaducar <= diasAlerta()) ? 3 : 2;
    }

    @Override
    public String almacenamiento() {
        return "Bodega de alimentos, rotacion FEFO";
    }
}

// MedicamentoPIS hereda de AlimentoPIS porque comparte los dias de caducidad pero es mas urgente
class MedicamentoPIS extends AlimentoPIS {
    private boolean requiereFrio;

    public MedicamentoPIS(String codigo, String nombre, int stock, int diasParaCaducar, boolean requiereFrio) {
        super(codigo, nombre, stock, diasParaCaducar);
        this.requiereFrio = requiereFrio;
    }

    @Override
    public int diasAlerta() {
        return 30; // las medicinas alertan con 30 dias de anticipacion
    }

    @Override
    public int prioridadFEFO() {
        // reutilizo la prioridad del alimento con super y le sumo 1 porque las medicinas tienen mayor urgencia
        return super.prioridadFEFO() + 1;
    }

    @Override
    public String almacenamiento() {
        return requiereFrio ? "Refrigeracion controlada 2-8 C" : "Botiquin con llave, temperatura ambiente";
    }
}

class GestorBodegaPIS {

    // coloque polimorfismo estatico sobrecargando despachar con distintos parametros segun como salga el producto
    public String despachar(String codigo, int unidades) {
        return "Despacho estandar -> Codigo: " + codigo + " | Cantidad: " + unidades + " u.";
    }

    public String despachar(String codigo, int unidades, String familiaBeneficiaria) {
        return despachar(codigo, unidades) + " | Destino: " + familiaBeneficiaria;
    }

    public String despachar(String codigo, double kilos) {
        return String.format("Despacho a granel -> Codigo: %s | Peso: %.2f kg", codigo, kilos);
    }

    // use varargs (String...) para mandar varios codigos juntos cuando se arma un kit familiar
    public String despachar(String... codigosKit) {
        return "Despacho Kit Familiar (" + codigosKit.length + " items): " + String.join(", ", codigosKit);
    }
}