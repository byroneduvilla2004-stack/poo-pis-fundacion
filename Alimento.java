// Asignatura: POO
// Autor: Byron Villa
// Problema: como controlar los alimentos donados que tienen fecha de vencimiento y sacar primero los que estan por caducar
// Como resolverlo: heredo de Producto e implemento Notificable para revisar los dias que faltan para que caduque y lanzar alerta si quedan menos de 5 dias

package modelo;

import contrato.Notificable;

public class Alimento extends Producto implements Notificable {

    private int diasParaCaducar;

    public Alimento(String codigo, String nombre, int stock, int stockMinimo, int diasParaCaducar) {
        super(codigo, nombre, stock, stockMinimo);
        this.diasParaCaducar = diasParaCaducar;
    }

    // sobrescritura con enlace dinamico segun los dias de vencimiento
    @Override
    public String calcularPrioridadEntrega() {
        if (diasParaCaducar <= 5) {
            return "ALTA (vence en " + diasParaCaducar + " dias, entregar hoy)";
        } else if (diasParaCaducar <= 15) {
            return "MEDIA (vence en " + diasParaCaducar + " dias)";
        }
        return "NORMAL (vence en " + diasParaCaducar + " dias)";
    }

    @Override
    public String generarAlertaStock() {
        return "ALERTA ALIMENTO: " + nombre + " | Stock: " + stock + " | Caduca en " + diasParaCaducar + " dias.";
    }

    @Override
    public boolean requiereAtencionUrgente() {
        return diasParaCaducar <= 5 || necesitaReposicion();
    }

    @Override
    public void enviarNotificacion(String destinatario) throws IllegalArgumentException {
        if (destinatario == null || destinatario.trim().isEmpty()) {
            throw new IllegalArgumentException("el destinatario no puede estar vacio");
        }
        System.out.println("Notificacion enviada a " + destinatario + " -> " + generarAlertaStock());
    }

    @Override
    public String toString() {
        return super.toString() + " | Tipo: Alimento | Caduca en: " + diasParaCaducar + " dias";
    }
}