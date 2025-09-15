package java6;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class recursiveAddition {
	
	public static int  recursiveAdding(List<Integer>numbers, int index) {
		
		if(index >= numbers.size()) {
			return 0;
		}
		return numbers.get(index)+ recursiveAdding( numbers, index + 1);
	}
	
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		List<Integer>numbers = new ArrayList<>();
		
		System.out.println("Enter five numbers");
		
		for (int i=0; i < 5; i++) {
			System.out.print("Enter number" + (i + 1) + ":");
			int number = scanner.nextInt();
			numbers.add(number);
		}
		
		scanner.close();
		System.out.println("The numbers you entered are:" + numbers);
		int sum = recursiveAdding(numbers,0);
		System.out.println("the sum of the five numbers is :" + sum);
		
		
	}

}
