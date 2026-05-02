
/**
 *
 * @author Steve
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Crear un arreglo aleatorio de numeros del 1 al 10
        int [] arreglo = ArregloAleatorio.arreglo(10);
        // Imprimir arreglo desordenado
        ImprimirArreglo.imprimir("Arreglo desordenado", arreglo);
        // Ordenar empleando quicksort
        Quicksort.quick(arreglo, 0, arreglo.length - 1);
        // Imprimir arreglo ordenado
        ImprimirArreglo.imprimir("Arreglo ordenado", arreglo);
    }
    
}
