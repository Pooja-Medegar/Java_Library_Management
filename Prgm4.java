
class Vehicle {
    void car(String name, int num){
        System.out.println("Car " + name + " " + num);
    }
    void car(int num){
        System.out.println("Car " + num);
    }
}



public class Prgm4 {
    public static void main(String[] args) {
        Vehicle vehicle = new Vehicle();
        vehicle.car("BMW", 4);
        vehicle.car("Eritiga", 10);
        vehicle.car( 4);
    }
}
