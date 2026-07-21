
import java.util.*;
public class SwapFun {
    
    public static void swap(int a, int b){
       
        // swap 
        int temp = a;
        a=b;
        b=temp;

        System.out.println("a =" +a);
        System.out.println("b =" +b);
    }

    public static void main(String args[]){
        // swap - value exchange 10
        Scanner sc = new Scanner(System.in);
        System.out.println("Before swapping value:");

        System.out.println("Enter the value of a:");
        int a = sc.nextInt();
        System.out.println("Enter the value of b:");
        int b = sc.nextInt();
        
        System.out.println("After swapping value:");
        swap(a,b);
    }
}
