package algoritmico;

import java.util.HashSet;
import java.util.Set;

public class Complejidad {

    // Tiempo O(n²)
    public static void solucionNoOptimizada(int[] arr) {
        long start = System.nanoTime();

        for (int i = 0; i < arr.length; i++)
            for (int j = i + 1; j < arr.length; j++)
                if (arr[i] + arr[j] == 0) {}

        System.out.println("No optimizado O(n²): " +
                (System.nanoTime() - start));
    }

    // Tiempo O(n)
    public static void solucionOptimizada(int[] arr) {
        long start = System.nanoTime();
        Set<Integer> set = new HashSet<>();

        for (int v : arr) {
            if (set.contains(-v)) {}
            set.add(v);
        }

        System.out.println("Optimizado O(n): " +
                (System.nanoTime() - start));
    }
}
