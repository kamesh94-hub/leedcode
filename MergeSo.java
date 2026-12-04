
import java.util.Scanner;

public class MergeSort {

    static void getArray(int arr[], Scanner sc) {
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
    }
    static int[] mergeArrays(int a[], int b[]) {
        int c[] = new int[a.length + b.length];

        for (int i = 0; i < a.length; i++) {
            c[i] = a[i];
        }

        for (int i = 0; i < b.length; i++) {
            c[a.length + i] = b[i];
        }

        return c;
    }
    static void mergeSort(int arr[], int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;

            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);

            merge(arr, left, mid, right);
        }
    }
    static void merge(int arr[], int left, int mid, int right) {
        int a[] = new int[mid - left + 1];
        int b[] = new int[right - mid];

        for (int i = 0; i < a.length; i++)
            a[i] = arr[left + i];

        for (int j = 0; j < b.length; j++)
            b[j] = arr[mid + 1 + j];

        int i = 0, j = 0, k = left;

        while (i < a.length && j < b.length) {
            if (a[i] <= b[j])
                arr[k++] = a[i++];
            else
                arr[k++] = b[j++];
        }

        while (i < a.length)
            arr[k++] = a[i++];

        while (j < b.length)
            arr[k++] = b[j++];
    }

    static void display(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first array size: ");
        int n1 = sc.nextInt();

        int a[] = new int[n1];

        System.out.println("Enter first array elements:");
        getArray(a, sc);

        System.out.print("Enter second array size: ");
        int n2 = sc.nextInt();

        int b[] = new int[n2];

        System.out.println("Enter second array elements:");
        getArray(b, sc);

        int c[] = mergeArrays(a, b);

        System.out.println("Combined Array:");
        display(c);

        mergeSort(c, 0, c.length - 1);

        System.out.println("Sorted Array:");
        display(c);

        sc.close();
    }
}
