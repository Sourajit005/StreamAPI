import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

//Question: Find the longest string from a list of strings.
public class _15_LongestStringInList {
    public static void main(String[] args) {

        List<String> words = Arrays.asList("apple", "banana", "kiwi", "watermelon");
        String longest =
                words.stream()
                        .max(Comparator.comparing(String::length))
                        .orElse(null);

        System.out.println(longest);
    }
}

