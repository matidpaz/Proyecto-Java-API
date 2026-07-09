package com.techlab.ecommerce.controller;

import com.techlab.ecommerce.model.LineaPedido;
import com.techlab.ecommerce.model.Pedido;
import com.techlab.ecommerce.service.PedidoServicio;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final PedidoServicio servicio;

    public PedidoController(PedidoServicio servicio){
        this.servicio = servicio;
    }

    @GetMapping
    public ResponseEntity<List<Pedido>> listarTodos() {
        List<Pedido> lista = servicio.getListarTodos();
        return ResponseEntity.ok(lista);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pedido> obteneProducto(@PathVariable int id){
        Pedido ped = servicio.buscarPedido(id);
        return ResponseEntity.ok(ped);            
    }

    @PostMapping("")
    public ResponseEntity<Pedido> crearPedido(@Valid @RequestBody List<LineaPedido> listLineaPedido) {
        Pedido nuevoPedido = servicio.crearPedido(listLineaPedido);
        return ResponseEntity.ok(nuevoPedido);
    }


    @PutMapping("/{id}")
    public ResponseEntity<Pedido> modificarPedido(@PathVariable int id, @Valid @RequestBody List<LineaPedido> listLineaPedido) {
        Pedido pedidoActualizado = servicio.modificarPedido(id, listLineaPedido);
        return ResponseEntity.ok(pedidoActualizado);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable int id) {
        servicio.eliminarPedido(id);
        return ResponseEntity.noContent().build();
    }
}