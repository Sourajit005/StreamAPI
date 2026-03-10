import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class _23_FindAllNumbersGreaterThanAGivenVal {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(Arrays.asList(1,2,3,4,5,6,7,8,9,10));
        List<Integer> res = list.stream()
                .filter(x -> x > 4)
                .collect(Collectors.toList());
        System.out.println(res);
    }
}
