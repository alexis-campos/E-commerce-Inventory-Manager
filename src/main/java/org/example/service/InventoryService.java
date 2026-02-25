package org.example.service;

import org.example.exceptions.EmptyInventory;
import org.example.exceptions.InvalidParameter;
import org.example.exceptions.InvalidProduct;
import org.example.model.Product;
import org.example.repository.InventoryRepository;

import java.util.List;

public class InventoryService {
    InventoryRepository inventoryRepository = new InventoryRepository();

    public void addProduct(Product product) throws InvalidParameter{
        if (product.stock() <= 0){
            throw new InvalidParameter("The number cannot be 0 or negative");
        }
        if (product.price() <= 0){
            throw new InvalidParameter("The number cannot be 0 or negative");
        }
        inventoryRepository.saveProduct(product);
    }

    public void deleteProductByName(String name) throws InvalidProduct{
        inventoryRepository.deleteProduct(name);
    }

    public List<Product> getProductByName(String name) throws InvalidProduct {
        return inventoryRepository.searchForProductByName(name);
    }

    public List<Product> getAllProducts() throws EmptyInventory {
        return inventoryRepository.getDatabase();
    }

    public void updateStockByName(String name, int newStock) throws InvalidProduct{
        inventoryRepository.updateStock(name, newStock);
    }
}
