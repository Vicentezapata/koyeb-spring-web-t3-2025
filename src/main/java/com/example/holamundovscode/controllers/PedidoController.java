package com.example.holamundovscode.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.holamundovscode.entity.Pedido;
import com.example.holamundovscode.service.UsuarioService;
import com.example.holamundovscode.service.impl.PedidoServiceImpl;
import com.example.holamundovscode.service.impl.UsuarioServiceImpl;

import org.springframework.ui.Model;

@Controller
@RequestMapping("/pedidos")
public class PedidoController {
    //INYECCION DE DEPENDENCIAS Y METODOS PARA GESTIONAR PEDIDOS
    @Autowired
    private PedidoServiceImpl pedidoService;
    @Autowired
    private UsuarioServiceImpl usuarioService;

    @GetMapping("/listar")
    public String listar(Model model){
        List<Pedido> pedidos = pedidoService.findAll();
        model.addAttribute("pedidos", pedidos);
        return "pedido/list";
    }

    @GetMapping("/crear")
    public String crear(Model model){
        model.addAttribute("pedido", new Pedido());
        model.addAttribute("usuarios", usuarioService.findAll());
        return "pedido/create";
    }   

    @PostMapping("/save")
    public String save(@ModelAttribute Pedido pedido){
        pedidoService.save(pedido);
        return "redirect:/pedidos/listar";
    }
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id){
        pedidoService.delete(id);
        return "redirect:/pedidos/listar";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model){
        Pedido pedido = pedidoService.findOne(id);
        model.addAttribute("pedido", pedido);
        model.addAttribute("usuarios", usuarioService.findAll());
        return "pedido/create";
    }


    //GENERA UN METODO PARA MOSTRAR EN JSON LOS PEDIDOS
    @GetMapping("/json")
    @ResponseBody
    public List<Pedido> listarJson(){
        return pedidoService.findAll();
    }


    
}
