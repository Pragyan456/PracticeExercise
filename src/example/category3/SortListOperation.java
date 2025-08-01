package example.category3;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class SortListOperation {

    public static void main(String[] args) {
        var studentList = Arrays.asList(new Student("Zen", 44),
                                    new Student("Sara", 23),
                                    new Student("Zen", 54),
                                    new Student("Bagesh", 28),
                                    new Student("Anek", 35)
        );
         var studentNames = List.of("Zen","Sara","Zen","Bagesh","Anek");
         sortList(studentNames, studentList);
    }

    public static void sortList(List<String> names, List<Student> students) {

        names.sort(Comparator.naturalOrder());
        System.out.println("Sorted names in natural order: " + names);

        names.sort(Comparator.reverseOrder());
        System.out.println("Sorted names in reverse order: " + names);

        // sort list by one attribute
        students.sort(Comparator.comparing(Student::name));
        System.out.println("Sorted students by name: " + students);

        // sort list by one attribute - age in reverse order
        students.sort(Comparator.comparing(Student::age).reversed());
        System.out.println("Sorted students by age in reverse order: " + students);

        // sort list by multiple attributes - name and age
        students.sort(Comparator.comparing(Student::name)
                .thenComparing(Student::age));
        System.out.println("Sorted students by name and age: " + students);

        // sort list by name and then sort by age in reverse order
        students.sort(Comparator.comparing(Student::name)
                .thenComparing(Comparator.comparing(Student::age).reversed()));

    }
}

record Student(String name, int age) {
    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
}
