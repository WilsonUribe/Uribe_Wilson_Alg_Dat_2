package algoritmico;

import java.util.concurrent.ThreadLocalRandom;

public class Matriz {

    public static int[][] generarMatriz(int filas, int columnas) {
        int[][] matriz = new int[filas][columnas];

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                matriz[i][j] = ThreadLocalRandom.current()
                        .nextInt(-1_000_000, 1_000_001);
            }
        }
        return matriz;
    }
}
