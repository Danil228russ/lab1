package Main;
import java.util.Scanner;
import Task2.Balance;

public class SecondTask {
    public void Run() {
        var in = new Scanner(System.in);
        var balance = new Balance();

        while (true) {
            System.out.println("1. Добавить вес\n2. сравнить\n3. Выход");
            var choice = in.nextInt();
            if (choice == 1) {
                System.out.print("Выберите чашу (L=1/R=2) ");
                var scale = in.nextInt();
                if (scale == 1) {
                    balance.addLeft(in.nextInt());
                    continue;
                }
                if (scale == 2) {
                    balance.addRight(in.nextInt());
                    continue;
                }
            }
            if (choice == 2) {
                balance.compare();
            }
            if (choice == 3)
                return;
        }
    }
}