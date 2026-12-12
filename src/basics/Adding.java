package basics;
import java.util.Scanner;

public class Adding {
    public static void main(String[] args) {
       Scanner sc =new Scanner(System.in);
       
       System.out.print("Enter a Number:");int num1= sc.nextInt();
       
       System.out.print("Enter another number:");int num2=sc.nextInt();
       System.out.print("The Sum is "+ (num1+num2));
       
sc.close();

    }
}
