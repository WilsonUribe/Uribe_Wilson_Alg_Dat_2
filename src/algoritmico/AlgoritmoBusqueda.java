package algoritmico;
import java.util.Arrays;

public class AlgoritmoBusqueda {

    public static boolean busquedaSecuencial(int[] arr, int x) {
        for (int v : arr)
            if (v == x) return true;
        return false;
    }

    public static int busquedaBinaria(int[] arr, int x) {
        return Arrays.binarySearch(arr, x);
    }

    // Interpolación 
    public static int busquedaInterpolacion(int[] arr, int x) {

        int low = 0;
        int high = arr.length - 1;

        while (low <= high && x >= arr[low] && x <= arr[high]) {

            if (arr[high] == arr[low]) {
                return arr[low] == x ? low : -1;
            }

            long num = (long) (x - arr[low]) * (high - low);
            long den = arr[high] - arr[low];
            int pos = (int) (low + num / den);

            if (pos < low || pos > high) break;

            if (arr[pos] == x) return pos;
            if (arr[pos] < x) low = pos + 1;
            else high = pos - 1;
        }
        return -1;
    }
}
