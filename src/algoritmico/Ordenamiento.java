package algoritmico;

import java.util.Arrays;

public class Ordenamiento {

    public static int[] aplanarMatriz(int[][] matriz) {
        int[] arr = new int[matriz.length * matriz[0].length];
        int k = 0;

        for (int[] fila : matriz)
            for (int v : fila)
                arr[k++] = v;

        return arr;
    }

    public static void ordenar(int[] arr) {
        Arrays.sort(arr);
    }

    public static void medir(String nombre, Runnable algoritmo) {
        long start = System.nanoTime();
        algoritmo.run();
        System.out.println(nombre + ": " +
                (System.nanoTime() - start));
    }
}
