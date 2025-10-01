package Main;
import Task5.Table;

public class FiveTask {
    public void Run() {

        Table table = new Table(3,3);

        System.out.println("Строки таблицы " + table.rows());
        System.out.println("Столбцы таблицы: " + table.cols());

        System.out.println("Изначальная таблица ");
        System.out.print(table.toString());

        table.setValue(0, 0, 911);
        table.setValue(0, 1, 1488);
        table.setValue(0, 2, 228);
        table.setValue(1, 0, 52);
        table.setValue(1, 1, 322);
        table.setValue(1, 2, 42);
        table.setValue(2, 0, 282);
        table.setValue(2, 1, 67);
        table.setValue(2, 2, 69);

        System.out.println("Изменёная таблица: ");
        System.out.print(table.toString());


        System.out.println("Отдельные значения таблицы: ");
        System.out.println(table.getValue(0, 0));
        System.out.println(table.getValue(0, 1));
        System.out.println(table.getValue(0, 2));
        System.out.println(table.getValue(1, 0));
        System.out.println(table.getValue(1, 1));
        System.out.println(table.getValue(1, 2));
        System.out.println(table.getValue(2, 0));
        System.out.println(table.getValue(2, 1));
        System.out.println(table.getValue(2, 2));

        System.out.println("Среднее значение таблицы: " + table.average());
    }
}
