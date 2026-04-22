import java.util.*;

public class SecondMaxExample {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(10, 3, 45, 2, 18);

        // Find second maximum using Stream API
        int secondMax = list.stream()
                            .sorted((a, b) -> b - a)   // sort in descending order
                            .skip(1)                   // skip the first (maximum)
                            .findFirst()               // get the next element
                            .get();

        System.out.println("Second maximum number: " + secondMax);
    }
}