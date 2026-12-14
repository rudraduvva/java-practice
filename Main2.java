import java.util.InputMismatchException; 
import java.util.Scanner;

public class Main2 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int a, b, result;
        
        try {
            a = sc.nextInt();
            b = sc.nextInt();
            result = a / b;
            System.out.print(result); 
        } catch (ArithmeticException e) {
            System.out.print("not divided by zero");
        } catch (InputMismatchException e) {
            System.out.println("Invalid input!");
        }
    }
}
