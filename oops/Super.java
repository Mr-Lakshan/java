package oops;

public class Super {

    String carName = "Mercedize benz";
    
    public void Engine(){
        System.out.println("A Engine Starts");
    }

    public static void main(String[] args) {
        Super objSuper = new Car();
        Car objBike = new Bike();
        objSuper.Engine();
        objBike.Engine();
    }
}

class Car extends Super{
    public void Engine(){

        super.Engine();
        System.out.println("A car " + super.carName + " engine Starts");
    }
}

class Bike extends Car{
    public  void Engine(){
        super.Engine();
        System.out.println("A Bike engine starts");
    }
}