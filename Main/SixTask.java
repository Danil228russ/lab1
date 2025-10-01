package Main;

import Task6.geometry2d.Circle;
import Task6.geometry2d.Rectangle;
import Task6.geometry3d.Cylinder;

public class SixTask {
    public void Run() {
        try {
            Circle circle = new Circle(7.2);
            Rectangle rectangle = new Rectangle(6.9, 1.2);
            
            Cylinder cylinder1 = new Cylinder(circle, 10.69);
            Cylinder cylinder2 = new Cylinder(rectangle, 1488.0);
            
            System.out.println(circle);
            System.out.println("Площадь: " + circle.area());
            System.out.println("Периметр: " + circle.perimeter());
            
            System.out.println(cylinder1);
            System.out.println("Объём: " + cylinder1.volume());
            
            System.out.println(cylinder2);
            System.out.println("Объём: " + cylinder2.volume());
            
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
