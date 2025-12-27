package com.examly.springapp.controller;

import java.util.List;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.CustomerReturn;
import com.examly.springapp.service.CustomerReturnService;

@RestController
@RequestMapping("/api/customer-returns")
public class CustomerReturnController {
    
    private final CustomerReturnService service;
    
    public CustomerReturnController(CustomerReturnService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<CustomerReturn> add(@RequestBody CustomerReturn customerReturn) {
        if (customerReturn == null) {
            return ResponseEntity.badRequest().build();
        }
        return new ResponseEntity<>(service.addCustomerReturn(customerReturn), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<CustomerReturn>> getAll() {
        List<CustomerReturn> returns = service.getAllCustomerReturns();
        if (returns.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(returns);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CustomerReturn> getById(@PathVariable Long id) {
        CustomerReturn customerReturn = service.getCustomerReturnById(id);
        if (customerReturn == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(customerReturn);
    }
}
