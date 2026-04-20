package com.figuras.app;

// Clase que representa un Cuadrado
// Aplica HERENCIA (extiende de Figura)
public class Cuadrado extends Figura {

    // Atributo propio
    private int lado = 0;

    // Calcula el perímetro del cuadrado
    @Override
    public Long perimetro() {
        return Long.valueOf(lado * 4);
    }

    // Calcula el área del cuadrado
    @Override
    public Long area() {
        return Long.valueOf(lado * lado);
    }

    // Asigna valores por defecto
    @Override
    public void setDefaultParams() {
        lado = 4;
    }
}