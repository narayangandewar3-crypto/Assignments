package Assignments;

public class Assignment10_SecondAndThirdLargest {

	public static void main(String[] args) {
		int[] arr = {12, 34, 11, 36, 87, 98, 93};
		
		//Initializing 3 variables & here using "Integer.MIN_VALUE" so any real number become a larger number
		
		int first = Integer.MIN_VALUE;
		int second = Integer.MIN_VALUE;
		int third = Integer.MIN_VALUE;
		
		
		// traverse the array in num
		for (int num : arr) {
			 System.out.println("Current number: " + num);
			if (num > first) {
				third = second;
				second = first;
				first = num;
			}
			else if(num >second && num != first) {
				third = second;
				second = num;
				
			}
			else if (num> third && num != second && num !=first) {
				third = num;
			}
		}
		
		System.out.println("second largest: " + second);
		System.out.println("third largest: " + third);
		
	}

}
