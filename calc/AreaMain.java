class Area {
    int r,l,b;

     Area(String msg){
        System.out.println( msg);
    }
    void getArea(){
        System.out.println("This is area class");
    }

}
class Circle extends Area{
    final double PI=3.14;
    Circle (int r){

        super("Circle constructor called");
        this.r=r;

    }
    void getcircleArea(){
        double result =PI *super.r*this.r;
        System.out.println("Area of circle="+result);

    }


}
public class AreaMain {
    public static void main(String[]args){
        //  Circle c = new Circle(12);
        //  c.getArea();
        //  c.getcircleArea();
        // Area a;

        //  Area a= new Circle(34);
        //  a.getArea();
         Circle c =  (Circle) new Area ("asd");
         c.getArea();
         c.getcircleArea();

    }
    
}
