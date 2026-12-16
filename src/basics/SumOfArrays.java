package basics;

public class SumOfArrays {

	public static void main(String[] args) {
		int arr[][]= {{1,2,3},{4,5,6},{7,8,9}};
		int sum=0;
		for (int[]a1:arr) {
			for (int a:a1) {
				sum+=a;
				
			}
			
		}
		
		System.out.println(sum);
	}

}
