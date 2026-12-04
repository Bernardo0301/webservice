package com.educandoweb.webservice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.educandoweb.webservice.model.Category;
import com.educandoweb.webservice.service.CategoryService;


@RestController 
@RequestMapping(value = "/categories")
public class CategoryController {

    //endpoint para usuários

    @Autowired
    private CategoryService service;


    @GetMapping 
    public ResponseEntity<List<Category>> findAll(){ //container de resposta http
        List<Category> list = service.findAll();
        return ResponseEntity.ok().body(list); //ok -> sucesso  200 | body -> insere o conteudo dentro do body http
    }

    @GetMapping(value = "/{id}" )
    public ResponseEntity<Category> findById(@PathVariable Long id) {
        Category obj = service.findById(id);
        return ResponseEntity.ok().body(obj);
    }
    
}
