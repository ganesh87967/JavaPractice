package basics;

import java.util.Scanner;

public class power {
	public static void main(String[]args) {
		int count=1;
		System.out.println("========Power Calculator======");
		Scanner sc=new Scanner(System.in);
		while(true) {
			
		System.out.println("calculation no:"+ count);
		System.out.println("======================");
		
		System.out.println("Enter a number:");
		int number=sc.nextInt();
		
		System.out.println("Enter power :");
		int power=sc.nextInt();
		
		int pow=(int)Math.powExact(number, power);
		
		System.out.println("the answer is "+ pow);
		count++;
		System.out.println("======================");
		
		
		
		}
		
		
	}
	

}

