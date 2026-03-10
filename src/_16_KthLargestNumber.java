import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

//Question: Find the 3rd largest number.

public class _16_KthLargestNumber {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(10, 20, 30, 40, 50);
        int k = 3;
        int kthLargest =
                list.stream()
                        .sorted(Comparator.reverseOrder())
                        .skip(k - 1)
                        .findFirst()
                        .orElse(-1);
        System.out.println(kthLargest);
    }
}
