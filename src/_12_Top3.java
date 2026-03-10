import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class _12_Top3 {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10));
        List<Integer> top3 = list.stream()
                .sorted(Comparator.reverseOrder())
                .limit(3)
//                .sorted() --> will give in ascending way
                .collect(Collectors.toList());
        System.out.println(top3);
    }
}
