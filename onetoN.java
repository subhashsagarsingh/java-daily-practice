// print number 1 to n 


import java.util.*;

public class onetoN {

    public static void main(String args[]){
      Scanner sc = new Scanner(System.in);
      System.out.println("Enter the range value:");
      int range = sc.nextInt();
      int counte = 1;

      while(counte <= range){
        System.out.println(counte + "");
        counte++;
      }
      System.out.println();

    }
    
}
