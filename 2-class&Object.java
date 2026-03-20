/**
 * Demonstrates the concept of Class and Object in Java.
 */
public class ClassAndObjectDemo {
    /**
     * Entry point of the program
     * @param {String[]} args - command line arguments
     * @returns {void}
     */
    public static void main(String[] args) {
        /**
         * Creating first object of Student class
         * @type {Student}
         */
        Student s1 = new Student("Sakib", 21);

        /**
         * Creating second object of Student class
         * @type {Student}
         */
        Student s2 = new Student("Rahim", 22);

        // Calling methods using objects
        s1.display();
        s2.display();
    }
}


/**
 * Represents a Student (this is a Class)
 */
class Student {
    /**
     * Name of the student
     * @type {String}
     */
    String name;

    /**
     * Age of the student
     * @type {int}
     */
    int age;

    /**
     * Constructor to initialize Student object
     * @param {String} name - student's name
     * @param {int} age - student's age
     */
    Student(String name, int age) {
        /**
         * 'this' refers to current object
         */
        this.name = name;
        this.age = age;
    }

    /**
     * Displays student information
     * @returns {void}
     */
    void display() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}