
import java.util.Scanner;

public class CircleCharacteristics {
  public static void main(String []args) {
      
      Scanner scanner = new Scanner(System.in);
      
      System.out.println("Enter the radius of the circle: ");
      
      int radius = scanner.nextInt();
     
      Circle obj = new Circle(radius);
      
      int diameter = obj.diameter();
      System.out.println("Diameter of the circle : " + diameter);
      
      double circumference = obj.circumference();
      System.out.println("Circumference of the circle : " + circumference);
      
      double area = obj.area();
      System.out.println("Area of the circle : " + area);
      
     
  }
}


class Circle {
    
    int radius;
    final double pi = 3.14159;
    
    Circle(int x) 
    {
        
        radius = x;
        
    }
    
    double circumference() 
    {
        return (2*pi*radius);
        
    }
    double area() 
    {
        return (pi*radius*radius);
        
    }
    int diameter() 
    {
        return (radius*2);
        
    }
    
    
}

