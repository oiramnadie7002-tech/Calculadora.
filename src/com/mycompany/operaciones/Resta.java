package com.mycompany.operaciones;

public class Resta extends Operacion {
     public Resta(double a, double b) {
        super(a, b);
    }

    @Override
    public double calcular() {
        return a - b;
    }
    
    @Override
    public String nombre() {
        return "Resta";
    }
}
