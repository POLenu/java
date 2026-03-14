interface Vehicle {
    void start();
    void stop();
 
    default void fuel() {
        System.out.println("Refueling the vehicle...");
    }
 
    default void info() {
        System.out.println("This is a vehicle.");
    }
}
 
class Car implements Vehicle {
    public void start() { System.out.println("Car started."); }
    public void stop()  { System.out.println("Car stopped."); }
 
    @Override
    public void info() { System.out.println("This is a Car."); }
}
 
class Bike implements Vehicle {
    public void start() { System.out.println("Bike started."); }
    public void stop()  { System.out.println("Bike stopped."); }
}
 
public class s7 {
    public static void main(String[] args) {
        Vehicle car = new Car();
        car.start();
        car.fuel();
        car.info();
        car.stop();
 
        Vehicle bike = new Bike();
        bike.start();
        bike.fuel();
        bike.info();
        bike.stop();
    }
}
