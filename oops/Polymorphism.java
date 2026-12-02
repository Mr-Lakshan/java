package oops;

public class Polymorphism {
    
    public void Developer(){
        System.out.println("A developer uses many languages for work.");
    }

    public static void main(String[] args) {
        Polymorphism objPhpDev = new PhpDev();
        Polymorphism obJavadev = new javadev();
        Polymorphism objPolymorphism = new Polymorphism();

        objPhpDev.Developer();
        obJavadev.Developer();
        objPolymorphism.Developer();
    }
}


class javadev extends Polymorphism{

    public void Developer(){
        System.out.println("java dev uses java and it's related languages for work");
    }
}


class PhpDev extends Polymorphism{

    public void Developer(){
        System.out.println("A Php dev uses Php language for work");
    }
}
