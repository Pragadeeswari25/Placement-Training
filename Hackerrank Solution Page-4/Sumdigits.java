import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0;
        if(n < 0){
            n = -n;
        }
        for(int i = n; i > 0; i/=10){
            
            int digit = i % 10;
            sum += digit;
        }
        System.out.println(sum);
    }
}