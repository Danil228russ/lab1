package Task2;
public class Balance {
    private int RightScales = 0;
    private int LeftScales = 0;

    public void addRight(int ves) {
        RightScales += ves;
    }

    public void addLeft(int ves) {
        LeftScales += ves;
    }

    public void compare() {
        if (RightScales > LeftScales) {
            System.out.println("R");
            return;
        }
        if (RightScales < LeftScales) {
            System.out.println("L");
            return;
        }
        if (RightScales == LeftScales) {
            System.out.println("=");
            return;
        }
    }

}
