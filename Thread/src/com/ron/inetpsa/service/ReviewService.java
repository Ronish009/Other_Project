package com.ron.inetpsa.service;

import com.ron.inetpsa.model.CustomerReview;
import structuredconcurrency.ProductPageWithStructuredConcurrency;

public class ReviewService {
    public static CustomerReview getReviews(String productId, boolean delay) throws InterruptedException {
        System.out.println("→ [Review Service] STARTED");
        int totalDelay = delay ? 5000 : 300;
        int step = 100;
        for (int i = 1; i <= totalDelay / step; i++) {
            if (Thread.currentThread().isInterrupted()) {
                System.out.println("⚠️ [Review Service] INTERRUPTED at step " + i);
                throw new InterruptedException("Review Service interrupted");
            }
            Thread.sleep(step);
        }
        System.out.println("✓ [Review Service] COMPLETED");
        return new CustomerReview(productId, 4.6, 248);
    }
}

