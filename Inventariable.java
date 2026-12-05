// Asignatura: POO
// Autor: Byron Villa
// Problema: como definir las reglas basicas para meter y sacar productos del inventairo de la fundacion sin importar que tipo de producto sea
// Como resolverlo: creo una interfaz Inventariable con los metodos obligatorios de entrada, salida y consulta de stock para que caulquier producto los tenga que implementar

package contrato;

// proposito: contrato que define las operaciones basicas de control de inventario para la fundacion
public interface Inventariable {

    // proposito: registra el ingreso de nuevas unidades al inventario
    // parametro cantidad: numero de unidades que ingresan por donacion o compra
    // excepcion IllegalArgumentException: si la cantidad ingresada es menor o igual a cero
    void registrarEntrada(int cantidad) throws IllegalArgumentException;

    // proposito: descuenta unidades del inventario cuando se entrega ayuda
    // parametro cantidad: numero de unidades a retirar del stock actual
    // retorno: true si el retiro se realizo con exito, false si no alcanza el stock
    // excepcion IllegalArgumentException: si la cantidad solicitada es negativa o cero
    boolean retirarStock(int cantidad) throws IllegalArgumentException;

    // proposito: consulta la cantidad exacta de unidades disponibles en bodega
    // retorno: numero entero con el stock actual del producto
    int consultarStockActual();

    // proposito: verifica si el producto bajo del limite minimo permitido
    // retorno: true si el stock actual es menor o igual al minimo, false en caso contrario
    boolean necesitaReposicion();
}