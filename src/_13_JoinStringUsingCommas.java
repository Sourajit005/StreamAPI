import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class _13_JoinStringUsingCommas {
    public static void main(String[] args) {
        List<String> tags = Arrays.asList("Backend", "API", "JDBC", "DevOps");

        String result = tags.stream()
                .map(String::valueOf)
//                .filter(s -> s.startsWith("B") || s.startsWith("A")) // Example filter
                .collect(Collectors.joining(", "));

        System.out.println(result);
        // Output: Backend, API
    }
}