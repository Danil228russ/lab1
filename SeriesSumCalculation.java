public class SeriesSumCalculation {
    public static void main(String[] args) {
        double sum = 0.0;
        double term;
        int n = 2;
        final double THRESHOLD = 1e-6;

        do {
            term = 1.0 / (n * n + n - 2);
            sum += term;
            n++;
        } while (term >= THRESHOLD);

        System.out.printf("Сумма ряда: %.8f%n", sum);
        System.out.println("Количество просуммированных членов: " + (n - 2));
    }
}