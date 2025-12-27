package com.examly.springapp.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.PurchaseOrder;
import com.examly.springapp.repository.PurchaseOrderRepo;

@Service
public class PurchaseOrderServiceImpl implements PurchaseOrderService {

    private final PurchaseOrderRepo repo;
    
    public PurchaseOrderServiceImpl(PurchaseOrderRepo repo) {
        this.repo = repo;
    }

    @Override
    public PurchaseOrder addPurchaseOrder(PurchaseOrder purchaseOrder) {
        if (purchaseOrder == null) {
            throw new IllegalArgumentException("PurchaseOrder cannot be null");
        }
        return repo.save(purchaseOrder);
    }

    @Override
    public List<PurchaseOrder> getAllPurchaseOrders() {
        return repo.findAll();
    }

    @Override
    public PurchaseOrder getPurchaseOrderById(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("PurchaseOrder ID cannot be null");
        }
        return repo.findById(id).orElse(null);
    }

    @Override
    public PurchaseOrder updatePurchaseOrder(Long id, PurchaseOrder purchaseOrder) {
        if (id == null) {
            throw new IllegalArgumentException("PurchaseOrder ID cannot be null");
        }
        if (purchaseOrder == null) {
            throw new IllegalArgumentException("PurchaseOrder cannot be null");
        }
        PurchaseOrder existing = repo.findById(id).orElse(null);
        if (existing != null) {
            existing.setOrderNumber(purchaseOrder.getOrderNumber());
            existing.setOrderDate(purchaseOrder.getOrderDate());
            existing.setStatus(purchaseOrder.getStatus());
            existing.setSupplier(purchaseOrder.getSupplier());
            return repo.save(existing);
        }
        return null;
    }
}
