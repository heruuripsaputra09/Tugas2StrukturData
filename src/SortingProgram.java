public class SortingProgram {
    public static void main(String[] args) throws Exception {

        int[] dataMerge = {8, 3, 5, 1, 7, 2, 9, 4};
        int[] dataCount = {6, 2, 9, 1, 4, 3, 8, 5};

        System.out.println("==== MERGE SORT ====");
        print(dataMerge);
        MergeSort.sort(dataMerge, 0, dataMerge.length - 1);
        print(dataMerge);

        System.out.println("\n==== COUNTING SORT ====");
        print(dataCount);
        int[] hasil = CountingSort.sort(dataCount);
        print(hasil);
    }

    static void print(int[] a) {
        for (int x : a) System.out.print(x + " ");
        System.out.println();
    }
}

// SOAL NOMER 1
class MergeSort {
    static void sort(int[] a, int l, int r) {
        if (l < r) {
            int m = (l + r) / 2;
            sort(a, l, m);
            sort(a, m + 1, r);
            merge(a, l, m, r);
        }
    }

    static void merge(int[] a, int l, int m, int r) {
        int[] temp = new int[r - l + 1];
        int i = l, j = m + 1, k = 0;

        while (i <= m && j <= r) {
            temp[k++] = (a[i] >= a[j]) ? a[i++] : a[j++];
        }

        while (i <= m) temp[k++] = a[i++];
        while (j <= r) temp[k++] = a[j++];

        for (int x = 0; x < temp.length; x++) {
            a[l + x] = temp[x];
        }
    }
}

class CountingSort {

    static int[] sort(int[] a) {
        int max = a[0];
        for (int x : a) if (x > max) max = x;

        int[] c = new int[max + 1];
        for (int x : a) c[x]++;

        int[] out = new int[a.length];
        int idx = 0;

        for (int i = max; i >= 0; i--) {
            while (c[i]-- > 0) {
                out[idx++] = i;
            }
        }
        return out;
    }
}
