import java.util.Scanner;
import java.util.ArrayList;

public class PriceUpdater {

  
    public static void applyInflation(ArrayList<Double> prices) {
        for (int i = 0; i < prices.size(); i++) {
            double inflated = prices.get(i) * 1.8;
            inflated = Math.round(inflated * 100.0) / 100.0; // Yuvarla
            prices.set(i, inflated);
        }
    }

  
    public static void insertSorted(ArrayList<Double> prices, double newPrice) {
        int index = 0;
        while (index < prices.size() && prices.get(index) < newPrice) {
            index++;
        }
        prices.add(index, newPrice);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        
        double[] arr1 = {10.5, 15.2, 20.0, 33.9};
        double[] arr2 = {11.0, 14.8, 25.6, 30.0, 50.0};
        double[] merged = PriceMerger.merge(arr1, arr2);

        ArrayList<Double> prices = new ArrayList<>();
        for (double price : merged) {
            prices.add(price);
        }

        while (true) {
            System.out.print("Please enter a new price: ");
            String input = scanner.nextLine();

            if (input.equals("stop")) {
                break;
            }

            double newPrice = Double.parseDouble(input);

            insertSorted(prices, newPrice);
            System.out.println("Applying 80% inflation…");

            applyInflation(prices);

            System.out.print("Updated list: ");
            for (double price : prices) {
                System.out.printf("%.2f ", price);
            }
            System.out.println();
        }

        scanner.close();
    }
}


class PriceMerger {

    public static double[] merge(double[] arr1, double[] arr2) {
        double[] merged = new double[arr1.length + arr2.length];
        int i = 0, j = 0, k = 0;

        while (i < arr1.length && j < arr2.length) {
            if (arr1[i] <= arr2[j]) {
                merged[k++] = arr1[i++];
            } else {
                merged[k++] = arr2[j++];
            }
        }

        while (i < arr1.length) {
            merged[k++] = arr1[i++];
        }

        while (j < arr2.length) {
            merged[k++] = arr2[j++];
        }

        return merged;
    }
}
