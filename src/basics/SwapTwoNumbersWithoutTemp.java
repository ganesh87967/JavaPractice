package basics;

public class SwapTwoNumbersWithoutTemp {

	public static void main(String[] args) {
		int firstNumber=73;
		int secondNumber =33;
		firstNumber=firstNumber+secondNumber;
		secondNumber=firstNumber-secondNumber;
		firstNumber=firstNumber-secondNumber;
		System.out.println(firstNumber);//33
		System.out.println(secondNumber);//73
	}

}
