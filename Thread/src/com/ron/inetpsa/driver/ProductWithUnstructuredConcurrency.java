package com.ron.inetpsa.driver;

import com.ron.inetpsa.model.CustomerReview;
import com.ron.inetpsa.model.InventoryStatus;
import com.ron.inetpsa.model.ProductData;
import com.ron.inetpsa.model.ProductDetails;
import com.ron.inetpsa.service.InventoryService;
import com.ron.inetpsa.service.ProductService;
import com.ron.inetpsa.service.ReviewService;
import structuredconcurrency.ProductPageWithStructuredConcurrency;

import java.util.concurrent.*;

class ProductWithUnstructuredConcurrency{


private final ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor();

/*public ProductData loadProductPage(String productId, boolean simulateHang, boolean simulateFailure, boolean simulateReviewDelay)
        throws Exception {

    //  Future
    Future<ProductDetails> productFuture = executor.submit(() -> ProductService.getProductDetails(productId));
    Future<InventoryStatus> inventoryFuture = executor.submit(() ->
            InventoryService.getInventoryStatus(productId, simulateHang, simulateFailure));
    Future<CustomerReview> reviewsFuture = executor.submit(() ->
            ReviewService.getReviews(productId, simulateReviewDelay));

    ProductDetails product = productFuture.get();
    InventoryStatus inventory = inventoryFuture.get();
    CustomerReview reviews = reviewsFuture.get();

    return new ProductData(product, inventory, reviews);


}*/

/*
    public ProductData loadProductPage(String productId, boolean simulateHang, boolean simulateFailure, boolean simulateReviewDelay)
            throws Exception {

        CompletableFuture<ProductDetails> productFuture =
                CompletableFuture.supplyAsync(() -> {
                    try {
                        return ProductService.getProductDetails(productId);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }, executor);

        CompletableFuture<InventoryStatus> inventoryFuture =
                CompletableFuture.supplyAsync(() -> {
                    try {
                        return InventoryService.getInventoryStatus(
                                productId, simulateHang, simulateFailure);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }, executor);

        CompletableFuture<CustomerReview> reviewFuture =
                CompletableFuture.supplyAsync(() -> {
                    try {
                        return ReviewService.getReviews(productId, simulateReviewDelay);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }, executor);


        // FAIL-FAST HANDLER
        CompletableFuture<Void> failFast =
                CompletableFuture.anyOf(productFuture, inventoryFuture, reviewFuture)
                        .thenAccept(ignored -> {})
                        .exceptionally(ex -> {
                            productFuture.cancel(true);
                            inventoryFuture.cancel(true);
                            reviewFuture.cancel(true);
                            throw new CompletionException(ex);
                        });

        // Wait for all to complete
        CompletableFuture.allOf(productFuture, inventoryFuture, reviewFuture).join();

        return new ProductData(
                productFuture.join(),
                inventoryFuture.join(),
                reviewFuture.join()
        );


    }
*/

    public ProductData loadProductPage(String productId, boolean simulateHang, boolean simulateFailure, boolean simulateReviewDelay)
            throws Exception {


        try (var scope = new StructuredTaskScope.ShutdownOnFailure()) {
            var productTask = scope.fork(() -> ProductService.getProductDetails(productId));
            var inventoryTask = scope.fork(() -> InventoryService.getInventoryStatus(productId, simulateHang, simulateFailure));
            var reviewTask = scope.fork(() -> ReviewService.getReviews(productId, simulateReviewDelay));

            scope.join();             // Wait for all tasks or fail-fast
            scope.throwIfFailed();    // Throw if any task failed

            return new ProductData(
                    productTask.get(),
                    inventoryTask.get(),
                    reviewTask.get()
            );
        }
    }


// Scenario 1: Failure in one task doesn't cancel others
public void runScenario1_FailureDoesNotCancelOthers() {
    System.out.println("\n=== [Scenario 1] Failure in One Subtask Doesn't Cancel Others ===");
    try {
        loadProductPage("P-FAIL-1", false, true, false);
    } catch (Exception e) {
        System.out.println("❌ Caught in parent: " + e.getMessage());
    }
}


// Scenario 2: User interrupt doesn't affect child tasks
public void runScenario2_NoCancellationPropagation() throws Exception {
    System.out.println("\n=== [Scenario 2] No Interruption/Cancellation Propagation ===");
    Thread parent = new Thread(() -> {
        try {
            loadProductPage("P-CANCEL", false, false, false);
            System.out.println("→ [Parent Thread] Completed");
        } catch (InterruptedException e) {
            System.out.println("⚠️ [Parent Thread] Interrupted.");
        } catch (Exception e) {
            System.out.println("❌ [Parent Thread] Failed: " + e.getMessage());
        }
    });

    parent.start();
    Thread.sleep(200); // Let tasks start
    System.out.println(">>> Simulating user cancellation...");
    parent.interrupt();
    parent.join();
}
// Scenario 3: Failure + blocking – wasted time avoided
public void runScenario3_AvoidWastedTimeOnFailure() throws Exception {
    System.out.println("\n=== [Scenario 3] Failure + Blocking = Canceled Early ===");
    try {
        loadProductPage("P-WASTE", false, true, true);
    } catch (Exception e) {
        System.out.println("❌ Caught in parent: " + e.getMessage());
    }
}


void main() throws Exception {
    ProductWithUnstructuredConcurrency p = new ProductWithUnstructuredConcurrency();
    //p.runScenario1_FailureDoesNotCancelOthers();
    //p.runScenario2_NoCancellationPropagation();
    p.runScenario3_AvoidWastedTimeOnFailure();
    System.out.println("Completed");
}
}