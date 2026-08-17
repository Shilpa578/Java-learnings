
import java.util.Scanner;
public class learningnew {
    public static void main(String[] args) {
         System.out.println("Taking input from user");
         Scanner sc= new Scanner(System.in);
          System.out.println("Enter first number");
          //int a= sc.nextInt();
          float a=sc.nextFloat();
           System.out.println("Enter second number");
           //int b= sc.nextInt();
           float b = sc.nextFloat();
           float sum= a+b;
           System.out.println("The sum of these number is");
           System.out.println( sum );
    }
}
