import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int temp = n;
        int reverse = 0;
        while(n > 0){
            int digit = n % 10;
            reverse = reverse * 10 + digit;
            n/=10;
                
            }
        if(reverse == temp){
            System.out.println("true");
        }else if(n < 0){
            System.out.println("false");
        }else{
            System.out.println("false");
        }
    }
}