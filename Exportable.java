package modelo;

/*
 * Nombre: Byron Villa
 * Problema: necesito sacar los datos de mis productos y beneficiarios separados por punto y coma para mostrar reportes.
 * Solución: cree esta interfaz para obligar a que cada clase que la use tenga su propio metodo de exportar a CSV.
 */
public interface Exportable {
    // aqui devuelvo los datos en una sola linea separados por punto y coma
    String exportarCSV();
}