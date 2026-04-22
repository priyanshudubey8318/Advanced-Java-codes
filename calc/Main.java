class Multiplication  {
 void getMultiplication(int num1,int num2){
    System.out.println("Multiplication="+(num1*num2));
 }

 
}

public class Main{
       public static void main(String[]args){
        Multiplication m1 = new Multiplication();
        m1.getMultiplication(2, 3);

       }
    
}