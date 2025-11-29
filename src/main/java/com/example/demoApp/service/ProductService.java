package com.example.demoApp.service;

import com.example.demoApp.entity.Product;
import org.springframework.web.multipart.MultipartFile;

import java.awt.font.MultipleMaster;
import java.io.IOException;
import java.util.List;
// this service is implement only the function the the impl service will use
public interface ProductService {
    // only the declaration of the method
    List<Product> getProductsList();

    Product addProduct(Product product , MultipartFile imageFile) throws IOException;

    void deleteProduct(Integer id);

    Product getProductById(Integer id);

    Product UpdateProduct(Integer id, Product updatedProduct);
}
