package Task1;
public class Button {
    private int count;

    public Button() {
        count = 0;
    }

    public void click() {
        count++;
        System.out.println("количество нажатий" + count);

    }

    public int getCount() {
        return count;
    }

}
