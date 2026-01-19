import java.util.Scanner;

class Seperator
{
  int num;
  
  Seperator(int a)
  {
    num = a;
  }
  
  int revNum()
  {
    int t;
    int rev_num = 0;
    
    while (num!=0)
    {
      t = num % 10;
      rev_num = rev_num*10 + t;
      num = num/10;
    }
    
    return rev_num;
    
  }
  
  void SeperateAndPrint()
  {
    int t;
    int num1 = revNum();
    
    while (num1!=0)
    {
      t = num1 % 10;
      System.out.println(t);
      num1 = num1/10;
    }
  }
  
  
}


public class DigitsSeparator {
    public static void main(String[] args) {
      
      Scanner scanner = new Scanner(System.in);
      
      System.out.println("Enter a 5 - digit number to print its digits :");
      
      int num = scanner.nextInt();
      
      Seperator obj = new Seperator(num);
      
      obj.SeperateAndPrint();
      
  }
}