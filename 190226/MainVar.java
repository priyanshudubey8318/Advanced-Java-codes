class Message{
    void getMessage(){
        System.out.println("This called by var!");
    }
}

public class MainVar {
    public static void main(String[] args) {
        var m =new Message();
        m.getMessage();
        var r="Java 10";
        
        var n1=10.5;
        var n2=20;
        var s= n1+n2;
        System.out.println("Sum="+s+" "+r);
    }
}
