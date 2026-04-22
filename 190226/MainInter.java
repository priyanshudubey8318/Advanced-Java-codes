interface Message {
    void displayMsg();
    default void displayMsg(String msg){
        msgInfo(msg);

        System.out.println(msg);
    }
    static void displayInfo(){
        System.out.println("this is display Info");
    }
    private void msgInfo(String msg){

    }
}
class DisplayMessage implements Message {

    @Override
    public void displayMsg() {
        // TODO Auto-generated method stub
        System.out.println("this is main diaplay method");
    }

    
}
public class MainInter{
    public static void main(String[] args) {
        DisplayMessage dm= new DisplayMessage();
        dm.displayMsg();
        dm.displayMsg("this is second method");
        Message.displayInfo();
    }

    
}