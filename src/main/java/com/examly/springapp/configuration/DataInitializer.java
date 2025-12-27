package com.examly.springapp.configuration;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import com.examly.springapp.model.*;
import com.examly.springapp.repository.*;
import java.time.LocalDateTime;

@Component
public class DataInitializer implements CommandLineRunner {

    private final ProductRepo productRepo;
    private final SupplierRepo supplierRepo;
    private final PurchaseOrderRepo purchaseOrderRepo;

    public DataInitializer(ProductRepo productRepo, SupplierRepo supplierRepo, PurchaseOrderRepo purchaseOrderRepo) {
        this.productRepo = productRepo;
        this.supplierRepo = supplierRepo;
        this.purchaseOrderRepo = purchaseOrderRepo;
    }

    @Override
    public void run(String... args) throws Exception {
        if (productRepo.count() == 0) {
            Product product1 = new Product("Laptop", "High-performance laptop", 999.99, 50);
            Product product2 = new Product("Mouse", "Wireless mouse", 29.99, 100);
            productRepo.save(product1);
            productRepo.save(product2);
        }

        if (supplierRepo.count() == 0) {
            Supplier supplier1 = new Supplier("Tech Corp", "123-456-7890", "contact@techcorp.com", "123 Tech Street");
            supplierRepo.save(supplier1);
        }

        if (purchaseOrderRepo.count() == 0 && supplierRepo.count() > 0) {
            Supplier supplier = supplierRepo.findAll().get(0);
            PurchaseOrder order = new PurchaseOrder("PO-001", LocalDateTime.now(), "PENDING", supplier);
            purchaseOrderRepo.save(order);
        }
    }
}