import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int square = n * n;
        int sum = 0;
        int temp = n;
        for(int i = square; i > 0; i/=10){
            int digit = i % 10;
            sum += digit;
        }
        if(sum == temp){
            System.out.println("true");
        }else{
            System.out.println("false");
        }
    }
}