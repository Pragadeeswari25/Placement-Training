import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i = 0; i < n; i++){
            int space = n-i-1;
            for(int j = 0; j < space; j++){
                System.out.print("  ");
            }
            int c = 1;
            int star = 2*i+1;
            for(int k = 0; k < star; k++){
                if(k > 0) System.out.print(" ");
                System.out.print(c);
                if(k < star/2)
                    c++;
                else
                    c--;
            }
            System.out.println();
        }
    }
}