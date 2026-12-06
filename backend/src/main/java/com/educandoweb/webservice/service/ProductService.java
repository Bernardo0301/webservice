package com.educandoweb.webservice.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;


import com.educandoweb.webservice.repository.ProductRepository;
import java.util.List;
import java.util.Optional;

import com.educandoweb.webservice.model.Product;

//@Component registra classe como componente spring -> injeção automatica do autowired
@Service 
public class ProductService {

    @Autowired 
    private  ProductRepository repository;

    public List<Product> findAll(){
        return repository.findAll();
    }

    public Product findById(Long id){
        Optional <Product> obj = repository.findById(id);
        return obj.get();
    }

    public Page<Product> findAllPaged(Pageable pageable) {
    return repository.findAll(pageable);
}
}
