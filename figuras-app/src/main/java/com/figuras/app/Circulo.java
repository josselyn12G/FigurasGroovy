package com.figuras.app;

// Clase que representa un Círculo
// Aplica HERENCIA
public class Circulo extends Figura {

    // Atributo propio
    private int radio = 0;

    // Calcula el perímetro (2 * π * r)
    @Override
    public Long perimetro() {
        return Long.valueOf((long)(2 * Math.PI * radio));
    }

    // Calcula el área (π * r²)
    @Override
    public Long area() {
        return Long.valueOf((long)(Math.PI * radio * radio));
    }

    // Valores por defecto
    @Override
    public void setDefaultParams() {
        radio = 5;
    }
}