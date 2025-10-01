package Main;
import java.util.Scanner;
import Task4.OddEvenSeparator;

public class FourthTask {
    public void Run() {
        var separator = new OddEvenSeparator(); 
        var in = new Scanner(System.in);
        System.out.println("Введите числа");
        for (int i = 0; i <= 10; ++i) {
            int number = in.nextInt();
            separator.addNumber(number);
        }
        System.out.println("не чётные:");
        separator.odd();
        System.out.println("чётные:");
        separator.even();
    }
}
