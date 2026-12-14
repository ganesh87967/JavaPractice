package basics;

import java.util.Scanner;

public class CelsiusToFahrenhiet {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Celsius values:");
		double celsius=sc.nextDouble();
		double Fahrenhiet=(celsius*9/5+32);
		System.out.println(celsius + " Celsius" + " = " + Fahrenhiet + " Fahrenhiet" );
		
		
		sc.close();

	}

}
