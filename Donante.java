package integradorpis;

/**
 * Asignatura: POO
 * Autor: Byron Villa
 * Problema: ¿Cómo organizar en la bodega del Centro Familia de Familias a los distintos tipos
 * de donantes (persona natural, empresa e institución pública) sin repetir sus datos básicos,
 * pero sacando un certificado diferente para cada uno?
 * Como resolverlo:
 * voy a crear una clase padre Donante con los datos comunes (id, nombre y telefono)
 * usando protected para que las clases hijas los hereden directo.
 * Luego creo 3 subclases con extends y sobrescribo tipoCertificado() con @Override
 * en cada una para no andar usando if a cada rato.
 */
public class Donante {

    // coloque protected para que las clases hijas puedan usar estos atributos sin pedir getters a cada rato
    protected String id;
    protected String nombre;
    protected String telefono;

    public Donante(String id, String nombre, String telefono) {
        this.id = id;
        this.nombre = nombre;
        this.telefono = telefono;
    }

    public String getNombre() {
        return nombre;
    }

    // este metodo comun se hereda igualito en las 3 subclases para no repetir codigo
    public String obtenerContacto() {
        return nombre + " (Tel: " + telefono + ")";
    }

    // metodo base que despues voy a sobrescribir segun el tipo de donante
    public String tipoCertificado() {
        return "Comprobante general de donacion";
    }
}

// use extends para heredar lo basico de Donante y solo agregar cedula y si es recurrente
class PersonaNatural extends Donante {
    private String cedula;
    private boolean esRecurrente;

    public PersonaNatural(String id, String nombre, String telefono, String cedula, boolean esRecurrente) {
        super(id, nombre, telefono); // con super llamo al constructor del padre para no volver a asignar id, nombre y telefono
        this.cedula = cedula;
        this.esRecurrente = esRecurrente;
    }

    // puse @Override porque una persona natural saca recibo simple con cedula, no factura ni acta
    @Override
    public String tipoCertificado() {
        return "Recibo Simple Personal - CI: " + cedula + (esRecurrente ? " [Donante Frecuente]" : "");
    }

    // metodo propio solo para personas naturales
    public String agradecerPorWhatsApp() {
        return "Mensaje directo enviado a " + nombre + " (" + telefono + ")";
    }
}

class Empresa extends Donante {
    private String ruc;
    private String razonSocial;

    public Empresa(String id, String nombre, String telefono, String ruc, String razonSocial) {
        super(id, nombre, telefono);
        this.ruc = ruc;
        this.razonSocial = razonSocial;
    }

    // sobrescribo para que a las empresas les salga el certificado tributario con RUC
    @Override
    public String tipoCertificado() {
        return "Certificado Tributario SRI - RUC: " + ruc + " (" + razonSocial + ")";
    }

    // metodo especializado solo para empresas
    public double calcularDeduccionImpuesto(double valorDonado) {
        return valorDonado * 0.15;
    }
}

class InstitucionPublica extends Donante {
    private String codigoEntidad;
    private String ministerio;

    public InstitucionPublica(String id, String nombre, String telefono, String codigoEntidad, String ministerio) {
        super(id, nombre, telefono);
        this.codigoEntidad = codigoEntidad;
        this.ministerio = ministerio;
    }

    @Override
    public String tipoCertificado() {
        return "Acta de Transferencia Interinstitucional - Entidad: " + codigoEntidad + " (" + ministerio + ")";
    }

    public String registrarConvenio() {
        return "Convenio marco validado con " + ministerio;
    }
}