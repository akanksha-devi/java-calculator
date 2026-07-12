package java_calculator_project;

import java.util.Scanner;
public class Calculator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		char choice;
		System.out.println("===== Java Calculator =====");
		do {
			System.out.println("\nEnter two numbers to perform calculations.");
			System.out.print("Enter first number: ");
			double num1 = sc.nextDouble();
			System.out.print("Enter second number: ");
			double num2 = sc.nextDouble();
			double res;
			
			System.out.println("\nChoose an operation:");
			System.out.println("+ : Addition");
			System.out.println("- : Subtraction");
			System.out.println("* : Multiplication");
			System.out.println("/ : Division");
			System.out.println("% : Modulus");
			System.out.print("Enter operator: ");
			char ch = sc.next().charAt(0);
			
			switch(ch) {
			case '+' : 
				res = num1 + num2;
				System.out.println("Addition : " + res);
				break;
				
			case '-' : 
				res = num1 - num2;
			    System.out.println("Subtraction : " + res);
			    break;
			    
			case '*' : 
				res = num1 * num2;
				System.out.println("Multiplication : " + res);
				break;
				
			case '/' : 
				if(num2 != 0) {
					res = num1 / num2;
					System.out.println("Division : " + res);
				} else {
					System.out.println("Error : Cannot divide by zero");
				}
				break;
				
			case '%' : 
				res = num1 % num2;
				System.out.println("Modulus : " + res);
				break;	
			default : 
				System.out.println("Invalid operator entered.");
			}
			
			System.out.println("\nDo you want to calculate again? (y/n)");
			choice = sc.next().charAt(0);
			
		} while(choice == 'y' || choice == 'Y');
		
		System.out.println("Thank you for using the Calculator!");
		sc.close();
	}

}
