import java.util.Scanner;
public class Main {
    static double itemTotal(double price, int qty) {
        return price * qty;
    }
    static double shopiingcartTotal(double[] items) {
        double sum = 0;
        for (int i = 0; i < items.length; i++) {
            sum += items[i];
        }
        return sum;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] items = new double[3];
        for (int i = 0; i < 3; i++) {
            System.out.print("Item name: ");
            String name = scanner.nextLine();
            System.out.print("Price: ");
            double price = scanner.nextDouble();
            System.out.print("Quanty: ");
            int qty = scanner.nextInt();
            scanner.nextLine(); // clear newline

            items[i] = itemTotal(price, qty);
            System.out.println("Total pricd for " + name + ": $" + items[i]);
        }

        System.out.println("shoopingCart total: $" + shopiingcartTotal(items));
        scanner.close();
    }
}