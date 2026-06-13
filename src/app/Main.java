package app;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Product> products = Arrays.asList(
                new Product("Laptop", "Electronics", 1200.0),
                new Product("Coffee Maker", "Appliances", 80.0),
                new Product("Headphones", "Electronics", 150.0),
                new Product("Blender", "Appliances", 50.0)
        );

        Map<String, Double> averageResult = products.stream()
                .collect(Collectors.groupingBy(Product::getCategory, Collectors.averagingDouble(Product::getPrice)));

        averageResult.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .ifPresent(e -> System.out.printf("Category with highest average price: %s - $%.2f%n", e.getKey(), e.getValue()));

        products.stream()
                .max(Comparator.comparingDouble(Product::getPrice))
                .ifPresent(p -> System.out.printf("The most expensive product: %s - $%.2f%n", p.getName(), p.getPrice()));
    }
}
