public class Particion {
    public static int particion(int[] arreglo, int izquierda, int derecha){
        int pivote = arreglo[izquierda];
        
        while (true){
            while (arreglo[izquierda] < pivote){
                izquierda++;
            }
            while (arreglo[derecha] > pivote){
                derecha--;
            }
            if (izquierda >= derecha){
                return derecha;
            }
            int temporal = arreglo[izquierda];
            arreglo[izquierda] = arreglo[derecha];
            arreglo[derecha] = temporal;
            izquierda++;
            derecha--;
        }
    }
}
