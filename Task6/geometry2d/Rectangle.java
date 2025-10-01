package Task6.geometry2d;
import Task6.exceptions.NegativeSizeException;

public class Rectangle implements Figure {
    private double width;
    private double height;
    
    public Rectangle(double width, double height) throws NegativeSizeException {
        if (width < 0 || height < 0) {
            throw new NegativeSizeException("Ширина и высота не могут быть отрицательными: " + width + ", " + height);
        }
        this.width = width;
        this.height = height;
    }
    
    @Override
    public double area() {
        return width * height;
    }
    
    @Override
    public double perimeter() {
        return 2 * (width + height);
    }
    
    @Override
    public String toString() {
        return "Прямоугольник(Ширина=" + width + ", Высота=" + height + ")";
    }
}
