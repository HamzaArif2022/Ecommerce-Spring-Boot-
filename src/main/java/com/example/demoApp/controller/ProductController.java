package com.example.demoApp.controller;

import com.example.demoApp.entity.Product;
import com.example.demoApp.service.ProductService;
import org.apache.juli.logging.Log;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
@CrossOrigin // this anotation disabled the cors for the local calls
@RestController
public class ProductController {
    private  final ProductService productService;// DI
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("api/products")
    @ResponseBody
    public List<Product> GetProductsList(){
    return this.productService.getProductsList();
    }
    @GetMapping("api/products/{id}")
    @ResponseBody
    public ResponseEntity<Product> GetProductById(@PathVariable Integer id){
          Product products = this.productService.getProductById(id);
          if(products==null){
              return new ResponseEntity<>(HttpStatus.NOT_FOUND);

          }else{

            return new ResponseEntity<Product>(products, HttpStatus.OK);
          }
    }

    @PostMapping("api/products")
    public ResponseEntity<?> add(@RequestPart Product product , @RequestPart MultipartFile file) {
        try {
        Product product =  productService.addProduct(product,file);
            return  new ResponseEntity<>(HttpStatus.CREATED);
        }catch (Exception e){
            return  new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);

        }
    }

    @DeleteMapping("api/products/{id}")
    public void DeleteProduct(@PathVariable Integer id) {
         productService.deleteProduct(id);

        }
    @PutMapping("api/products/{id}")
    public  Product UpdateProduct(@PathVariable Integer id ,@RequestBody Product product) {
        return productService.UpdateProduct(id,product);

    }

}
