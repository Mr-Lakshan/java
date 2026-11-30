package oops;
// when we hide sensitive data from user


public class Encapsulation {
    private String name;

    public String getName(String sname){
        return name = sname;
    }
    

    public static void main(String[] args) {
        Encapsulation obj1 = new Encapsulation();

        System.out.println(obj1.getName("Lakshan"));
    }

}
