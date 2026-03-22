package person_package;

/**
 * PersonTest class — tests all features of the Person class.
 * Creates objects, calls methods, uses a loop, and shows the total count.
 * 
  Author: CYUBAHIRO Richard
 * RegNo: 29500/2025
 * Course: Object-Oriented Programming
 */
public class PersonTest {

    public static void main(String[] args) {

        // Part 1: Create Three Person Objects 

        // Person 1 
        Person p1 = new Person();
        p1.name   = "Muzerwa";
        p1.age    = 25;
        p1.city   = "Kigali";
        p1.height = 1.65;
        Person.totalPeople++; // increment the shared counter
        p1.displayInfo();

        // Person 2 
        Person p2 = new Person();
        p2.name   = "Gasirabo";
        p2.age    = 30;
        p2.city   = "Musanze";
        p2.height = 1.75;
        Person.totalPeople++;
        p2.displayInfo();

        // Person 3 
        Person p3 = new Person();
        p3.name   = "Charlie";
        p3.age    = 22;
        p3.city   = "Huye";
        p3.height = 0.0;
        Person.totalPeople++;
        p3.displayInfo();

        //  Part 2: Test setHeight() on at least TWO people 
        System.out.println("--- Setting Heights ---");
        p1.setHeight(2.68); // Muzerwa's new height
        p2.setHeight(2.42); // Gasirabo's new height
        System.out.println();

        //  Part 3: Test haveBirthday() on at least ONE person 
        System.out.println("--- Birthday Time! ---");
        p1.haveBirthday(); // Muzerwa's birthday
        System.out.println();

        //  Part 4: Use a for loop to create 5 more Person objects 
        System.out.println("--- Creating 5 more people ---");

        for (int i = 1; i <= 5; i++) {
            Person loopPerson = new Person();
            loopPerson.name   = "Person" + i;
            loopPerson.age    = 20 + i;          // ages 21, 22, 23, 24, 25
            loopPerson.city   = "City" + i;
            loopPerson.height = 1.60 + (i * 0.02); // heights 1.62, 1.64 … 1.70

            Person.totalPeople++; // increment for each loop person
            loopPerson.displayInfo();
        }

        // Part 5: Display total people (should be 8)
        Person.showTotalPeople();
    }
}
