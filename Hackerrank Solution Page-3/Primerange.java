import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt(), b = sc.nextInt();
        int prime = 0;

        for(int start = a; start <= b; start++) {
            if(start < 2) continue;

            int factorCount = 0;
            for(int i = 1; i <= start; i++) {
                if(start % i == 0) {
                    factorCount++;
                }
            }

            if(factorCount == 2) {
                System.out.print(start + " ");
                prime++;
            }
        }

        if(prime == 0) {
            System.out.print("No prime numbers");
        }
    }
}