package org.example;

import org.example.exceptions.EmptyInventory;
import org.example.exceptions.InvalidParameter;
import org.example.exceptions.InvalidProduct;
import org.example.model.Product;
import org.example.service.InventoryService;
import org.example.service.InventoryStatisticsService;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class InventoryServiceTest {
    @Test
    public void testAddProduct() throws EmptyInventory, InvalidParameter {
        // Arrange
        Product product = new Product("Bread", 14, 22, "Flours");
        InventoryService inventoryService = new InventoryService();

        // Act
        inventoryService.addProduct(product);

        // Assert
        List<Product> productsInSystem = inventoryService.getAllProducts();
        assertEquals(1, productsInSystem.size(), "The inventory must have exactly 1 product");
        assertEquals("Bread", productsInSystem.get(0).name());
    }

    @Test
    public void testDeleteProduct() throws EmptyInventory, InvalidProduct, InvalidParameter{
        // Arrange
        Product product = new Product("Bread", 14, 22, "Flours");
        InventoryService inventoryService = new InventoryService();

        // Act
        inventoryService.addProduct(product);
        inventoryService.deleteProductByName("Bread");

        // Assert
        List<Product> productsInSystem = inventoryService.getAllProducts();
        assertEquals(0, productsInSystem.size(), "The inventory must have exactly 0 product");

    }

    @Test
    public void testUpdateStockByName() throws EmptyInventory, InvalidProduct, InvalidParameter {
        // Arrange
        Product product = new Product("Bread", 14, 22, "Flours");
        InventoryService inventoryService = new InventoryService();

        // Act
        inventoryService.addProduct(product);

        // Assert
        inventoryService.updateStockByName("Bread", 5);
        List<Product> productsInSystem = inventoryService.getAllProducts();
        assertEquals(5, productsInSystem.get(0).stock());

    }

    @Test
    public void testSearchForProductByName() throws InvalidParameter{
        // Arrange
        Product product = new Product("Bread", 14, 22, "Flours");
        InventoryService inventoryService = new InventoryService();

        // Act
        inventoryService.addProduct(product);

        // Assert
        List<Product> productSearchByName = null;
        try {
            productSearchByName = inventoryService.getProductByName("Bread");
        } catch (InvalidProduct e) {
            throw new RuntimeException(e);
        }
        assertEquals(1, productSearchByName.size(), "You should find 1 product");
        assertEquals("Bread", productSearchByName.get(0).name());
    }

    @Test
    public void testGetAllProducts() throws EmptyInventory, InvalidParameter{
        // Arrange
        Product product = new Product("Bread", 14, 22, "Flours");
        InventoryService inventoryService = new InventoryService();

        // Act
        inventoryService.addProduct(product);

        // Assert
        List<Product> productsInSystem = inventoryService.getAllProducts();
        assertEquals(1, productsInSystem.size(), "The inventory must have exactly 1 product");

    }

    @Test
    public void testAddProductThrowsExceptionWhenStockIsNegative() {
        // Arrange
        InventoryService inventoryService = new InventoryService();
        Product defectiveProduct = new Product("Veneno", 10.0, -5, "Tóxicos");

        // Act & Assert
        InvalidParameter exception = assertThrows(InvalidParameter.class, () -> {
            inventoryService.addProduct(defectiveProduct);
        });
        assertEquals("The number cannot be 0 or negative", exception.getMessage());
    }

}
