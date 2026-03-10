import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class _07_GroupNumbersByEven_OR_Odd {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(Arrays.asList(1,2,3,4,5,6,7,8,9));
        Map<String, List<Integer>> grouped = list.stream()
                .collect(Collectors.groupingBy(
                        x -> x % 2 == 0 ? "Even" : "Odd"
                ));
        System.out.println(grouped);
    }
}
