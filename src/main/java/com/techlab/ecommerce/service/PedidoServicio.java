package com.techlab.ecommerce.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.techlab.ecommerce.exeption.ProductoNoEncontradoExeption;
import com.techlab.ecommerce.model.Estado;
import com.techlab.ecommerce.model.LineaPedido;
import com.techlab.ecommerce.model.Pedido;
import com.techlab.ecommerce.repository.EstadoRepository;
import com.techlab.ecommerce.repository.PedidoRepository;

@Service
public class PedidoServicio {
    
    private final PedidoRepository repository;

    private final EstadoRepository estadoRepository;

    public PedidoServicio(PedidoRepository repository, EstadoRepository estadoRepository){
        this.repository = repository;
        this.estadoRepository = estadoRepository;
    }

    public List<Pedido> getListarTodos(){
        return repository.findAll();
    }

    public Pedido buscarPedido(int id){
        Pedido pedBuscado = repository.findById(id)
                        .orElseThrow(()-> new ProductoNoEncontradoExeption("El pedido solicitado no ha sido encontrado"));
        return pedBuscado;
    }

    public Pedido agregarUnProductoAPedido(int id, LineaPedido lineaPedido){
        Pedido ped = repository.findById(id)
                                .orElseThrow(()-> new ProductoNoEncontradoExeption("El pedido solicitado no ha sido encontrado"));
        ped.agregarAPedido(lineaPedido);
        return repository.save(ped);
        
    }

    public Pedido modificarPedido(int id, List<LineaPedido> lineaPedido){
        Pedido ped = repository.findById(id)
                                .orElseThrow(()-> new ProductoNoEncontradoExeption("El pedido solicitado no ha sido encontrado"));
        ped.modificarPedido(lineaPedido);
        return repository.save(ped);
        
    }

    // public Pedido crearPedido(List<LineaPedido> listaLineaPedido){
    //     Pedido pedidoNuevo = new Pedido();
    //     //Estado estado = new Estado(1, "pendiente");
    //     pedidoNuevo.estado.setId(1);
    //     pedidoNuevo.crearPedidoNuevo(listaLineaPedido);
    //     return repository.save(pedidoNuevo);
    // }

    public Pedido crearPedido(List<LineaPedido> listaLineaPedido) {
    Pedido pedidoNuevo = new Pedido();
    
    // 1. Instanciamos un objeto Estado limpio
    Estado estadoDb = estadoRepository.getReferenceById(1);;
    
    // 2. Le seteamos el ID usando tu nuevo método de la clase Estado
    //estadoAux.setId(1); 
    
    // 3. Le asignamos el objeto de estado completo al pedido
    pedidoNuevo.setEstado(estadoDb); 
    
    // 4. Cargamos la lista de líneas
    pedidoNuevo.crearPedidoNuevo(listaLineaPedido);
    
    // 5. Guardamos en la base de datos
    return repository.save(pedidoNuevo);
}

    public Pedido eliminarPedido(int id) {
        Pedido pedido = repository.findById(id)
                .orElseThrow(()-> new ProductoNoEncontradoExeption("El pedido solicitado no ha sido encontrado"));
        
        repository.delete(pedido);
        return pedido;
    }
}
