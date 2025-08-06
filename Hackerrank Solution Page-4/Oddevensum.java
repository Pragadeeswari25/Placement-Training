import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int evenSum = 0;
        int oddSum = 0;
         if(n < 0) {
            n = -n;
        }
        for(int i = n; n > 0; n /= 10) {
            int digit = n % 10;

            if(digit % 2 == 0) {
                evenSum += digit;
            } else {
                oddSum += digit;
            }
        }
      System.out.println(oddSum + " " + evenSum);
    }
}