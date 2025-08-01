package example.category3;

import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class StreamOperation3 {
    /*
            Person Data Processing with Java Streams
            Goal:
            Create a simple Java application to manage a collection of people using modern Java features such as
            records, Streams API, and collections.
            Implement operations like calculating the average age, filtering by age, and sorting the collection.

            Define a Person as record
            Create a simple data structure to represent a person. It should include the person's name, age, and email address.
            Use a Java record to keep things concise and modern.

            Create a service class to manage persons
            This class should hold a collection of persons - avoid duplicates.

            In the service class implement key features:
            Calculate the average age of all persons in the collection.
            Find and return all adults (persons older than 18).
            Sort the people by age in ascending order.

            In the main method:
            Add several people to the collection, including a duplicate on purpose.
            Call the above features and print their results to the console.
     */

    // Define a Person record
    record Person(String name, int age, String email) {
    }

    // Service class to manage persons
    static class PersonService {
        private final Set<Person> persons = new HashSet<>();

        // Add a person to the collection
        public void addPerson(Person person) {
            persons.add(person);
        }

        // Calculate the average age of all persons
        public double calculateAverageAge() {
            return persons.stream()
                    .mapToInt(Person::age)
                    .average()
                    .orElse(0.0);
        }

        // Find and return all adults (age > 18)
        public List<Person> findAdults() {
            return persons.stream()
                    .filter(person -> person.age > 18)
                    .collect(Collectors.toList());
        }

        // Sort persons by age in ascending order
        public List<Person> sortByAge() {
            return persons.stream()
                    .sorted(Comparator.comparingInt(Person::age))
                    .collect(Collectors.toList());
        }
    }

    public static void main(String[] args) {
        PersonService personService = new PersonService();

        // Add persons to the collection
        personService.addPerson(new Person("Alice", 25, "alice@example.com"));
        personService.addPerson(new Person("Bob", 17, "bob@example.com"));
        personService.addPerson(new Person("Charlie", 30, "charlie@example.com"));
        personService.addPerson(new Person("Alice", 25, "alice@example.com")); // Duplicate

        // Calculate and print the average age
        double averageAge = personService.calculateAverageAge();
        System.out.println("Average Age: " + averageAge);

        // Find and print all adults
        List<Person> adults = personService.findAdults();
        System.out.println("Adults: " + adults);

        // Sort and print persons by age
        List<Person> sortedByAge = personService.sortByAge();
        System.out.println("Sorted by Age: " + sortedByAge);
    }
}






