import java.util.LinkedList;
import java.util.Scanner;

public class Main3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Added <Integer> inside the second brackets for older Java compatibility
        LinkedList<Integer> list = new LinkedList<Integer>();

        int n = sc.nextInt();

        // Create
        for (int i = 0; i < n; i++) {
            list.add(sc.nextInt());
        }

        // Read
        System.out.println("Original LinkedList: " + list);

        // Update
        int updateIndex = sc.nextInt();
        int newValue = sc.nextInt();
        list.set(updateIndex, newValue);
        System.out.println("After Update: " + list);

        // Delete
        int deleteIndex = sc.nextInt();
        list.remove(deleteIndex);
        System.out.println("After Delete: " + list);

        sc.close();
    }
}
