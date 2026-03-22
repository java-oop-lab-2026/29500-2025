package person_package;

/*
 * Author: CYUBAHIRO Richard
 * RegNo: 29500/2025
 * Course: Object-Oriented Programming
 */
public class Person {

    // Instance Variables (each Person object has its own copy) 
    String name;    // stores the person's name
    int age;        // stores the person's age
    String city;    // stores the city where the person lives
    double height;  // stores the person's height in meters

    //  Static Variable (shared by ALL Person objects) 
    static int totalPeople = 0; // tracks total number of Person objects created

    //  Methods 

    // Displays all information about this person in a readable format.
     
    void displayInfo() {
        System.out.println("=== Person Information ===");
        System.out.println("Name:   " + name);
        System.out.println("Age:    " + age);
        System.out.println("City:   " + city);
        System.out.println("Height: " + height + " m");
        System.out.println(); // blank line for spacing
    }

    /**
     * Updates the person's height and prints the old vs new value.
     * Uses a local variable to temporarily hold the old height.
     *  h the new height in meters
     */
    void setHeight(double h) {
        double oldHeight = height; // local variable to store old height
        height = h;                // update the instance variable
        System.out.println("Height changed from " + oldHeight + " to " + height + " m");
    }

    // Increases the person's age by 1 and prints a birthday message.
     
    void haveBirthday() {
        age = age + 1;
        System.out.println(name + " had a birthday! Now " + age + " years old.");
    }

    /*
     * Static method — displays the total number of Person objects created so far.
     * Called on the class itself, not on an individual object.
     */
    static void showTotalPeople() {
        System.out.println("Total people created: " + totalPeople);
    }
}