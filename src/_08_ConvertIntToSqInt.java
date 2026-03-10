import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class _08_ConvertIntToSqInt {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(Arrays.asList(1,2,3,4,5,6,7,8,9));
        Map<Integer, Integer> map = list.stream()
                .collect(Collectors.toMap(
                        x -> x,
                        x -> x*x
                ));
        System.out.println(map);
    }
}
