package Task4;
import java.util.ArrayList;
import java.util.List;

public class OddEvenSeparator {
    private List<Integer> evenArray;
    private List<Integer> oddArray;

    public OddEvenSeparator() {
        evenArray = new ArrayList<>();
        oddArray = new ArrayList<>();
    }

    public void addNumber(int number) {
        if (number % 2 == 0)
            evenArray.add(number);
        else
            oddArray.add(number);
    }
    
    public void even() {
        System.out.println(evenArray);
    }

    public void odd() {
       System.out.println(oddArray); 
    }
}
