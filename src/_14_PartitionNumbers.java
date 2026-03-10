import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class _14_PartitionNumbers {
    public static void main(String[] args) {
        // 1. Create a list of integers
        List<Integer> list = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10));

        // 2. Partition the list into Even (true) and Odd (false)
        Map<Boolean, List<Integer>> partition = list.stream()
                .collect(Collectors.partitioningBy(
                        x -> x % 2 == 0
                ));

        // 3. Print the results
        System.out.println("Even Numbers (true): " + partition.get(true));
        System.out.println("Odd Numbers (false): " + partition.get(false));
    }
}