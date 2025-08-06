import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int count = 0;
        int sum = 0;
        int temp = n;
        for(int i = n; i > 0; i/=10) {
            count++;
        }
        int temp2 = n;
        for(; temp2 > 0; temp2/=10){
            int digit = temp2 % 10;
            int power = 1;
            for(int i = 0; i < count; i++){
                power *= digit;
            }
            sum += power;
        }System.out.println(sum == temp);
        
    }
}