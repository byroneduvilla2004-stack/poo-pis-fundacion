package modelo;

/**
 * Asignatura: POO
 * Autor: Byron Villa
 * Problema: Como mostrar datos de familias beneficiarias sin exponer su cedula completa ni permitir cambios externos.
 * Como resolverlo:
 * Enmascaro la cedula en el getter y dejo actualizarIntegrantes con acceso de paquete (sin public ni private).
 */
public class Beneficiario {

    private String cedula;
    private String nombreFamilia;
    private int integrantes;

    public Beneficiario(String cedula, String nombreFamilia, int integrantes) {
        if (cedula == null || cedula.trim().length() < 6) {
            throw new IllegalArgumentException("Cedula invalida.");
        }
        if (nombreFamilia == null || nombreFamilia.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre de la familia es obligatorio.");
        }
        if (integrantes <= 0) {
            throw new IllegalArgumentException("La familia debe tener al menos 1 integrante.");
        }
        this.cedula = cedula.trim();
        this.nombreFamilia = nombreFamilia.trim();
        this.integrantes = integrantes;
    }

    // devuelve la cedula enmascarada para proteger datos personales (ej. 171****345)
    public String getCedulaEnmascarada() {
        String inicio = cedula.substring(0, 3);
        String fin = cedula.substring(cedula.length() - 3);
        return inicio + "****" + fin;
    }

    // modificador de acceso de paquete: solo clases dentro de 'modelo' pueden llamarlo
    void actualizarIntegrantes(int nuevosIntegrantes) {
        if (nuevosIntegrantes <= 0) {
            throw new IllegalArgumentException("El numero de integrantes debe ser mayor a cero.");
        }
        this.integrantes = nuevosIntegrantes;
    }

    public String getNombreFamilia() {
        return nombreFamilia;
    }

    public int getIntegrantes() {
        return integrantes;
    }

    @Override
    public String toString() {
        return "Beneficiario: " + nombreFamilia + " | CI: " + getCedulaEnmascarada() + " | Integrantes: " + integrantes;
    }
}