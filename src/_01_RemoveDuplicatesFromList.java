import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class _01_RemoveDuplicatesFromList {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(Arrays.asList(1,2,2,3,5,4,4));
        List<Integer> unique = list.stream()
                                    .distinct()
                                    .collect(Collectors.toList());
        System.out.println(unique);

    }
}
