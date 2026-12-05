// Asignatura: POO
// Autor: Byron Villa
// Problema: como gestionar los medicamentos del dispensario sabiendo cuales piden receta medica y cuales tienen poco stock
// Como resolverlo: creo la clase Medicina que extiende Producto e implementa Notificable para dar prioridad critica cuando hay pocas unidades o vencen pronto

package modelo;

import contrato.Notificable;

public class Medicina extends Producto implements Notificable {

    private boolean requiereReceta;
    private int diasParaCaducar;

    public Medicina(String codigo, String nombre, int stock, int stockMinimo, boolean requiereReceta, int diasParaCaducar) {
        super(codigo, nombre, stock, stockMinimo);
        this.requiereReceta = requiereReceta;
        this.diasParaCaducar = diasParaCaducar;
    }

    // sobrescritura especifica para medicinas
    @Override
    public String calcularPrioridadEntrega() {
        if (necesitaReposicion() || diasParaCaducar <= 10) {
            return "CRITICA (medicamento escaso o proximo a vencer)";
        }
        return requiereReceta ? "CONTROLADA (entregar solo con receta)" : "ESTANDAR (venta libre)";
    }

    @Override
    public String generarAlertaStock() {
        return "ALERTA MEDICINA: " + nombre + " | Stock: " + stock + " | Receta: " + (requiereReceta ? "Si" : "No");
    }

    @Override
    public boolean requiereAtencionUrgente() {
        return necesitaReposicion() || diasParaCaducar <= 10;
    }

    @Override
    public void enviarNotificacion(String destinatario) throws IllegalArgumentException {
        if (destinatario == null || destinatario.trim().isEmpty()) {
            throw new IllegalArgumentException("falta el correo del encargado medico");
        }
        System.out.println("Notificacion medica enviada a " + destinatario + " -> " + generarAlertaStock());
    }

    @Override
    public String toString() {
        return super.toString() + " | Tipo: Medicina | Receta: " + (requiereReceta ? "Si" : "No");
    }
}