package com.example.holamundovscode.dao;

import org.springframework.data.repository.CrudRepository;
import com.example.holamundovscode.entity.Pedido;

public interface IPedidosDao extends CrudRepository<Pedido, Long> {

    
}