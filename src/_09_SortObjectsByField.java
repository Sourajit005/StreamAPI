import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

class Person{
    String name;
    int age;

    public Person(String name, int age){
        this.name = name;
        this.age = age;
    }

    public int getAge(){
        return age;
    }

    public String getName(){
        return name;
    }

    @Override
    public String toString(){
        return name + " (" + age + ")";
    }
}

public class _09_SortObjectsByField {
    public static void main(String[] args) {

        List<Person> people = new ArrayList<>();
        people.add(new Person("Jack", 18));
        people.add(new Person("Jackie", 23));
        people.add(new Person("Rahul", 30));
        people.add(new Person("Jack", 19));
List<Person> sortedPeople = people.stream()
//                .sorted(Comparator.comparing(Person::getAge))
//        reverseSorting
        .sorted(Comparator.comparing(Person::getAge).reversed())
//        ...................
//        If two people have same age and sort them by name.
//        .sorted(Comparator.comparing(Person::getAge)
//                .thenComparing(Person::getName))
                .collect(Collectors.toList());

        sortedPeople.forEach(System.out::println);

    }
}
