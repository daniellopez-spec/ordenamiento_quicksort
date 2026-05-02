public class ImprimirArreglo {

    public static void imprimir(String mensaje, int[] arreglo){
        System.out.println(mensaje + " : " + " [ ");
        for (int i = 0; i < arreglo.length; i++) {
            System.out.print(arreglo[i]);
            if (i < arreglo.length - 1) {
                System.out.print(",");
            }
        }
        System.out.println(" ] ");
    }
} 

