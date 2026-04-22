


public class MainSwitchEx {
   
    public static void main(String[] args) {
        int day=1;
        String result= switch(day) {
            case 1,7->{
                System.out.println("this is 1&7");
               yield "Monday";
            }

            case 2,3,4->"tuesday";
            default->"no day";
        };
        System.out.println(result);
    }
}
