import java.util.Scanner;

public class Main {

    static double value;
    static CurrencyType currIn, currOut;


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        value = scanner.nextDouble();
        scanner.nextLine();
        while (currIn == null) {
            try {
                currIn = CurrencyType.valueOf(scanner.next());
            } catch (IllegalArgumentException e) {
                System.err.println("Wrong currency. Acceptable currencies: USD, EUR, RUB");
            }
        }

        scanner.nextLine();
        while (currOut == null) {
            try {
                currOut = CurrencyType.valueOf(scanner.next());
            } catch (IllegalArgumentException e) {
                System.err.println("Wrong currency. Acceptable currencies: USD, EUR, RUB");
            }
        }

        System.out.println(calc(value, currIn, currOut));
    }

    public static double calc(double value, CurrencyType currIn, CurrencyType currOut) {
        double result = 0;

        switch (currIn) {
            case EUR:
                result = (currOut == CurrencyType.USD? value * 1.17: value * 97.35);
                break;
            case USD:
                result = (currOut == CurrencyType.EUR? value * 0.85: value * 82.9);
                break;
            case RUB: result = (currOut == CurrencyType.USD? value * 0.012: value * 0.01);
        }

        return result;
    }
}