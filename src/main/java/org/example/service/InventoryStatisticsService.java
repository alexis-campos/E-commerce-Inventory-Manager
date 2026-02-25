package org.example.service;

import org.example.model.Product;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class InventoryStatisticsService {

    public List<Product> getLowerStock(List<Product> allProducts) {
        return allProducts.stream()
                .filter(e -> e.stock() <= 5)
                .collect(Collectors.toList());
    }

    public Optional<Product> getMostExpensive(List<Product> allProducts){
        Comparator<Product> maxPrice = Comparator.comparingDouble(Product::price);
        return allProducts.stream()
                .max(maxPrice);
    }

    public Map<String, List<Product>> productsByCategory(List<Product> allProducts){
        Map<String, List<Product>> productsGroupedByCategory = allProducts.stream()
                .collect(Collectors.groupingBy(Product::category));
        return productsGroupedByCategory;
    }

    public Double totalValue(List<Product> allProducts){
        return allProducts.stream()
                .map(e -> e.price() * e.stock())
                .reduce(0.00, (cumulative, current) -> cumulative + current);
    }

}
