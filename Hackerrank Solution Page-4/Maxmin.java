import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if(n < 0){
            n = -n;
        }
        if(n == 0){
            System.out.println("0 0");
            return;
        }
        int max_digit = 0;
        int min_digit = 9;
        for(int i = n; i > 0; i/=10){
            int digit = i % 10;
            if(digit > max_digit){
              max_digit = digit;  
            }
            if(digit < min_digit){
                min_digit = digit;
            }
        }
        System.out.println(max_digit + " " + min_digit);
    }
}