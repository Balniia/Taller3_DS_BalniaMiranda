import java.util.ArrayList;

public class ShoppingCart {
    public static double calculateTotal(ArrayList<Double> prices) {
        double total = 0;
        for (double precio : prices) {
            total += precio;
        }
        return total;
    }
    public static void main(String[] args) {
        ArrayList<Double> prices = new ArrayList<>();
        prices.add(5.50);
        prices.add(10.00);
        prices.add(3.75);
        prices.add(2.25);
        prices.add(8.40);

        double totalCompra = calculateTotal(prices);
        System.out.println("El total de la compra es: $" + totalCompra);

    }
} 