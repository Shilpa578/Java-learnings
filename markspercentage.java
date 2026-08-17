import java.util.Scanner;
public class markspercentage {
   public static void main(String[] args) {
     Scanner sc= new Scanner(System.in);
    System.out.println("Marks are out of 100");
    System.out.println("Enter marks of subject 1");
    int a = sc.nextInt();
    System.out.println("Enter marks of subject 2");
    int b = sc.nextInt();
    System.out.println("Enter marks of subject 3");
    int c=sc.nextInt();
    System.out.println("enter marks of subject 4");
    int d =sc.nextInt();
    System.out.println("Enter marks of subject 5");
    int e=sc.nextInt();
    int total=a+b+c+d+e;
    float percentage=(total/500.0f)*100;
    System.out.println("Total marks ="+total);
    System.out.println("Marks percentage ="+percentage);
  }
}
