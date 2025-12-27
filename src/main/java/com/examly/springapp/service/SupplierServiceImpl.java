package com.examly.springapp.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.Supplier;
import com.examly.springapp.repository.SupplierRepo;

@Service
public class SupplierServiceImpl implements SupplierService {

    private final SupplierRepo repo;
    
    public SupplierServiceImpl(SupplierRepo repo) {
        this.repo = repo;
    }

    @Override
    public Supplier addSupplier(Supplier supplier) {
        if (supplier == null) {
            throw new IllegalArgumentException("Supplier cannot be null");
        }
        return repo.save(supplier);
    }

    @Override
    public List<Supplier> getAllSuppliers() {
        return repo.findAll();
    }

    @Override
    public Supplier getSupplierById(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("Supplier ID cannot be null");
        }
        return repo.findById(id).orElse(null);
    }

    @Override
    public Supplier updateSupplier(Long id, Supplier supplier) {
        if (id == null) {
            throw new IllegalArgumentException("Supplier ID cannot be null");
        }
        if (supplier == null) {
            throw new IllegalArgumentException("Supplier cannot be null");
        }
        Supplier existing = repo.findById(id).orElse(null);
        if (existing != null) {
            existing.setSupplierName(supplier.getSupplierName());
            existing.setContactNumber(supplier.getContactNumber());
            existing.setEmail(supplier.getEmail());
            existing.setAddress(supplier.getAddress());
            return repo.save(existing);
        }
        return null;
    }
}
