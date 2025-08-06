import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner sc = new Scanner(System.in);
        int cost1 = sc.nextInt();
        int Quantity1 = sc.nextInt();
        int cost2 = sc.nextInt();
        int Quantity2 = sc.nextInt();
        int cost3 = sc.nextInt();
        int Quantity3 = sc.nextInt();
        int budget = sc.nextInt();
        
        double beforeTax = (cost1 * Quantity1) + (cost2 * Quantity2) + (cost3 * Quantity3);
        double tax = beforeTax * 0.10;
        double afterTax = beforeTax + tax;
        
        System.out.printf("Total (Before Tax): %.2f\n",beforeTax);
        System.out.printf("Total (After Tax): %.2f\n",afterTax);
        
        if(afterTax <= budget){
            System.out.println("Within Budget");
        }else{
            System.out.println("Over Budget");
        }
        
    }
}