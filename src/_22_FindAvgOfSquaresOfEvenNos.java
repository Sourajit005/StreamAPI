import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class _22_FindAvgOfSquaresOfEvenNos {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(Arrays.asList(1,2,3,4,5,6));
        double avg = list.stream()
                .filter(x->x%2==0)
                .map(x->x*x)
                .mapToInt(Integer::intValue)
                .average()
                .orElse(0);
        System.out.println(avg);
    }
}
