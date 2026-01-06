package com.boot.ron.demo.service;

import com.boot.ron.entity.Product;
import com.boot.ron.repository.ProductRepository;
import com.boot.ron.service.ProductService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {
    @Mock
    ProductRepository productRepository;

    @InjectMocks
    ProductService productService;

    @Test
    void addProductShouldAddProductSuccessfully() {
        System.out.println("myFirst Unit Test");
        Product product = new Product();
        product.setId(1);
        product.setStock(34);
        product.setName("Test Product");
        product.setDescription("Test Description");
        product.setPrice(22);
        Mockito.when(productRepository.save(product)).thenReturn(product);
        Product p = productService.addProduct(product);
        System.out.println(p);
        Assertions.assertEquals(product.getId(), p.getId());
    }

    @Test
    void deleteProductSHOuldDeleteProductSuccessfully() {
        System.out.println("delete Unit Test");
        Mockito.doNothing().when(productRepository).deleteById(1);
        productService.deleteProduct(1);
        Mockito.verify(productRepository, Mockito.times(1)).deleteById(1);

    }

    @Test
    void privateMethodvalidateProductName() throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        Method validateProductName = ProductService.class.getDeclaredMethod("validateProductName", String.class);
        validateProductName.setAccessible(true);
        Boolean b = (Boolean) validateProductName.invoke(productService,"Book");
         Assertions.assertTrue(b);
    }
}
