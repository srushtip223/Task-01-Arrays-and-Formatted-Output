
import java.util.Arrays;
import java.util.Scanner;

public class ArrayOperations {

    public static int sum(int arr[]) {
        int total = 0;

        for (int i = 0; i < arr.length; i++) {
            total += arr[i];
        }

        return total;
    }

    public static double average(int arr[]) {
        return (double) sum(arr) / arr.length;
    }

    public static int largest(int arr[]) {
        int max = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        return max;
    }

    public static int smallest(int arr[]) {
        int min = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
        }

        return min;
    }

    public static void sort(int arr[]) {
        Arrays.sort(arr);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Invalid size.");
        } 
        else if (n == 0) {
            System.out.println("Array is empty.");
        } 
        else {
            int arr[] = new int[n];

            System.out.println("Enter the elements:");

            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }

            System.out.printf("%-15s : %d%n", "Sum", sum(arr));
            System.out.printf("%-15s : %.2f%n", "Average", average(arr));
            System.out.printf("%-15s : %d%n", "Largest", largest(arr));
            System.out.printf("%-15s : %d%n", "Smallest", smallest(arr));

            sort(arr);

            System.out.printf("%-15s : %s%n", "Sorted values", Arrays.toString(arr));
        }

        sc.close();
    }
}
