import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class _26_FindDuplicateChars {
    public static void main(String[] args) {
        String input = "javaprogrammingisworse";

        // 1. Convert String to a List of characters (Strings of length 1)
        List<String> list = Arrays.asList(input.split(""));

        // 2. Filter using Collections.frequency
//        Set<String> duplicates = list.stream()
//                        .filter(n -> Collections.frequency(list, n) > 1)
//                        .collect(Collectors.toSet());

        Set<String> seen = new java.util.HashSet<>();
        Set<String> duplicates = Arrays.stream(input.split(""))
                .filter(c -> !seen.add(c)) // seen.add returns false if the element is already there
                .collect(Collectors.toSet());

        System.out.println("Duplicate characters: " + duplicates);
    }
}