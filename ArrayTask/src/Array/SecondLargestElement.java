package Array;
import java.util.Scanner;
public class SecondLargestElement {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input number of elements
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        // Input array elements
        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Initialize first and second largest
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            if (arr[i] > largest) {
                secondLargest = largest; // previous largest becomes second largest
                largest = arr[i];        // update largest
            } else if (arr[i] > secondLargest && arr[i] != largest) {
                // update second largest if current number is between largest and secondLargest
                secondLargest = arr[i];
            }
        }

        // Output second largest element
        System.out.println("Second Largest: " + secondLargest);

        sc.close();
    }
}
