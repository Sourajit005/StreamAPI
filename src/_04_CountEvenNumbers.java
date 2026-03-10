import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class _04_CountEvenNumbers {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9));
        long count = list.stream()
                .filter(x->x%2==0)
                .count();
//        .collect(Collectors.toList()); for Returning the even numbers
        System.out.println(count);
    }
}
