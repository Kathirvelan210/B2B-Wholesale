package com.examly.springapp.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.CustomerReturn;
import com.examly.springapp.model.Product;
import com.examly.springapp.repository.CustomerReturnRepo;
import com.examly.springapp.repository.ProductRepo;

@Service
public class CustomerReturnServiceImpl implements CustomerReturnService {

    private final CustomerReturnRepo repo;
    private final ProductRepo productRepo;
    
    public CustomerReturnServiceImpl(CustomerReturnRepo repo, ProductRepo productRepo) {
        this.repo = repo;
        this.productRepo = productRepo;
    }

    @Override
    public CustomerReturn addCustomerReturn(CustomerReturn customerReturn) {
        if (customerReturn == null) {
            throw new IllegalArgumentException("CustomerReturn cannot be null");
        }
        
        if (customerReturn.getProduct() != null && customerReturn.getProduct().getProductId() != null) {
            Product product = productRepo.findById(customerReturn.getProduct().getProductId()).orElse(null);
            customerReturn.setProduct(product);
        }
        
        return repo.save(customerReturn);
    }

    @Override
    public List<CustomerReturn> getAllCustomerReturns() {
        return repo.findAll();
    }

    @Override
    public CustomerReturn getCustomerReturnById(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("CustomerReturn ID cannot be null");
        }
        return repo.findById(id).orElse(null);
    }
}
