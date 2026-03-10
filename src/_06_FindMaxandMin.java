import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class _06_FindMaxandMin {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(Arrays.asList(1,2,3,4,5,7,8,9));
        int min = list.stream()
                .min(Integer::compare)
                .orElse(-1);
        int max = list.stream()
                .max(Integer::compare)
                .orElse(-1);
        System.out.println("MINIMUM is : " + min);
        System.out.println("MAXIMUM is : " + max);
    }
}
