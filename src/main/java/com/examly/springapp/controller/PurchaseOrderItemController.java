package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import org.springframework.http.*;
import com.examly.springapp.model.PurchaseOrderItem;
import com.examly.springapp.service.PurchaseOrderItemService;

@RestController
@RequestMapping("/api/purchase-order-items")
public class PurchaseOrderItemController {
    
    private final PurchaseOrderItemService service;
    
    public PurchaseOrderItemController(PurchaseOrderItemService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<PurchaseOrderItem> add(@RequestBody PurchaseOrderItem item) {
        if (item == null) {
            return ResponseEntity.badRequest().build();
        }
        return new ResponseEntity<>(service.addPurchaseOrderItem(item), HttpStatus.CREATED);
    }

    @GetMapping("/order/{orderId}")
    public ResponseEntity<List<PurchaseOrderItem>> getByOrderId(@PathVariable Long orderId) {
        List<PurchaseOrderItem> items = service.getPurchaseOrderItemsByOrderId(orderId);
        if (items.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(items);
    }
}
