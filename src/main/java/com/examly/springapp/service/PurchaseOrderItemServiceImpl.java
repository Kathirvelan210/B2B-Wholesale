package com.examly.springapp.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.PurchaseOrderItem;
import com.examly.springapp.model.PurchaseOrder;
import com.examly.springapp.model.Product;
import com.examly.springapp.repository.PurchaseOrderItemRepo;
import com.examly.springapp.repository.PurchaseOrderRepo;
import com.examly.springapp.repository.ProductRepo;

@Service
public class PurchaseOrderItemServiceImpl implements PurchaseOrderItemService {

    private final PurchaseOrderItemRepo repo;
    private final PurchaseOrderRepo purchaseOrderRepo;
    private final ProductRepo productRepo;
    
    public PurchaseOrderItemServiceImpl(PurchaseOrderItemRepo repo, PurchaseOrderRepo purchaseOrderRepo, ProductRepo productRepo) {
        this.repo = repo;
        this.purchaseOrderRepo = purchaseOrderRepo;
        this.productRepo = productRepo;
    }

    @Override
    public PurchaseOrderItem addPurchaseOrderItem(PurchaseOrderItem item) {
        if (item == null) {
            throw new IllegalArgumentException("PurchaseOrderItem cannot be null");
        }
        
        if (item.getPurchaseOrder() != null && item.getPurchaseOrder().getPurchaseOrderId() != null) {
            PurchaseOrder order = purchaseOrderRepo.findById(item.getPurchaseOrder().getPurchaseOrderId()).orElse(null);
            item.setPurchaseOrder(order);
        }
        
        if (item.getProduct() != null && item.getProduct().getProductId() != null) {
            Product product = productRepo.findById(item.getProduct().getProductId()).orElse(null);
            item.setProduct(product);
        }
        
        return repo.save(item);
    }

    @Override
    public List<PurchaseOrderItem> getPurchaseOrderItemsByOrderId(Long orderId) {
        if (orderId == null) {
            throw new IllegalArgumentException("Order ID cannot be null");
        }
        return repo.findByPurchaseOrderPurchaseOrderId(orderId);
    }
}
