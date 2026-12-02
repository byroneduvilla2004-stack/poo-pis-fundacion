package integradorpis;

/**
 * Asignatura: POO
 * Autor: Byron Villa
 * Problema: ¿Cómo registrar los movimientos de la bodega (ingresos por donación, despachos
 * a familias y bajas por caducidad) sabiendo que unos suman stock y otros restan,
 * sin mezclar los datos del donante con los de salida?
 * Como resolverlo:
 * voy a hacer una clase padre abstract class Movimiento con los datos comunes y dos
 * métodos abstractos (calcularImpactoStock y generarComprobante).
 * En IngresoDonacion meto un objeto Donante por composición, y en cada subclase pongo
 * @Override para que cada movimiento sepa si suma o resta unidades del inventario.
 */
public abstract class Movimiento {

    // atributos comunes para cualquier movimiento de entrada o salida
    protected String idMovimiento;
    protected String codigoProducto;
    protected int cantidad;
    protected String responsable;

    public Movimiento(String idMovimiento, String codigoProducto, int cantidad, String responsable) {
        this.idMovimiento = idMovimiento;
        this.codigoProducto = codigoProducto;
        this.cantidad = cantidad;
        this.responsable = responsable;
    }

    // metodo heredado para armar la primera parte del reporte sin repetir texto
    public String resumenBase() {
        return "[" + idMovimiento + "] Prod: " + codigoProducto + " | Cant: " + cantidad + " | Resp: " + responsable;
    }

    // los puse abstract para obligar a que cada subclase defina si suma o resta stock y su propio comprobante
    public abstract int calcularImpactoStock();
    public abstract String generarComprobante();
}

class IngresoDonacion extends Movimiento {
    // aqui use composicion (un ingreso tiene un Donante) en vez de herencia, porque un movimiento no es un donante
    private Donante donante;

    public IngresoDonacion(String idMovimiento, String codigoProducto, int cantidad, String responsable, Donante donante) {
        super(idMovimiento, codigoProducto, cantidad, responsable);
        this.donante = donante;
    }

    @Override
    public int calcularImpactoStock() {
        return +cantidad; // como es ingreso por donacion, devuelve positivo para sumar al stock
    }

    @Override
    public String generarComprobante() {
        return resumenBase() + " -> INGRESO (+" + cantidad + ") | Donante: " + donante.getNombre();
    }

    public String emitirRespaldoDonante() {
        return donante.tipoCertificado();
    }
}

class DespachoBeneficiario extends Movimiento {
    private String familiaBeneficiaria;
    private String supervisorAutoriza;

    public DespachoBeneficiario(String idMovimiento, String codigoProducto, int cantidad, String responsable, String familiaBeneficiaria, String supervisorAutoriza) {
        super(idMovimiento, codigoProducto, cantidad, responsable);
        this.familiaBeneficiaria = familiaBeneficiaria;
        this.supervisorAutoriza = supervisorAutoriza;
    }

    @Override
    public int calcularImpactoStock() {
        return -cantidad; // como es entrega a familia, devuelve negativo para descontar del stock
    }

    @Override
    public String generarComprobante() {
        return resumenBase() + " -> DESPACHO (-" + cantidad + ") | Familia: " + familiaBeneficiaria + " | Autorizo: " + supervisorAutoriza;
    }

    public String validarActaEntrega() {
        return "Acta firmada por familia " + familiaBeneficiaria;
    }
}

class BajaCaducidad extends Movimiento {
    private String motivoMerma;
    private int diasVencido;

    public BajaCaducidad(String idMovimiento, String codigoProducto, int cantidad, String responsable, String motivoMerma, int diasVencido) {
        super(idMovimiento, codigoProducto, cantidad, responsable);
        this.motivoMerma = motivoMerma;
        this.diasVencido = diasVencido;
    }

    @Override
    public int calcularImpactoStock() {
        return -cantidad; // tambien resta unidades porque el producto ya se daño o vencio
    }

    @Override
    public String generarComprobante() {
        return resumenBase() + " -> BAJA MERMA (-" + cantidad + ") | Motivo: " + motivoMerma + " (" + diasVencido + " dias vencido)";
    }

    public String emitirInformeDesecho() {
        return "Informe sanitario generado para " + codigoProducto;
    }
}