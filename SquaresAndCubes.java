

public class SquaresAndCubes {
  public static void main(String []args) {
      
     
      Exponents obj = new Exponents();
      
      System.out.println("Squares from 0 to 9:");
      obj.squares();
      System.out.println("cubes from 0 to 9:");
      obj.cubes();
     
  }
}


class Exponents {
    
   void squares()
   {
       for (int i=0; i<10; i++)
       {
           System.out.println(i *i);
       }
   }
   
   void cubes()
   {
       for (int i=0; i<10; i++)
       {
           System.out.println(i *i *i);
       }
   }
    
}

