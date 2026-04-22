abstract class Area{
    abstract void getArea();


}
// abstract class Rectangle extends Area {
class Rectangle extends Area {
    int l,b;
    Rectangle(int l,int b){
        this.l=l;
        this.b=b;

    }

    @Override
    void getArea() {
        // TODO Auto-generated method stub
        int r=l*b;
        System.out.println("Area of rectangle is="+r);
    }
    void displayResult(){
        System.out.println("this is display function in rectangle");
    }
    
}
public class MainArea {
    public static void main(String[] args) {
        Rectangle r1= new Rectangle(3, 4);
        r1.getArea();
        r1.displayResult();
        Area r2 = new Rectangle(3, 5);//upcasting un java 
        //Rectangle r3 = new Rectangle( 33,35);//down casting isn't supported by java
        r2.getArea();
        Area circle = new Area() {//overinding a class in an anonymous class ,shortcut of inheritence  in java 

            @Override
            void getArea(){

            }

            
        };circle.getArea();
        System.out.println(circle);

        
    

    
    }



    
}
    

