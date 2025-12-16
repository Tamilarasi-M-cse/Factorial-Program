import java.util.*;
import java.util.Scanner;

public class FactorialProgram {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
         System.out.print("Enter a Number:");
        int num = sc.nextInt();
        long factorial= 1;
        for(int i = 1;i<=num;i++)
        {
            factorial = factorial* i;
        }
        System.out.printf("Factorial of a number %d = %d",num, factorial);
    }
    
}
