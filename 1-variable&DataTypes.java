/**
 * This class demonstrates variables and data types in Java.
 * It covers primitive types, reference types, and different variable scopes.
 */
public class VariablesAndDataTypes {
    /**
     * Instance variable (belongs to object)
     * @type {int}
     */
    int instanceVar = 100;

    /**
     * Static variable (shared across all objects)
     * @type {String}
     */
    static String staticVar = "I am static";

    /**
     * Main method - entry point of Java program
     * @param {String[]} args - command line arguments
     * @returns {void}
     */
    public static void main(String[] args) {
        /**
         * Local variable (inside method)
         * @type {int}
         */
        int localVar = 10;

        /**
         * Primitive Data Types
         */

        /**
         * Integer type
         * @type {int}
         */
        int age = 21;

        /**
         * Floating point (decimal)
         * @type {double}
         */
        double price = 99.99;

        /**
         * Character type
         * @type {char}
         */
        char grade = 'A';

        /**
         * Boolean type (true/false)
         * @type {boolean}
         */
        boolean isStudent = true;

        /**
         * Reference Data Types
         */

        /**
         * String (reference type)
         * @type {String}
         */
        String name = "Sakib";

        /**
         * Array (reference type)
         * @type {int[]}
         */
        int[] numbers = {1, 2, 3, 4};

        /**
         * Output
         */
        System.out.println("Local Variable: " + localVar);
        System.out.println("Instance Variable: " + new VariablesAndDataTypes().instanceVar);
        System.out.println("Static Variable: " + staticVar);

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Price: " + price);
        System.out.println("Grade: " + grade);
        System.out.println("Is Student: " + isStudent);

        System.out.println("Array First Element: " + numbers[0]);
    }
}