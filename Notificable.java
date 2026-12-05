// Asignatura: POO
// Autor: Byron Villa
// Problema: como avisar a tiempo cuando un alimento o medicina esta por caducar o se esta acabando en bodega
// Como resolverlo: hago una segunda interfaz Notificable solo para los productos delicados que necesitan mandar alertas urgentes al encargado

package contrato;

// proposito: contrato para productos sensibles que requieren alertas automaticas por caducidad o stock bajo
public interface Notificable {

    // proposito: construye el texto descriptivo de la alerta segun el estado del producto
    // retorno: mensaje detallado con el motivo de la alerta de inventario
    String generarAlertaStock();

    // proposito: evalua si el producto representa una prioridad urgente para despacho inmediato
    // retorno: true si requiere atencion urgente, false si esta en rango normal
    boolean requiereAtencionUrgente();

    // proposito: simula el envio de la alerta al responsable de bodega de la fundacion
    // parametro destinatario: correo o nombre del encargado que recibe el aviso
    // excepcion IllegalArgumentException: si el destinatario es nulo o esta vacio
    void enviarNotificacion(String destinatario) throws IllegalArgumentException;
}