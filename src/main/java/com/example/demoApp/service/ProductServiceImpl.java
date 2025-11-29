package com.example.demoApp.service;

import com.example.demoApp.entity.Product;
import com.example.demoApp.repository.ProductRepository;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;


@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository ProductRepo;
    public ProductServiceImpl(ProductRepository ProductRepo) {
        this.ProductRepo = ProductRepo;
    }


    @Override
    public List<Product> getProductsList() {

        return ProductRepo.findAll();
    }

    @Override
    public Product addProduct(Product product , MultipartFile imageFile) throws IOException {
        product.setImageName(imageFile.getOriginalFilename());
        product.setImageType(imageFile.getContentType());
        product.setImageDate(imageFile.getBytes());
        return ProductRepo.save(product);
    }

    @Override
    public void deleteProduct(Integer id) {
          ProductRepo.deleteById(id) ;
    }
    @Override
    public Product getProductById(Integer id) {
        return ProductRepo.findById(id).orElse(null);
    }

    @Override
    public Product UpdateProduct(Integer id, Product updatedProduct) {
        Product existingProduct= ProductRepo.findById(id).orElse(null
        );
        if (existingProduct != null) {
            existingProduct.setName(updatedProduct.getName());
            existingProduct.setPrice(updatedProduct.getPrice());

                return  ProductRepo.save(existingProduct);
        };
        return null;
    }
}
