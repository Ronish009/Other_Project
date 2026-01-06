package com.ron.inetpsa.service;

import com.ron.inetpsa.model.ProductDetails;


public class ProductService {
    public static ProductDetails getProductDetails(String productId) throws InterruptedException {
        System.out.println("→ [Product Service] STARTED");
        //CommonUtil.waitForUserInput();
        for (int i = 1; i <= 5; i++) {
            if (Thread.currentThread().isInterrupted()) {
                System.out.println("⚠️ [Product Service] INTERRUPTED at step " + i);
                throw new InterruptedException("Product Service interrupted");
            }
            Thread.sleep(100);
        }
        System.out.println("✓ [Product Service] COMPLETED");
        return new ProductDetails(productId, "Wireless Headphones", "Premium noise-canceling headphones");
    }
}
