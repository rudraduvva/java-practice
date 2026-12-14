import java.util.Scanner;
public class Prime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);        
        System.out.print("Enter the value of n: ");
        int n = sc.nextInt();        
        System.out.println("Prime numbers from 1 to "+ n +" are:"); 
int i,j;       
        for ( i = 2; i <= n; i++) {
            for (j = 2; j < i; j++) {
                if (i % j == 0) {
                    break; // Stop early if a divisor is found
                }
            }                        
            if (j == i) {
                System.out.print(i + " ");
            }
        }        
        
    }
} 
