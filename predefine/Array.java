 package predefine;
import java.util.Arrays;
public class Array {

    String car1[] = {"BMW","Jeep", "Maruti","Tata" };
    String car2[] = {"Mercedize","Land Rover", "Kia","Suzuki"};


    String car3 [][] = {{"Volksvagon","kiger","Skoda"},{"Neon","Audi"}};
    String car4 [][] = {{"Volksvagon","kiger","Skoda"},{"Neon","Audi"}};

    public static void main(String[] args) {
        Array objArray = new  Array();

        System.out.println(Arrays.compare(objArray.car1, objArray.car2));

        String newCopyof[] = Arrays.copyOf(objArray.car1, 2);
        System.out.println(Arrays.toString(newCopyof));

        System.out.println(objArray.car3.equals(objArray.car4));
        System.out.println(Arrays.deepEquals(objArray.car3, objArray.car4));

        String sortCar[] = objArray.car2;
        Arrays.sort(sortCar);

        System.out.println(Arrays.toString(sortCar));

        System.out.println(Arrays.mismatch(objArray.car1, objArray.car2));
    }

}