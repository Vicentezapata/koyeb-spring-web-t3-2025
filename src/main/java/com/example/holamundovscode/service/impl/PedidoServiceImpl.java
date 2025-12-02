package com.example.holamundovscode.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.holamundovscode.service.PedidoService;
import com.example.holamundovscode.entity.Pedido;
import com.example.holamundovscode.dao.IPedidosDao;
import java.util.List;

import jakarta.transaction.Transactional;

@Service
public class PedidoServiceImpl implements PedidoService {
    @Autowired
    private IPedidosDao pedidosDao;

    @Transactional
    public Pedido save(Pedido pedido) {
        return pedidosDao.save(pedido);
    }

    @Transactional
    public void delete(Long id) {
        pedidosDao.deleteById(id);
    }

    @Transactional
    public Pedido findOne(Long id) {
        return pedidosDao.findById(id).orElse(null);
    }   

    @Transactional
    public List<Pedido> findAll() {
        return (List<Pedido>) pedidosDao.findAll();
    }
    
}
