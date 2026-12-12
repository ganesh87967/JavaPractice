package basics;

import java.util.Scanner;

public class StudentData {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your name:");
		String name=sc.next();
		System.out.println("Enter your age");
		int age=sc.nextInt();
		System.out.println("Enter your height(cm)");
		float height=sc.nextFloat();
		System.out.println("Enter your weight(kg)");
		double weight =sc.nextDouble();
		System.out.println("Are you student(True/False)");
		boolean status=sc.nextBoolean();
		
		System.out.println("Enter your first letter");
		char letter=sc.next().charAt(0);
		System.out.println("Enter no of subjects");
		byte subjects=sc.nextByte();
		System.out.println("Enter your fees");
		Long fees=sc.nextLong();
		
		System.out.println("========STUDENT DETAILS========");
		System.out.println("Sudent Name:" + name);
		System.out.println("Sudent Age:"+ age);
		System.out.println("Sudent Height:"+ height+ "cm");
		System.out.println("Sudent Weight:" + weight +"kg");
		System.out.println("Sudent Status:"+status);
		System.out.println("Sudent First letter:"+letter);
		System.out.println("No.of Subjects:"+subjects);
		System.out.println("Fees:"+fees);
		sc.close();


	}

}
