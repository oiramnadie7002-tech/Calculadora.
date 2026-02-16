package com.mycompany.core;
import com.mycompany.operaciones.*;
import com.mycompany.util.Consola;

public class Calculadora {
    public void iniciar() {
        double a = Consola.leerDouble("Ingrese el primer numero: ");
        double b = Consola.leerDouble("Ingrese el segundo numero: ");

        Operacion ops = seleccionarOperacion(a, b);
        if (ops != null) {
            System.out.println("\nOperacion: " + ops.nombre());
            System.out.println("Resultado: " + ops.calcular());
        }
    }
    
    private Operacion seleccionarOperacion(double a, double b) {
        System.out.println("\n1) suma");
        System.out.println("2) resta");
        System.out.println("3) multiplicacion");
        System.out.println("4) division");

        int opcion = Consola.leerInt("Opcion: ");
        switch (opcion) {
            case 1: return new Suma(a, b);
            case 2: return new Resta(a, b);
            case 3: return new Multiplicacion(a, b);
            case 4: return new Division(a, b);
            default:
                System.out.println("Opcion invalida");
                return null;
        }
    }
}
