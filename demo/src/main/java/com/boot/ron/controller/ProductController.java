package com.boot.ron.controller;

import com.boot.ron.entity.Product;
import com.boot.ron.excpetions.ErrorResponse;
import com.boot.ron.excpetions.ProductNotFoundException;
import com.boot.ron.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/product/v1")
public class ProductController {

    @Autowired
    private ProductService productService;

    @RequestMapping("/")
    public String sayHello1()   {
        return "Welcome Ronish";
    }

    @GetMapping("/getProductById/{productId}")
    public ResponseEntity<?> getBookId(@PathVariable("productId") Integer productId) {
       // Normal handling
        /* try {
            Product product = productService.FindById(productId)
                    .orElseThrow(() -> new ProductNotFoundException("Product not found with Id: " + productId));
            return ResponseEntity.ok(product);
        }catch (ProductNotFoundException e) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "Product not found"
            );
        }*/
       //Custom call handling
       /* try {
            Product product = productService.FindById(productId)
                    .orElseThrow(() -> new ProductNotFoundException("Product not found with Id: " + productId));
            return ResponseEntity.ok(product);
        }catch (ProductNotFoundException e) {
            ErrorResponse error = new ErrorResponse(LocalDateTime.now(),e.getMessage(),"Product not found with Id: " + productId);
           return new ResponseEntity<>(error,HttpStatus.NOT_FOUND);
        }*/
        //Use of @ExceptionHandler
            Product product = productService.FindById(productId)
                    .orElseThrow(() -> new ProductNotFoundException("Product not found with Id: " + productId));
            return ResponseEntity.ok(product);

    }

    @GetMapping("/getProductByName/{productName}")
    public ResponseEntity<?> getBookId(@PathVariable("productName") String productName) {
        Product product = productService.findByName(productName)
                .orElseThrow(()-> new ProductNotFoundException("Product not found with name: "+productName));
        return ResponseEntity.ok().body(product);

    }

    @PostMapping("/addProduct")
    public ResponseEntity<Product> addProduct
            (@Valid @RequestBody Product product) throws InterruptedException {
        try {
            Product createdProduct =
                    productService.addProduct(product);
            return new ResponseEntity<>(createdProduct,
                    HttpStatus.CREATED);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

@ExceptionHandler({ProductNotFoundException.class})
    public ResponseEntity<?> handleProductNotFoundException(ProductNotFoundException exe){
        ErrorResponse error = new ErrorResponse(LocalDateTime.now(),exe.getMessage(),"Product not found ");
        return new ResponseEntity<>(error,HttpStatus.NOT_FOUND);
    }
}
