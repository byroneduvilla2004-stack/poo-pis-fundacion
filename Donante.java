package modelo;

/**
 * Asignatura: POO
 * Autor: Byron Villa
 * Problema: Como registrar a los aportantes de la fundacion protegiendo su identificador y datos base.
 * Como resolverlo:
 * Declaro todos los atributos como private y expongo solo getters y setTelefono validado.
 */
public class Donante {

    private String id;
    private String nombre;
    private String telefono;
    private String tipo;

    public Donante(String id, String nombre, String telefono) {
        this(id, nombre, telefono, "Persona Natural");
    }

    public Donante(String id, String nombre, String telefono, String tipo) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("El ID del donante no puede estar vacio.");
        }
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del donante no puede estar vacio.");
        }
        this.id = id.trim();
        this.nombre = nombre.trim();
        setTelefono(telefono);
        this.tipo = (tipo == null || tipo.trim().isEmpty()) ? "General" : tipo.trim();
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getTipo() {
        return tipo;
    }

    //con el setter justificado: el donante puede cambiar de numero telefonico
    public void setTelefono(String telefono) {
        if (telefono == null || telefono.trim().length() < 7) {
            throw new IllegalArgumentException("Telefono invalido para el donante.");
        }
        this.telefono = telefono.trim();
    }

    @Override
    public String toString() {
        return "Donante [" + id + "] " + nombre + " (" + tipo + ") - Tel: " + telefono;
    }
}