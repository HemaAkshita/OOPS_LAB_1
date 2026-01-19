package ArithmeticOperations;

import java.util.Scanner;

public class ArithmatiOperation 
{
	public static void main(String args[]) {
	      
	      Scanner scanner = new Scanner(System.in);
	      
	      System.out.println("Enter two numbers to perform arithmetic operations on them: ");
	      
	      int num1 = scanner.nextInt();
	      int num2 = scanner.nextInt();
	      
	      ArithmeticOperations obj = new ArithmeticOperations(num1,num2);
	      
	      int addition = obj.add();
	      System.out.println(num1 + " + " + num2 + " = " + addition);
	      
	      int subtraction = obj.subtract();
	      System.out.println(num1 + " - " + num2 + " = " + subtraction);
	      
	      int multiplication = obj.multiply();
	      System.out.println(num1 + " x " + num2 + " = " + multiplication);
	      
	      int division = obj.divide();
	      System.out.println(num1 + " / " + num2 + " = " + division);
	      
	      
	  }

}
