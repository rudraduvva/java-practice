import java.util.Scanner;
public class ArmstrongNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int temp = n;
        int r, sum = 0;

        while (n > 0) {
            r = n % 10;              // Extract the last digit (remainder)
            sum = sum + (r * r * r); // Cube the digit and add to sum
            n = n / 10;              // Remove the last digit
        }

        if (temp == sum) {
            System.out.println(temp + " is an Armstrong number.");
        } else {
            System.out.println(temp + " is not an Armstrong number.");
        }
        sc.close();
    }
}
