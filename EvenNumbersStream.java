import java.util.Arrays;
import java.util.List;

public class EvenNumbersStream {
    public static void main(String[] args) {
        
        List<Integer> numbers = Arrays.asList(10, 15, 20, 25, 30, 11, 17, 16);
        

        numbers.stream()
               .filter(n -> n % 2 == 0)   // condition for even numbers
               .forEach(n -> System.out.print(n + " "));
    }
}
    
