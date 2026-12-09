
public class MergeSort {

    static void merge(int a[], int l, int m, int r) {

        int n1 = m - l + 1;
        int n2 = r - m;

        int left[] = new int[n1];
        int right[] = new int[n2];

        for (int i = 0; i < n1; i++)
            left[i] = a[l + i];

        for (int j = 0; j < n2; j++)
            right[j] = a[m + 1 + j];

        int i = 0, j = 0, k = l;

        while (i < n1 && j < n2) {
            if (left[i] <= right[j])
                a[k++] = left[i++];
            else
                a[k++] = right[j++];
        }

        while (i < n1)
            a[k++] = left[i++];

        while (j < n2)
            a[k++] = right[j++];
    }

    static void sort(int a[], int l, int r) {

        if (l < r) {
            int m = (l + r) / 2;

            sort(a, l, m);
            sort(a, m + 1, r);

            merge(a, l, m, r);
        }
    }

    public static void main(String[] args) {

        int a[] = {38, 27, 43, 3, 9, 82, 10};

        sort(a, 0, a.length - 1);

        System.out.print("Sorted Array: ");

        for (int n : a)
            System.out.print(n + " ");
    }
}
