import java.util.List;

record Person(String name, int age) {}

void main() {
    var people = List.of(
            new Person("Alice", 30),
            new Person("Bob", 25),
            new Person("Charlie", 40),
            new Person("David", 18)
    );

    var processedPeople = people.stream()
            .filter(person -> !person.name().equals("Bob"))
            .map(person -> new Person(person.name().toUpperCase(), person.age()))
            .toList();

    for (var person : processedPeople) {
        System.out.println(personInfo(person));
    }
}

String personInfo(Person person) {
    return switch (person) {
        case Person(String name, int age) when age < 20 ->
                name + " is a teenager.";
        case Person(String name, int age) when age >= 20 && age < 40 ->
                name + " is an adult.";
        case Person(String name, int age) ->
                name + " is middle-aged.";
    };
}
