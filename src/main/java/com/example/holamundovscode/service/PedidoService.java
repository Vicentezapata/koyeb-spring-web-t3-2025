package com.example.holamundovscode.service;
import java.util.List;

import com.example.holamundovscode.entity.Pedido;

public interface PedidoService {
    public List<Pedido> findAll();

    public Pedido findOne(Long id);

    public void delete(Long id);

    public Pedido save(Pedido pedido);
    
}
