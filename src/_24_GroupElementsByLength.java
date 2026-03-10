import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class _24_GroupElementsByLength {
    public static void main(String[] args) {
        List<String> words = Arrays.asList("cat", "dog", "tiger", "lion");
        Map<Integer, List<String>> grouped = words.stream()
                        .collect(Collectors.groupingBy(String::length));

        System.out.println(grouped);
    }
}
