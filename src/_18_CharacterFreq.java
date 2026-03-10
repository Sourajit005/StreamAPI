import java.util.Map;
import java.util.stream.Collectors;

public class _18_CharacterFreq {
    public static void main(String[] args) {
        String str = "programming";

        Map<Character, Long> freq = str.chars()
                        .mapToObj(c -> (char) c)
                        .collect(Collectors.groupingBy(
                                c -> c,
                                Collectors.counting()
                        ));
        System.out.println(freq);
    }
}
