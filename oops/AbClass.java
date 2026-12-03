package oops;

public class AbClass {
    
    public static void main(String[] args) {
        Car obj1 = new Car();

        obj1.NumofWheels();
    }
}

abstract class  Vehical {

    public abstract void NumofWheels();
}

class Car extends Vehical{

    public void NumofWheels(){
        System.out.println("A car has moslty 4 number of wheels");
    }
}


