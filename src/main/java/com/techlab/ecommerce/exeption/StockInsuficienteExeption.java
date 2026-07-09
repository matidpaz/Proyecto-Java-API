package com.techlab.ecommerce.exeption;

public class StockInsuficienteExeption extends RuntimeException{
    public StockInsuficienteExeption(String mensaje){
        super(mensaje);
    }
}
