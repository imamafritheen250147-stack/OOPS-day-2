
public class SelectionSort {
    public static void main(String[] args) {

        int arr[] = {64, 25, 12, 22, 11};

        System.out.print("Original Array: ");

        for (int n : arr)
            System.out.print(n + " ");

        for (int i = 0; i < arr.length - 1; i++) {

            int min = i;

            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[min])
                    min = j;
            }

            int temp = arr[i];
            arr[i] = arr[min];
            arr[min] = temp;
        }

        System.out.print("\nSorted Array: ");

        for (int n : arr)
            System.out.print(n + " ");
    }
}
