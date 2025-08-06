import java.util.*;
public class Hollowpattern {
      public static void main(String[] args) {
    	  Scanner sc = new Scanner(System.in);
    	  int n = sc.nextInt();
    	  for(int i = 0; i < n; i++) {
    		  int space = n-i-1;
    		  for(int j = 0; j < space; j++) {
    			  System.out.print(" ");
    		  }
    		  int star = 2*i-1;
    		  for(int k = 0;k < star; k++) {
    			  if(k == 0 || k == star-1 || i == n-1) {
    				  System.out.print("*");
    			  }else {
    				  System.out.print(" ");
    			  }
    		  }
    		  System.out.println();
    	  }
      }
}
