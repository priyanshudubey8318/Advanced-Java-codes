import java.util.*;

public class SecondMinExample {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(10, 3, 45, 2, 18);

        // Find second minimum using Stream API
        int secondMin = list.stream()
                            .sorted((a, b) -> a - b)   // sort using lambda
                            .skip(1)                   // skip the first (minimum)
                            .findFirst()               // get the next element
                            .get();

        System.out.println("Second minimum number: " + secondMin);
    }
}