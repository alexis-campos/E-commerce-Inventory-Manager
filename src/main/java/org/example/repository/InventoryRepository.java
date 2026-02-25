package org.example.repository;
import org.example.exceptions.EmptyInventory;
import org.example.exceptions.InvalidProduct;
import org.example.model.Product;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class InventoryRepository {
    private FileManager fileManager = new FileManager();
    private List<Product> database = fileManager.loadFromJson();

    public void saveProduct(Product product){
        database.add(product);
        fileManager.saveToJson(database);
    }

    public void deleteProduct (String name) throws InvalidProduct{
        List<Product> result = database.stream()
                .filter(e -> e.name().equalsIgnoreCase(name))
                .collect(Collectors.toList());
        if (result.isEmpty()){
            throw new InvalidProduct("Error: The product '" + name + "' not exist in the inventory.");
        }else {
            database.removeIf(e -> e.name().equalsIgnoreCase(name));
        }
        fileManager.saveToJson(database);
    }

    public List<Product> searchForProductByName(String name) throws InvalidProduct {
        List<Product> result = database.stream()
                .filter(e -> e.name().equalsIgnoreCase(name))
                .collect(Collectors.toList());
        if (result.isEmpty()) {
            throw new InvalidProduct("Error: The product '" + name + "' not exist in the inventory.");
        }
        return result;
    }

    public List<Product> getDatabase() throws EmptyInventory {
        if (database.isEmpty()){
            throw new EmptyInventory("The inventory is empty");
        }
        else {
            return database;
        }
    }

    public void updateStock(String name, int newStock) throws InvalidProduct{
        List<Product> result = database.stream()
                .filter(e -> e.name().equalsIgnoreCase(name))
                .collect(Collectors.toList());
        if (result.isEmpty()){
            throw new InvalidProduct("Error: The product '" + name + "' not exist in the inventory.");
        }else {
            database.replaceAll(e -> {
                if (e.name().equalsIgnoreCase(name)) {
                    return new Product(e.name(), e.price(), newStock, e.category());
                }
                return e;
            });
        }
        fileManager.saveToJson(database);

    }

}
