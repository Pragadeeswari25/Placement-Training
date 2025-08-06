import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int square = n * n;
         String nStr = Integer.toString(n);
        String nSquare = Integer.toString(square);
        
        if(nSquare.endsWith(nStr)) {
            System.out.println("Automorphic");
        }else{
            System.out.println("Not Automorphic");
        }
    }
}