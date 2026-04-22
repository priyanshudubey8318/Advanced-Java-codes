import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class MinMax {
    public static void main(String[] args) {
         List<Integer> list = Arrays.asList(10,20,5,40,15);

        // Using Stream API to find minimum
        int min = list.stream()
                      .min(Integer::compare)
                      .get();

        System.out.println("Minimum number: " + min);

    }
}
