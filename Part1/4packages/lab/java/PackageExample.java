/**
*
 * Package Definition:
 * used to grouping classes and interfaces together
 * can contain sub-packages
 * provide namespacing for classes and interfaces
 * provides access control - access control is a mechanism that restricts access to classes, methods, and variables based on their visibility modifiers (public, protected, private, default)cd
 * provides access protection for classes and interfaces
 *
 *
*/
package lab.java;

public class PackageExample {

static class Car{
    int seats;
    int wheels;

}

public static void main(String[] args){

    Car car = new Car();
    car.seats = 4;
    car.wheels = 4;

    System.out.println("Car has " + car.seats + " seats and " + car.wheels + " wheels.");}
}