package com.techlab.ecommerce.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;



@Entity
@Table(name = "pedidos")
public class Pedido{
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    @JoinColumn(name = "estado_id")
    public Estado estado;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "pedido_id")
    private List<LineaPedido> lista = new java.util.ArrayList<>();
    


    public void estadoConfirmado(){
        if ("pendiente".equals(this.estado.getEstado())) {
            this.estado = new Estado(2, "confirmado");
        }
    }

    public void estadoDespachado(){
        if ("confirmado".equals(this.estado.getEstado())) {
            this.estado = new Estado(3, "despachado");
        }
    }

    public void estadoEntregado(){
        if ("despachado".equals(this.estado.getEstado())) {
            this.estado = new Estado(4, "entregado");
        }
    }

    public void estadoCancelado(){

        if ("pendiente".equals(this.estado.getEstado())) {
            this.estado = new Estado(5, "cancelado");
        }
    }

    public void agregarAPedido(LineaPedido lineapedido){
        lista.add(lineapedido);
    }

    public Pedido crearPedidoNuevo(List<LineaPedido> listaLineaPedido){ 
        this.lista.addAll(listaLineaPedido);
        return this;
    }

    public Pedido(){
    }

    public Pedido modificarPedido(List<LineaPedido> nuevasLineasPedido) {
        this.lista.clear(); 
    
        if (nuevasLineasPedido != null) {
        this.lista.addAll(nuevasLineasPedido);
        }
        return this;
    }

    public Pedido agregarUnaLinea(LineaPedido lineaPedido) {
    if (lineaPedido != null) {
        this.lista.add(lineaPedido);
    }
    return this;
}

    public Pedido(LineaPedido lineaPedido){
        this.estado = new Estado(1, "pendiente");
    }

    public int getId(){
        return this.id;
    }
    public Estado getEstado(){
        return this.estado;
    }

    public void setEstado(Estado estado){
        this.estado = estado;
    }

    public List<LineaPedido> getListaProductos(){
        return this.lista;
    }    

    public void setLista(List<LineaPedido> lineaPedido){
        this.lista = lineaPedido;
    }

    public void setIdEstado(int id){
        this.estado.setId(id);
    }
}