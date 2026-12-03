import java.util.*;

public class Evennumber {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input value of n
        System.out.print("Enter n: ");
        int n = sc.nextInt();

        // Print even numbers
        for (int i = 2; i <= n; i += 2) {
            System.out.println(i);
        }

        sc.close();
    }
}
