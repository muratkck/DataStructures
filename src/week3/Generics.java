package week3;

import java.util.Scanner;

public class Generics {
	
	
	public static void main(String[] args) {
		
		String[] arr = {"as", "asd", "asdf"};
		Double[] doubleArr = {1.0, 2.0, 3.0};
		
		String midString = GenericMethod.<String>getMidPoint(arr);
		double firstNumber = GenericMethod.<Double>getFirst(doubleArr);
		
		System.out.println(midString);
		System.out.println(firstNumber);
		
		Pair<Integer> secretPair =
				new Pair<>(43, 34);
		
		Scanner keyboard = new Scanner(System.in);
		System.out.println("Enter two numbers: ");
		int n1 = keyboard.nextInt();
		int n2 = keyboard.nextInt();
		keyboard.close();
		Pair<Integer> inputPair = 
				new Pair<>(n1, n2);
		
		if (inputPair.equals(secretPair)) {
			System.out.println("You guessed the secret numbers in the correct order!!!");
		}
		else {
			System.out.println("You guessed incorrectly!");
		}
		
	}
	

}
