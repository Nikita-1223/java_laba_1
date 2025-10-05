import java.util.Scanner;

class FurnitureElement {
    private int weight;
    private double pricePerGram;

    public void init(int weight, double pricePerGram) {
        this.weight = weight;
        this.pricePerGram = pricePerGram;
    }

    public void read() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите вес элемента (г): ");
        this.weight = scanner.nextInt();
        System.out.print("Введите цену за грамм: ");
        this.pricePerGram = scanner.nextDouble();
    }

    public void display() {
        System.out.println("Вес: " + weight + "г, Цена за грамм: " + pricePerGram + ", Стоимость: " + calculateCost() + " руб.");
    }

    public double calculateCost() {
        return weight * pricePerGram;
    }

    public int getWeight() {
        return weight;
    }

    public double getPricePerGram() {
        return pricePerGram;
    }
}

public class task_3 {
    private String productName;
    private FurnitureElement elem1;
    private FurnitureElement elem2;
    private FurnitureElement elem3;
    private int quantity1;
    private int quantity2;
    private int quantity3;
    private double assemblyCost;

    public void init(String name, FurnitureElement e1, FurnitureElement e2, FurnitureElement e3,
                     int q1, int q2, int q3, double assembly) {
        this.productName = name;
        this.elem1 = e1;
        this.elem2 = e2;
        this.elem3 = e3;
        this.quantity1 = q1;
        this.quantity2 = q2;
        this.quantity3 = q3;
        this.assemblyCost = assembly;
    }

    public void read() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите название изделия: ");
        this.productName = scanner.nextLine();

        System.out.println("\nВвод данных для первого элемента:");
        this.elem1 = new FurnitureElement();
        elem1.read();
        System.out.print("Введите количество первого элемента: ");
        this.quantity1 = scanner.nextInt();

        System.out.println("\nВвод данных для второго элемента:");
        this.elem2 = new FurnitureElement();
        elem2.read();
        System.out.print("Введите количество второго элемента: ");
        this.quantity2 = scanner.nextInt();

        System.out.println("\nВвод данных для третьего элемента:");
        this.elem3 = new FurnitureElement();
        elem3.read();
        System.out.print("Введите количество третьего элемента: ");
        this.quantity3 = scanner.nextInt();

        System.out.print("Введите стоимость сборки: ");
        this.assemblyCost = scanner.nextDouble();
    }

    public void display() {
        System.out.println("\nИнформация об изделии:");
        System.out.println("Название: " + productName);

        System.out.println("\nЭлемент 1:");
        elem1.display();
        System.out.println("Количество: " + quantity1);

        System.out.println("\nЭлемент 2:");
        elem2.display();
        System.out.println("Количество: " + quantity2);

        System.out.println("\nЭлемент 3:");
        elem3.display();
        System.out.println("Количество: " + quantity3);

        System.out.println("\nСтоимость сборки: " + assemblyCost + " руб.");
        System.out.println("Общая стоимость изделия: " + calculateTotalCost() + " руб.");
        System.out.println("Максимальная стоимость элемента: " + findMaxCostElement() + " руб.");
    }

    public double calculateTotalCost() {
        double total = 0;
        total += elem1.calculateCost() * quantity1;
        total += elem2.calculateCost() * quantity2;
        total += elem3.calculateCost() * quantity3;
        total += assemblyCost;
        return total;
    }

    public double findMaxCostElement() {
        double cost1 = elem1.calculateCost();
        double cost2 = elem2.calculateCost();
        double cost3 = elem3.calculateCost();
        return Math.max(cost1, Math.max(cost2, cost3));
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Демонстрация работы системы:");

        FurnitureElement element = new FurnitureElement();
        System.out.println("\nДемонстрация FurnitureElement (элемент мебели)");
        element.read();
        element.display();

        task_3 product = new task_3();
        System.out.println("\nДемонстрация task_3 (мебель)");
        product.read();
        product.display();

        scanner.close();
    }
}