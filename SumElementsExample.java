import java.util.ArrayList;

public class SumElementsExample {
    public static void main(String[] args) {

        
        ArrayList<Integer> numbers = new ArrayList<>();

        
        numbers.add(5);
        numbers.add(15);
        numbers.add(25);
        numbers.add(35);

        
        int sum = 0;

        
        for (int value : numbers) {
            sum += value;
        }

        
        System.out.println("Sum of all elements: " + sum);
    }
}

