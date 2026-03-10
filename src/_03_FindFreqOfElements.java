import java.util.*;
import java.util.stream.Collectors;

public class _03_FindFreqOfElements {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(Arrays.asList(1,2,2,3,3,3,4,4));
        Map<Integer, Long> map = list.stream()
                .collect(Collectors.groupingBy(
                        x -> x,
                        Collectors.counting()
                ));
        System.out.println(map);
    }
}
