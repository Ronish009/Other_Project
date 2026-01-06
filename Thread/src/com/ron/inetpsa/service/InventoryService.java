package com.ron.inetpsa.service;

import com.ron.inetpsa.model.InventoryStatus;


public class InventoryService {
    public static InventoryStatus getInventoryStatus(String productId, boolean hang, boolean fail)
            throws InterruptedException {
        System.out.println("→ [Inventory Service] STARTED");
        if (hang) {
            System.out.println("!!! [Inventory Service] HANGING indefinitely...");
            Thread.sleep(Long.MAX_VALUE);
        }
        if (fail) {
            Thread.sleep(300);
            System.out.println("✗ [Inventory Service] THROWING exception");
            throw new RuntimeException("Inventory service failed for product: " + productId);
        }

        for (int i = 1; i <= 4; i++) {
            if (Thread.currentThread().isInterrupted()) {
                System.out.println("⚠️ [Inventory Service] INTERRUPTED at step " + i);
                throw new InterruptedException("Inventory Service interrupted");
            }
            Thread.sleep(100);
        }

        System.out.println("✓ [Inventory Service] COMPLETED");
        return new InventoryStatus(productId, 12, true);
    }
}
