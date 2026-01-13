package Array;
import java.util.Scanner;
public class Salary {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input number of employees
        System.out.print("Enter number of employees: ");
        int n = sc.nextInt();

        int[] salaries = new int[n];

        // Input salaries
        System.out.println("Enter salaries of employees:");
        for (int i = 0; i < n; i++) {
            salaries[i] = sc.nextInt();
        }

        // Find maximum salary
        int maxSalary = salaries[0]; // assume first salary is max
        for (int i = 1; i < n; i++) {
            if (salaries[i] > maxSalary) {
                maxSalary = salaries[i]; // update max if current salary is higher
            }
        }
        // Output highest salary
        System.out.println("Highest Salary: " + maxSalary);

        sc.close();
    }
}
