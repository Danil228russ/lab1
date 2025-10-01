package Main;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        while (true) {
            var in = new Scanner(System.in);

            System.out.println(
                    "1. Первое задание\n2. Второе задание\n3. Третье задание\n4. Четвёртое задание\n5. Пятое задание\n6. Шестое задание\n7. Выход\nВыберите пункт ");
            int choice = in.nextInt();
            switch (choice) {
                case 1: {
                    var task = new FirstTask();
                    task.Run();
                    break;
                }
                case 2: {
                    var task = new SecondTask();
                    task.Run();
                    break;
                }
                case 3: {
                    var task = new ThirdTask();
                    task.Run();
                    break;
                }
                case 4: {
                    var task = new FourthTask();
                    task.Run();
                    break;
                }
                case 5: {
                    var task = new FiveTask();
                    task.Run();
                    break;
                }
                case 6: {
                    var task = new SixTask();
                    task.Run();
                    break;
                }
                case 7:
                    return;
                default:
                    return;
            }
        }

    }

}
