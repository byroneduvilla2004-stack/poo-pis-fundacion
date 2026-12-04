package modelo;

/*
 * Nombre: Byron Villa
 * Problema: necesito controlar a las familias que reciben las cosas y verificar que su cedula tenga 10 digitos.
 * Solución: cree Beneficiario usando Validable y Exportable, y tape parte de la cedula al exportar por privacidad.
 */
public class Beneficiario implements Validable, Exportable {
    private String cedula;
    private String nombre;
    private int integrantesFamilia;

    public Beneficiario(String cedula, String nombre, int integrantesFamilia) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.integrantesFamilia = integrantesFamilia;
    }

    @Override
    public boolean validar() {
        // aqui compruebo que la cedula tenga 10 numeros exactos y que haya minimo 1 persona en la familia
        if (cedula == null || !cedula.matches("\\d{10}")) return false;
        if (nombre == null || nombre.trim().isEmpty()) return false;
        return integrantesFamilia > 0;
    }

    @Override
    public String getMensajeValidacion() {
        if (cedula == null || !cedula.matches("\\d{10}")) return "cedula invalida (debe tener 10 numeros)";
        if (nombre == null || nombre.trim().isEmpty()) return "nombre del beneficiario vacio";
        if (integrantesFamilia <= 0) return "debe haber al menos 1 integrante en la familia";
        return "Beneficiario verificado correctamente";
    }

    @Override
    public String exportarCSV() {
        // tapo los numeros del medio de la cedula con asteriscos para cuidar los datos personales
        String cedulaProtegida = (cedula != null && cedula.length() == 10)
                ? cedula.substring(0, 3) + "****" + cedula.substring(7)
                : "INVALIDA";
        return cedulaProtegida + ";" + nombre + ";" + integrantesFamilia + ";" + (validar() ? "ACTIVO" : "RECHAZADO");
    }

    public String getNombre() { return nombre; }
    public String getCedula() { return cedula; }
}