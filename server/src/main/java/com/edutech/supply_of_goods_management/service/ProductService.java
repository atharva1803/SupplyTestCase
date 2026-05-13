package com.edutech.supply_of_goods_management.service;
import com.edutech.supply_of_goods_management.entity.Product;
import com.edutech.supply_of_goods_management.entity.User;
import com.edutech.supply_of_goods_management.exception.ResourceNotFoundException;
import com.edutech.supply_of_goods_management.repository.ProductRepository;
import com.edutech.supply_of_goods_management.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepo;

    @Autowired
    private UserRepository userRepo;

    public Product createProduct(Product product) {
        Long manufacturerId = product.getManufacturerId();
        if (manufacturerId == null) {
            throw new RuntimeException("manufacturerId is required");
        }

        User manufacturer = userRepo.findById(manufacturerId)
                .orElseThrow(() -> new ResourceNotFoundException("Manufacturer not found"));

        product.setManufacturer(manufacturer);
        return productRepo.save(product);
    }

    public Product updateProduct(Long id, Product incoming) {
        Product existing = productRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        existing.setName(incoming.getName());
        existing.setDescription(incoming.getDescription());
        existing.setPrice(incoming.getPrice());
        existing.setStockQuantity(incoming.getStockQuantity());

        return productRepo.save(existing);
    }

    public List<Product> getProductsByManufacturer(Long manufacturerId) {
        return productRepo.findByManufacturer_Id(manufacturerId);
    }

    public List<Product> getAllProducts() {
        return productRepo.findAll();
    }
}

// import com.edutech.supply_of_goods_management.entity.Product;