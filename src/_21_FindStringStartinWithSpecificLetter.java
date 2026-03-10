import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class _21_FindStringStartinWithSpecificLetter {
    public static void main(String[] args) {
        List<String> words = Arrays.asList("apple", "banana", "avocado", "cat");

        List<String> result =
                words.stream()
                        .filter(w -> w.startsWith("a"))
                        .collect(Collectors.toList());
        System.out.println(result);
    }
}
