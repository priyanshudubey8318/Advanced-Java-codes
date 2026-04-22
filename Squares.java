import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Squares {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>(Arrays.asList(1, 2, 3, 4));

        // Using map() to create a new list of squares
        List<Integer> squares = numbers.stream().map(n -> n * n).collect(Collectors.toList());

        System.out.println(squares);
    }
}