package com.techlab.ecommerce.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

@Entity
@Table(name = "producto")
public class Producto{
    //private static int countId = 0;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @NotBlank
    @Column(name = "nombre", nullable = false, length = 50)
    private String nombre;

    @Positive
    @Column(name = "precio", nullable = false)
    private double precio;

    @PositiveOrZero
    @Column(name = "stock", nullable = false)
    private int stock;

    @ManyToOne
    @JoinColumn(name = "categoria_id")
    private Categoria categoria;
    //private boolean activo = true;

    public Producto(){}

    public Producto(String nombre, double precio, int stock, Categoria categoria){
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.categoria = categoria;
    }

    //Seteo de nombre
    public void setNombre(String nombre){
            this.nombre = nombre;
    }
    //Get de nombre
    public String getNombre(){
        return this.nombre;
    }
    //Seteo de precio
    public void setPrecio(double precio){
        if(precio > 0){
            this.precio = precio;
        }
        else{
            throw new IllegalArgumentException("El precio no puede ser igual o menor a 0");
        }
    }
    //Get de precio
    public double getPrecio(){
        return this.precio;
    }
    //Seteo de stock
    public void setStock(int stock){
        if(stock >= 0){
            this.stock = stock;
        }
        else{
            throw new IllegalArgumentException("El stock no puede ser igual o menor a 0");
        }
    }
    //Get de stock
    public int getStock(){
        return this.stock;
    }

    public void setCategoria(Categoria categoria){
        this.categoria = categoria;
    }

    public Categoria getCategoria(){return categoria;}



    public void descontarStock(int descuento){
        if(this.stock >= descuento){
            this.stock = this.stock - descuento;
        }
    }
    
    public void recontarStock(int agregado){
        this.stock += agregado;
    }

    public int getId(){
        return this.id;
    }
    // public boolean getActivo(){
    //     return this.activo;
    // }
    
    public Producto(String nombre, double precio, int stock){
        //this.id = ++countId;
        setNombre(nombre);
        setPrecio(precio);
        setStock(stock);
    } 
    public void eliminarLogicamente(){
        //this.activo = false;
    }

    public void volverAActivar(){
        //this.activo = true;
    }

    

    @Override
    public String toString(){
        String nombreCat = (categoria != null) ? categoria.getNombre() : "sin categoria";
        return "ID: " + id + " | " + nombre + " | $" + precio + " | Stock: " + stock + " | Categoria: " + nombreCat;
    }

} 