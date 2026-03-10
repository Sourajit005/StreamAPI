import java.util.*;
import java.util.stream.Collectors;

public class _10_FirstNonRepeatingElement {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10));
        Integer firstUnique = list.stream()
                .filter(x->
                        Collections.frequency(list, x) == 1
                )
                .findFirst()
                .orElse(null);

//        OR,,,..

//        Integer firstUnique = list.stream()
//                        .collect(Collectors.groupingBy(
//                                x->x,
//                                LinkedHashMap::new,
//                                Collectors.counting()
//                        ))
//                        .entrySet()
//                        .stream()
//                        .filter(e->e.getValue() == 1)
//                        .map(Map.Entry::getKey)
//                        .findFirst()
//                        .orElse(null);

        System.out.println(firstUnique);
    }
}
