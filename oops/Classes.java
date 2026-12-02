package oops;

public class Classes {
   
    public static void main(String[] args) {
        OuterClass obj1 = new OuterClass();
        OuterClass.InnerClass objInnerClass =  obj1.new InnerClass();

        System.out.println(objInnerClass.Addition(25, 18));
    }
}

class OuterClass{

     class InnerClass{

        public static int Addition(int x,int y){
            return x+y;
        }
    }
}