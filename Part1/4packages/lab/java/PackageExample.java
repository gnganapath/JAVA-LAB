/**
*
 * Package Definition: A package is a collection of related classes and interfaces. It helps organize Java files.
 * used to grouping classes and interfaces together
 * can contain sub-packages
 * provide namespacing for classes and interfaces
 * provides access control - access control is a mechanism that restricts access to classes, methods, and variables based on their visibility modifiers (public, protected, private, default)cd
 * provides access protection for classes and interfaces
 *
 *
*/

package lab.java;

// Importing Student class
import mypackage.Student;

public class PackageExample {

    public static void main(String[] args) {

        Student s1 = new Student();

        s1.id = 101;
        s1.name = "John";

        s1.display();
    }
}

//compile the package and main Class
//JAVA-LAB\Part1\4packages> javac -d . mypackage/Student.java lab/java/PackageExample.java

//o-p:
//PS JAVA-LAB\Part1\4packages> java lab.java.PackageExample
//Student ID: 101
//Student Name: John