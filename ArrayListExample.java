import java.util.ArrayList;

public class ArrayListExample {
    public static void main(String[] args) {

        
        ArrayList<String> names = new ArrayList<>();

        
        names.add("Alice");
        names.add("Bob");
        names.add("Charlie");
        names.add("Diana");

        
        System.out.println("List of names:");
        for (String name : names) {
            System.out.println(name);
        }
    }
}
