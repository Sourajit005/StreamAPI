import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

// Question:Return all palindrome words.
public class _17_PalindromeWords{
    public static void main(String[] args) {
        List<String> words = Arrays.asList("madam", "hello", "racecar", "java");
        List<String> palindromes =
                words.stream()
                        .filter(s -> s.equals(new StringBuilder(s).reverse().toString()))
                        .collect(Collectors.toList());
        System.out.println(palindromes);
    }
}
