package Task6.geometry3d;
import Task6.geometry2d.Figure;
import Task6.exceptions.InvalidBaseException;
import Task6.exceptions.NegativeHeightException;

public class Cylinder {
    private Figure base;
    private double height;
    
    public Cylinder(Figure base, double height) throws InvalidBaseException, NegativeHeightException {
        if (base == null) {
            throw new InvalidBaseException("Основание не может быть нулевой");
        }
        if (height < 0) {
            throw new NegativeHeightException("Высота не может быть отрицательной: " + height);
        }
        this.base = base;
        this.height = height;
    }
    
    public double volume() {
        return base.area() * height;
    }
    
    @Override
    public String toString() {
        return "Цилиндр(Основание=" + base + ", Высота=" + height + ")";
    }
}