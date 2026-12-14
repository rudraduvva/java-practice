import java.util.Scanner;
public class Fibo{
    public static void main(String[] args) {
Scanner sc=new Scanner(System.in);
        int n = sc.nextInt();
        int first = 0, second = 1;
        int i = 0;

        System.out.print("Fibonacci Series: ");
        while (i < n) {
            System.out.print(first + " ");
            int next = first + second;
            first = second;
            second = next;
            i++;
        }
    }
}
