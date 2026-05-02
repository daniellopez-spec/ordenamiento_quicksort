import java.util.Random;

public class ArregloAleatorio {
    private static final Random ALEATORIO = new Random();
    
    public static int[] arreglo(int cantidad){
        int [] datos = new int [cantidad];
        for (int i = 0; i < cantidad; i++) {
            datos[i] = ALEATORIO.nextInt(100) + 1;
        }
        return datos;
    }
}
