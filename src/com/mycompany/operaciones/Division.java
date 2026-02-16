package com.mycompany.operaciones;

public class Division extends Operacion {
      public Division(double a, double b) {
        super(a, b);
    }

    @Override
    public double calcular() {
        if (b == 0) {
            throw new ArithmeticException("División por cero");
        }
        return a / b;
    }
    
    @Override
    public String nombre() {
        return "División";
    }
}
