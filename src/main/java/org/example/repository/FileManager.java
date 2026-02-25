package org.example.repository;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.model.Product;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class FileManager {
    private static final String FILE_PATH = "inventory.json";
    private ObjectMapper objectMapper = new ObjectMapper();

    public void saveToJson(List<Product> products) {
        try {
            objectMapper.writeValue(new File(FILE_PATH), products);
        } catch (IOException e) {
            System.out.println("Critical error saving file: " + e.getMessage());
        }
    }

    public List<Product> loadFromJson() {
        File file = new File(FILE_PATH);
        if (!file.exists()) {
            return new ArrayList<>();
        }
        try {
            return objectMapper.readValue(file, new TypeReference<List<Product>>() {});
        } catch (IOException e) {
            System.out.println("Critical error read file: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}