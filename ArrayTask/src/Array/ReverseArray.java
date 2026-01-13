package Array;
import java.util.Scanner;
public class ReverseArray {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input number of elements
        System.out.print("Enter number of product IDs: ");
        int n = sc.nextInt();

        int[] productIDs = new int[n];

        // Input array elements
        System.out.println("Enter product IDs:");
        for (int i = 0; i < n; i++) {
            productIDs[i] = sc.nextInt();
        }

        // Print reversed array
        System.out.print("Reversed Array: ");
        for (int i = n - 1; i >= 0; i--) {
            System.out.print(productIDs[i] + " ");
        }

        sc.close();
	}
}
