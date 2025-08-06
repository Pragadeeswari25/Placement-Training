import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        
        if (n == 0) {
           System.out.println(1);
         } else {
           int count = 0;
            while (n != 0) {
            count++;
            n = n / 10;
    }
    System.out.println(count);
}

        
    }
}