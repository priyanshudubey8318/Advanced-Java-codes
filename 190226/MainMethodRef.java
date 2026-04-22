class Circle{
    Circle(){
    }
    
    Circle(String s){
        System.out.println(s);
    }
   
 
    static double area(int r){
        return Math.PI*r*r;

    }
}
@FunctionalInterface
interface CircleInfo{
    void getInfo(String s);
    
}
@FunctionalInterface
interface Area{
    double getArea(int num);
    
}



public class MainMethodRef {
    public static void main(String[] args) {
        // Circle c= new Circle();
        // Area ca=c::area;
        // System.out.println("Area="+ca.getArea(34));
        CircleInfo c1= Circle::new;
        c1.getInfo("This is paramaterized constructor ");
    }
    
}

