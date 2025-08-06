import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0;
        int product = 1;
        for(int temp = n; temp > 0; temp /= 10 ){
            int digit = temp % 10;
            
            sum += digit;
            product *= digit;
        }
         if(sum == product){
             System.out.println("Spy Number");
         }else{
             System.out.println("Not a Spy Number");
         }                                       
    }
}