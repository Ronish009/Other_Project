package com.boot.ron.service;


import com.boot.ron.repository.ProductRepository;
import com.boot.ron.entity.Product;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class ProductService implements InitializingBean, DisposableBean {

    private final ProductRepository productRepository;

    @Autowired
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
        System.out.println("ProductService Bean Injection created");
    }

    @Override
    public void afterPropertiesSet() throws Exception {
        System.out.println("After PropertiesSet");
    }

    @Override
    public void destroy() throws Exception {
        System.out.println("Before destroy");
    }

    public Product addProduct(Product product) {
        log.info("addProduct in DB");
        boolean validName=validateProductName(product.getName());
        if(validName) {
            return productRepository.save(product);
        }else {
            throw new RuntimeException("Product name is invalid");
        }
    }

    public Optional<Product> FindById(Integer id) {
        return productRepository.findById(id);
    }

        public void deleteProduct(int id) {
        productRepository.deleteById(id);
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    private boolean validateProductName(String name) {
        return name != null && !name.isEmpty();
    }

    public Optional<Product> findByName(String name) {
        log.info("findByName in DB");
        return productRepository.findByName(name);
    }

   public void updateProductStock(int id, int stock) {
        log.info("updateProductStock in DB");

        Optional<Product> product = productRepository.findById(id);
        if(product.isPresent()) {
            Product product1 = product.get();
            int newStock = product1.getStock() + stock;
            product1.setStock(newStock);
            log.info("New Stock of Product : {}",newStock);
            productRepository.save(product1);
        }else {
            log.warn("Product with id {} not found",id);
        }

   }



}
