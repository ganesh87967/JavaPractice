package basics;
import java.util.Scanner;

public class AreaOfCircle {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		double PI= Math.PI;
		
		System.out.println("Enter radius:");
		double r=sc.nextInt();
		
		double area=PI*r*r;
		System.out.println("Area of circle:" + area);
		sc.close();

	}

}
