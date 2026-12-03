package oops;

public class Interfaces {
    
    public static void main(String args[]){

        Tata obj1 = new Tata();

        obj1.start();
        obj1.horn();
        Vehical.lights();


        Bmw obj2 = new Bmw();

        obj2.start();
        obj2.horn();
        Vehical.lights();

    }
}


/**
 * InnerInterfaces
 */
 interface Vehical {

    void start();

    public default void horn(){
        System.out.println("A vehical horns");
    }

    static void lights(){
        System.out.println("A Vehical can have headlights");
    }
}


/**
 * InnerInterfaces
 */
 class Tata implements Vehical {

    public void start(){
        System.out.println("A Tata car Starts");
    }
    
}

class Bmw implements Vehical{

    public void start(){
        System.out.println("A Bmw car Starts");
    }
}