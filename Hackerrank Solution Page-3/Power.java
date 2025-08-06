import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int base = sc.nextInt();
        int exponent = sc.nextInt();
        int power = 1;
        for(int i = 1; i <= exponent; i++){
            power *= base;
        }
        System.out.println(power);
    }
}