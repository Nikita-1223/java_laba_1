import java.util.Scanner;

public class task_2 {
    private int numerator;
    private int denominator;

    public void init(int numerator, int denominator) {
        if (denominator == 0) {
            throw new IllegalArgumentException("Знаменатель не может быть равен нулю");
        }
        this.numerator = numerator;
        this.denominator = denominator;
    }

    public void read() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите числитель: ");
        int num = scanner.nextInt();

        int denom;
        do {
            System.out.print("Введите знаменатель (не ноль): ");
            denom = scanner.nextInt();
            if (denom == 0) {
                System.out.println("Ошибка: знаменатель не может быть нулем!");
            }
        } while (denom == 0);

        this.numerator = num;
        this.denominator = denom;
    }

    public void display() {
        System.out.println(numerator + "/" + denominator);
    }

    public int getNumerator() {
        return numerator;
    }

    public void setNumerator(int numerator) {
        this.numerator = numerator;
    }

    public int getDenominator() {
        return denominator;
    }

    public void setDenominator(int denominator) {
        if (denominator == 0) {
            throw new IllegalArgumentException("Знаменатель не может быть равен нулю");
        }
        this.denominator = denominator;
    }

    public double getFractionalPart() {
        return (double)(numerator % denominator) / denominator;
    }

    public static task_2 add(task_2 f1, task_2 f2) {
        task_2 result = new task_2();
        int newNumerator = f1.numerator * f2.denominator + f2.numerator * f1.denominator;
        int newDenominator = f1.denominator * f2.denominator;
        result.init(newNumerator, newDenominator);
        return result;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Первая дробь");
        task_2 fraction1 = new task_2();
        fraction1.read();

        System.out.print("Первая дробь: ");
        fraction1.display();
        System.out.println("Дробная часть: " + fraction1.getFractionalPart());

        System.out.println("\nВторая дробь");
        task_2 fraction2 = new task_2();
        fraction2.read();

        System.out.print("Вторая дробь: ");
        fraction2.display();
        System.out.println("Дробная часть: " + fraction2.getFractionalPart());

        System.out.println("\nСложение дробей");
        task_2 sum = task_2.add(fraction1, fraction2);
        System.out.print("Результат сложения: ");
        sum.display();
        System.out.println("Дробная часть результата: " + sum.getFractionalPart());

        System.out.println("\nРабота с геттерами и сеттерами");
        System.out.println("Числитель первой дроби: " + fraction1.getNumerator());
        System.out.println("Знаменатель первой дроби: " + fraction1.getDenominator());

        fraction1.setNumerator(3);
        fraction1.setDenominator(7);
        System.out.print("Первая дробь после изменения: ");
        fraction1.display();
    }
}