abstract class Vehicle {
    abstract double calculateSpeed();
    abstract double calculateVelocity();
}
class Car extends Vehicle {
    private double distance;
    private double time;
    Car(double distance, double time) {
        this.distance = distance;
        this.time = time;
    }
    double calculateSpeed() {
        return distance /time;
    }
    double calculateVelocity() {
        return distance /time;
    }
}
class Bike extends Vehicle {

    private double distance;
    private double time;
    Bike(double distance, double time) {
        this.distance = distance;
        this.time = time;
    }
    double calculateSpeed() {
        return distance /time;
    }
double calculateVelocity() {
        return distance /time;
    }
}
public class VehicleDemo {

    public static void main(String[] args) {

        Vehicle car = new Car(100, 2);
        Vehicle bike = new Bike(80, 2);

        System.out.println("Car Speed: " + car.calculateSpeed());
        System.out.println("Car Velocity: " + car.calculateVelocity());

        System.out.println("Bike Speed: " + bike.calculateSpeed());
        System.out.println("Bike Velocity: " + bike.calculateVelocity());
    }
}
