import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class _25_FindDuplicateElementsString {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("R", "T", "U","U", "M", "I", "M");
        Set<String> duplicates = list.stream()
                        .filter(n -> Collections.frequency(list, n) > 1)
                        .collect(Collectors.toSet());
        System.out.println(duplicates);
    }
}
