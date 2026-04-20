package com.prueba.service;

public class CarritoService {

    // MÉTODO 1 (básico)
    public double calcularTotal(double precio, int cantidad) {
        double total = 0;
        //Validaciones de cantidad y precio no es 0 o negativo
        if(cantidad <= 0){
            throw new IllegalArgumentException("Debe ser mayor a 0");
        }
        if(precio < 0){
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }

        if (cantidad > 0) {
            total = precio * cantidad;
        }

        

        return total;
    }

    // MÉTODO 2 (más complejo)
    public double calcularTotalConDescuento(double precio, int cantidad, double descuento) {
        double total = precio * cantidad;
        //Validación de descuento negativo
        if(descuento < 0 ){
            throw new IllegalArgumentException("El descuento negativo no es válido");
        }

        if (descuento > 0) {
            total = total - (total * descuento);
        }

        return total;
    }
}