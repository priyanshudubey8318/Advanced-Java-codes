
import java.util.Arrays;
import java.util.List;

public class Concat {
    public static void main(String[] args) {
        List<String> list =Arrays.asList("amit", "ravi", "anil", "vikas", "ashok", "rahul");
        String result= list.stream()
        // .filter(n->n%2==0)
        .reduce("",(a,b)->a+" "+b);
        System.out.println(result);
    }
    
}