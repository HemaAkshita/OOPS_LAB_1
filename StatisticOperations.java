
import java.util.Scanner;

class Statistics {
    
    float num1;
    float num2;
    float num3;
    
    Statistics(float a, float b, float c) 
    {
        
        num1 = a;
        num2 = b;
        num3 = c;
        
    }
    
    float sum() 
    {
        return (num1 + num2 + num3);
        
    }
    float average() 
    {
        return (sum()/3);
        
    }
    float product() 
    {
        return (num1 * num2 * num3);
        
    }
    float greatestNum()
    {
        if (num1 > num2)
        {
            if (num1 > num3)
            {
                return num1;
            }
            else 
            {
                return num3;
            }
        }
        else
        {
            if (num3 > num2)
            {
                return num3;
            }
            else
            {
                return num2;
            }
        }
    }
    
    float smallestNum()
    {
        if (num1 > num2)
        {
            if (num2 > num3)
            {
                return num3;
            }
            else 
            {
                return num2;
            }
        }
        else
        {
            if (num3 > num1)
            {
                return num1;
            }
            else
            {
                return num3;
            }
        }
    }
    
}

public class StatisticOperations {
  public static void main(String args[]) {
      
      Scanner scanner = new Scanner(System.in);
      
      System.out.println("Enter three numbers to perform some statistical measures on them: ");
      
      float num1 = scanner.nextFloat();
      float num2 = scanner.nextFloat();
      float num3 = scanner.nextFloat();
      
      Statistics obj = new Statistics(num1,num2, num3);
      
      float sum = obj.sum();
      System.out.println("sum : " + sum);
      
      float avg = obj.average();
      System.out.println("average : " + avg);
      
      float product = obj.product();
      System.out.println("product : " + product);
      
      float largest = obj.greatestNum();
      System.out.println("Largest number among entered numbers : " + largest);
      
      float smallest = obj.smallestNum();
      System.out.println("Smallest number among entered numbers : " + smallest);
       
  }
}