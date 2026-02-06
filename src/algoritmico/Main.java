package algoritmico;

public class Main {

    public static void main(String[] args) {

        int[][] matriz = Matriz.generarMatriz(1000, 1000);
        int[] arreglo = Ordenamiento.aplanarMatriz(matriz);

        int x = arreglo[arreglo.length / 2];

        // Busqueda
        AlgoritmoBusqueda.busquedaSecuencial(arreglo, x);
        AlgoritmoBusqueda.busquedaSecuencial(arreglo, -x);

        Ordenamiento.ordenar(arreglo);

        AlgoritmoBusqueda.busquedaBinaria(arreglo, x);
        AlgoritmoBusqueda.busquedaInterpolacion(arreglo, x);

        // Ordenamiento
        Ordenamiento.medir("Merge Sort", () -> Algoritmos.mergeSort(arreglo.clone()));
        Ordenamiento.medir("Shell Sort", () -> Algoritmos.shellSort(arreglo.clone()));
        Ordenamiento.medir("Counting Sort", () -> Algoritmos.countingSort(arreglo.clone()));
        Ordenamiento.medir("Radix Sort", () -> Algoritmos.radixSort(arreglo.clone()));

        // Conplejidad
        Complejidad.solucionNoOptimizada(arreglo);
        Complejidad.solucionOptimizada(arreglo);
    }
}
