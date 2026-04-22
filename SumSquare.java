import java.util.Arrays;
import java.util.List;

public class SumSquare {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(12,14,54,67,14,178,96);
        long result= list.stream()
        // .filter(n->n%2==0)
        .reduce(0,(a,b)->a+b*b);
        System.out.println(result);
    }
    
}
