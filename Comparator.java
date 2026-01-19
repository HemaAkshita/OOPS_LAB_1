
import java.util.Scanner;

class CompareNums {
    
    int num1;
    int num2;
    
    CompareNums(int a, int b) 
    {
        
        num1 = a;
        num2 = b;
        
    }
    
    void compare() 
    {
        if (num1 > num2)
        {
            System.out.println(num1 + " is larger " );
        }
        else if (num2 > num1)
        {
            System.out.println(num2 + " is larger " );
        }
        else 
        {
            System.out.println( "the numbers are equal" );
        }
        
    
        
    }
    
    
}

public class Comparator {
  public static void main(String args[]) {
      
      Scanner scanner = new Scanner(System.in);
      
      System.out.println("Enter two numbers to compare them: ");
      
      int num1 = scanner.nextInt();
      int num2 = scanner.nextInt();
      
      CompareNums obj = new CompareNums(num1,num2);
      
      obj.compare();
       
  }
}