class ObjectArguments{
    static void changeSeats(Car car, int seats) {
        car.seat = seats;
    }

    public static void main(String[] args) {
        Car original = new Car(4, 4);
        System.out.println("Before method call: " + original);

        changeSeats(original, 5);
        System.out.println("After method call:  " + original);

        Car copy = new Car(original);
        System.out.println("Copied car:         " + copy);
    }
}

class Car {
    int seat;
    int wheels;

    Car(int seat, int wheels) {
        this.seat = seat;
        this.wheels = wheels;
    }

    // Copy constructor
    Car(Car others) {
        this.seat = others.seat;
        this.wheels = others.wheels;
    }

    @Override
    public String toString() {
        return "Car{seat=" + seat + ", wheels=" + wheels + "}";
    }
}