import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i = 1; i <= n; i++){
            int space = n-i;
            for(int j = 0; j < space; j++){
                System.out.print(" ");
            }
            for(int k = 1; k <= i; k++){
                System.out.print(k+" ");
            }
            System.out.println();
        }
    }
}