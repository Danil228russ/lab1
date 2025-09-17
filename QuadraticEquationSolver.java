import java.util.Scanner;

public class QuadraticEquationSolver {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Введите коэффициент a: ");
        double a = scanner.nextDouble();
        
        System.out.print("Введите коэффициент b: ");
        double b = scanner.nextDouble();
        
        System.out.print("Введите коэффициент c: ");
        double c = scanner.nextDouble();
        
        scanner.close();
        
        solveQuadraticEquation(a, b, c);
    }

    public static void solveQuadraticEquation(double a, double b, double c) {
        if (a == 0) {
            System.out.println("Это не квадратное уравнение (a = 0)");
            return;
        }

        double discriminant = b * b - 4 * a * c;
        
        if (discriminant > 0) {
            double root1 = (-b + Math.sqrt(discriminant)) / (2 * a);
            double root2 = (-b - Math.sqrt(discriminant)) / (2 * a);
            System.out.printf("Корни уравнения: %.2f и %.2f%n", root1, root2);
        } else if (discriminant == 0) {
            double root = -b / (2 * a);
            System.out.printf("Уравнение имеет один корень: %.2f%n", root);
        } else {
            System.out.println("Нет вещественных корней");
        }
    }
}