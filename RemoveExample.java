import java.util.ArrayList;

public class RemoveExample {
    public static void main(String[] args) {
        ArrayList<String> cities = new ArrayList<>();

        cities.add("Mumbai");
        cities.add("Delhi");
        cities.add("Chennai");
        cities.add("Kolkata");

        cities.remove("Delhi");     
        cities.remove(2);           

        System.out.println(cities);
    }
}

