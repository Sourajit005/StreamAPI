import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class _20_FindFirstDuplicateElement {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(Arrays.asList(1,2,3,4,2,4,5,6,7,9,10));
        Integer firstDuplicate =
                list.stream()
                        .filter(n -> Collections.frequency(list, n) > 1)
                        .findFirst()
                        .orElse(null);
        System.out.println(firstDuplicate);
    }
}
