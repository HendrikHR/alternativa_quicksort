/**
 * QuickSortPivotComparison.java
 *
 * Comparación entre:
 *  - QuickSort ORIGINAL: pivote = último elemento (Lomuto)
 *  - QuickSort ALTERNATIVO: pivote = elemento en posición media (mid index)
 *
 * Se usa la MISMA partición Lomuto en ambos:
 *  - Para MIDDLE_PIVOT se mueve el pivote mid a la posición high antes de particionar.
 *
 * Métricas:
 *  - comparisons, swaps, recursiveCalls, maxDepth
 *
 * Escenarios:
 *  - Ordenado
 *  - Inverso
 *  - Aleatorio
 *  - Repetidos
 *  - CasiOrdenado
 *
 * Compilar:
 *   javac QuickSortPivotComparison.java
 *
 * Ejecutar (CSV en consola):
 *   java QuickSortPivotComparison
 *
 * Guardar CSV:
 *   java QuickSortPivotComparison > results.csv
 *
 * CSV:
 * scenario,n,variant,comparisons,swaps,recursiveCalls,maxDepth
 */
import java.util.Arrays;
import java.util.Random;

public class QuickSortPivotComparison {

    public enum Variant {
        LAST_PIVOT,     // original: pivote al final
        MIDDLE_PIVOT    // alternativa: pivote en el medio del subarreglo
    }

    public static final class Stats {
        public long comparisons = 0;
        public long swaps = 0;
        public long recursiveCalls = 0;
        public int maxDepth = 0;

        public void updateDepth(int depth) {
            if (depth > maxDepth) maxDepth = depth;
        }
    }

    // ---------------------------
    // API pública
    // ---------------------------
    public static Stats quickSort(int[] a, Variant variant) {
        Stats st = new Stats();
        quickSort(a, 0, a.length - 1, variant, st, 1);
        return st;
    }

    private static void quickSort(int[] a, int low, int high, Variant variant, Stats st, int depth) {
        st.recursiveCalls++;
        st.updateDepth(depth);

        if (low >= high) return;

        int p = partitionLomuto(a, low, high, variant, st);
        quickSort(a, low, p - 1, variant, st, depth + 1);
        quickSort(a, p + 1, high, variant, st, depth + 1);
    }

    /**
     * Partición Lomuto:
     * - LAST_PIVOT: pivote = a[high]
     * - MIDDLE_PIVOT: pivote = a[mid] donde mid = (low+high)/2, se intercambia con high y se procede igual
     */
    private static int partitionLomuto(int[] a, int low, int high, Variant variant, Stats st) {
        if (variant == Variant.MIDDLE_PIVOT) {
            int mid = low + (high - low) / 2;
            swap(a, mid, high, st); // mueve pivote medio al final
        }

        int pivot = a[high];
        int i = low;

        for (int j = low; j < high; j++) {
            st.comparisons++;              // a[j] <= pivot
            if (a[j] <= pivot) {
                swap(a, i, j, st);
                i++;
            }
        }
        swap(a, i, high, st); // coloca pivote en su lugar
        return i;
    }

    private static void swap(int[] a, int i, int j, Stats st) {
        if (i == j) return;
        int tmp = a[i];
        a[i] = a[j];
        a[j] = tmp;
        st.swaps++;
    }

    // ---------------------------
    // Escenarios
    // ---------------------------
    private static int[] scenarioSorted(int n) {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = i;
        return a;
    }

    private static int[] scenarioReverse(int n) {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = n - i;
        return a;
    }

    private static int[] scenarioRandom(int n, long seed) {
        Random rnd = new Random(seed);
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = rnd.nextInt(n * 10 + 1);
        return a;
    }

    private static int[] scenarioManyDuplicates(int n, long seed) {
        Random rnd = new Random(seed);
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = rnd.nextInt(10); // 0..9
        return a;
    }

    private static int[] scenarioNearlySorted(int n, long seed) {
        Random rnd = new Random(seed);
        int[] a = scenarioSorted(n);
        int k = Math.max(1, n / 50); // ~2%
        for (int t = 0; t < k; t++) {
            int i = rnd.nextInt(n);
            int j = rnd.nextInt(n);
            int tmp = a[i];
            a[i] = a[j];
            a[j] = tmp;
        }
        return a;
    }

    // ---------------------------
    // Utilidades
    // ---------------------------
    private static boolean isSorted(int[] a) {
        for (int i = 1; i < a.length; i++) {
            if (a[i - 1] > a[i]) return false;
        }
        return true;
    }

    private static int[] copy(int[] a) {
        return Arrays.copyOf(a, a.length);
    }

    // ---------------------------
    // MAIN: benchmark + CSV
    // ---------------------------
    public static void main(String[] args) {
        String[] scenarios = {"Ordenado", "Inverso", "Aleatorio", "Repetidos", "CasiOrdenado"};
        int[] sizes = {1000, 2000, 5000, 10000, 20000};
        long seed = 42L;

        System.out.println("scenario,n,variant,comparisons,swaps,recursiveCalls,maxDepth");

        for (String sc : scenarios) {
            for (int n : sizes) {
                int[] base;
                switch (sc) {
                    case "Ordenado":
                        base = scenarioSorted(n);
                        break;
                    case "Inverso":
                        base = scenarioReverse(n);
                        break;
                    case "Aleatorio":
                        base = scenarioRandom(n, seed);
                        break;
                    case "Repetidos":
                        base = scenarioManyDuplicates(n, seed);
                        break;
                    case "CasiOrdenado":
                        base = scenarioNearlySorted(n, seed);
                        break;
                    default:
                        throw new IllegalStateException("Escenario no soportado: " + sc);
                }

                for (Variant v : Variant.values()) {
                    int[] a = copy(base);
                    Stats st = quickSort(a, v);

                    if (!isSorted(a)) {
                        throw new RuntimeException("QuickSort falló. Escenario=" + sc + " n=" + n + " variante=" + v);
                    }

                    System.out.printf("%s,%d,%s,%d,%d,%d,%d%n",
                            sc, n, v.name(), st.comparisons, st.swaps, st.recursiveCalls, st.maxDepth);
                }
            }
        }
    }
}