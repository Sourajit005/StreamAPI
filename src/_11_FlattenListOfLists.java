import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class _11_FlattenListOfLists {
    public static void main(String[] args) {
        // 1. Create a nested list (List of Lists)
        List<List<Integer>> listOfLists = Arrays.asList(
                Arrays.asList(1, 2, 3),
                Arrays.asList(4, 5, 6),
                Arrays.asList(7, 8, 9, 10)
        );

        // 2. Use flatMap to "flatten" the structure
        List<Integer> flat = listOfLists.stream()
                .flatMap(List::stream) // Converts each inner List into a Stream and joins them
                .collect(Collectors.toList());

        // 3. Output the single flattened list
        System.out.println(flat);
    }
}