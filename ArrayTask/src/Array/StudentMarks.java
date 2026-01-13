package Array;
import java.util.Scanner;
public class StudentMarks {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input number of subjects
        System.out.print("Enter number of subjects: ");
        int n = sc.nextInt();

        int[] marks = new int[n]; // array to store marks

        // Input marks for each subject
        System.out.println("Enter marks of each subject:");
        for (int i = 0; i < n; i++) {
            marks[i] = sc.nextInt();
        }
        
     // Calculate total marks
        int total = 0;
        for (int i = 0; i < n; i++) {
            total += marks[i];
        }

        // Output total marks
        System.out.println("Total Marks: " + total);

        sc.close();
    }
}
