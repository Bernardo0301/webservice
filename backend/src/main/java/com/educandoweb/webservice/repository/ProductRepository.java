package com.educandoweb.webservice.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.educandoweb.webservice.model.Product;


//@Repository -> Não necessário pois UserRepository já está herdando de JpaRepository
//que ja está registrado no spring
public interface ProductRepository extends JpaRepository<Product, Long>{

}
