package example.deisgnSample;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class RegistryUniquePerson {
    /*

    You're building a registry system that keeps track of unique people by their name and birthdate. Your task is to:
    •  Implement a Person class with proper equals() and hashCode() methods. (Two Person objects are equal if their
        name and birthDate are equal.)
    •  Create a PersonRegistry class that uses a Set<Person> to store unique persons.
    •  Demonstrate that the registry does not allow duplicates based on name and birthdate.
     */


public static class Person {
    private final String name;
    private final LocalDate birthDate;

    public Person(String name, LocalDate birthDate) {
        this.name = name;
        this.birthDate = birthDate;
    }

    public String getName() {
        return name;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Person person = (Person) o;
        return name.equals(person.name) && birthDate.equals(person.birthDate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, birthDate);
    }

    @Override
    public String toString() {
        return "Person{name='" + name + "', birthDate=" + birthDate + '}';
    }
}


public static class PersonRegistry {
    private final Set<Person> persons = new HashSet<>();

    public boolean addPerson(Person person) {
        return persons.add(person); // Returns false if the person is already in the set
    }

    public void displayPersons() {
        persons.forEach(System.out::println);
    }
}


    public static void main(String[] args) {
        PersonRegistry registry = new PersonRegistry();

        Person person1 = new Person("Alice", LocalDate.of(1990, 1, 1));
        Person person2 = new Person("Bob", LocalDate.of(1985, 5, 15));
        Person duplicatePerson = new Person("Alice", LocalDate.of(1990, 1, 1));

        registry.addPerson(person1);
        registry.addPerson(person2);
        boolean isDuplicateAdded = registry.addPerson(duplicatePerson);

        System.out.println("Duplicate added: " + isDuplicateAdded);
        System.out.println("Registered persons:");
        registry.displayPersons();
    }
}





