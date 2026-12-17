package com.educandoweb.webservice.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.educandoweb.webservice.exception.ConflictException;
import com.educandoweb.webservice.exception.NotFoundException;


import com.educandoweb.webservice.repository.UserRepository;

import jakarta.persistence.EntityNotFoundException;

import java.util.List;
import java.util.Optional;

import com.educandoweb.webservice.model.User;

//@Component registra classe como componente spring -> injeção automatica do autowired
@Service 
public class UserService {

    @Autowired 
    private  UserRepository repository;

    public List<User> findAll(){
        return repository.findAll();
    }

    public User findById(Long id){
        Optional <User> obj = repository.findById(id);
        return obj.orElseThrow(() -> new NotFoundException("Usuário não encontrado. Id: " + id));
    }

    public Page<User> findAllPaged(Pageable pageable) {
    return repository.findAll(pageable);
    }

    //CRUD de Usuarios
    public User insert(User obj){
        return repository.save(obj);
    }
    
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new NotFoundException("Usuário não encontrado. Id: " + id);
        }
        try {
            repository.deleteById(id);
        } catch (DataIntegrityViolationException e) {
            throw new ConflictException("Não é possível excluir o usuário, pois ele possui pedidos vinculados.");
        }
    }

    public User update(Long id, User obj) {
        try {
            User entity = repository.getReferenceById(id);
            updateData(entity, obj);
            return repository.save(entity);
        } catch (EntityNotFoundException e) {
            throw new NotFoundException("Usuário não encontrado. Id: " + id);
        }
    }

    private void  updateData(User entity, User obj){
        entity.setName(obj.getName());
        entity.setEmail(obj.getEmail());
        entity.setPhone(obj.getPhone());
    }
}
