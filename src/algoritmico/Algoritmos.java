package algoritmico;

import java.util.*;

public class Algoritmos {

    // Merge sort 
    public static void mergeSort(int[] arr) {
        if (arr.length < 2) return;

        int mid = arr.length / 2;
        int[] left = Arrays.copyOfRange(arr, 0, mid);
        int[] right = Arrays.copyOfRange(arr, mid, arr.length);

        mergeSort(left);
        mergeSort(right);
        merge(arr, left, right);
    }

    private static void merge(int[] arr, int[] left, int[] right) {
        int i = 0, j = 0, k = 0;

        while (i < left.length && j < right.length)
            arr[k++] = left[i] <= right[j] ? left[i++] : right[j++];

        while (i < left.length) arr[k++] = left[i++];
        while (j < right.length) arr[k++] = right[j++];
    }

    // Shell sort
    public static void shellSort(int[] arr) {
        for (int gap = arr.length / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < arr.length; i++) {
                int temp = arr[i];
                int j = i;
                while (j >= gap && arr[j - gap] > temp) {
                    arr[j] = arr[j - gap];
                    j -= gap;
                }
                arr[j] = temp;
            }
        }
    }

    // Counting sort 
    public static void countingSort(int[] arr) {
        int min = Arrays.stream(arr).min().getAsInt();
        int max = Arrays.stream(arr).max().getAsInt();

        int[] count = new int[max - min + 1];

        for (int v : arr) count[v - min]++;

        int index = 0;
        for (int i = 0; i < count.length; i++)
            while (count[i]-- > 0)
                arr[index++] = i + min;
    }

    // Radix sort
    public static void radixSort(int[] arr) {

        List<Integer> negativos = new ArrayList<>();
        List<Integer> positivos = new ArrayList<>();

        for (int v : arr) {
            if (v < 0) negativos.add(-v);
            else positivos.add(v);
        }

        radixSortPositivos(negativos);
        radixSortPositivos(positivos);

        int i = 0;
        for (int j = negativos.size() - 1; j >= 0; j--)
            arr[i++] = -negativos.get(j);

        for (int v : positivos)
            arr[i++] = v;
    }

    private static void radixSortPositivos(List<Integer> list) {
        int max = list.stream().max(Integer::compare).orElse(0);

        for (int exp = 1; max / exp > 0; exp *= 10) {
            List<List<Integer>> buckets = new ArrayList<>();
            for (int i = 0; i < 10; i++) buckets.add(new ArrayList<>());

            for (int num : list)
                buckets.get((num / exp) % 10).add(num);

            list.clear();
            for (List<Integer> bucket : buckets)
                list.addAll(bucket);
        }
    }
}
