package oops;

 class Inheritance extends InInheritance{
    
    private  String companyName = "Basline It developement";

    public static void main(String[] args) {
        

       Inheritance obj1 = new Inheritance();

        System.out.println("Then company name is " + obj1.companyName + " Person name is "+obj1.name + " and" );
        obj1.Profession();
    }
}

class InInheritance{
    protected String  name = "Lakshan Singh";

    public  void Profession(){
        System.out.println("I'm am a Developer");
    }

}