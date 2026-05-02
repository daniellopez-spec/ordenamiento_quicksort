public class Quicksort {
    public static void quick(int arreglo[], int izquierda, int derecha){
        if(izquierda < derecha){
            // Llamar una funcion que ordene hasta el pivote
            int indiceParticion = Particion.particion(arreglo, izquierda, derecha);
            quick(arreglo, izquierda, indiceParticion);
            quick(arreglo, indiceParticion + 1, derecha);
            
        }
    }
}
