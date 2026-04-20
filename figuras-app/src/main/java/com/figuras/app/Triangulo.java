package com.figuras.app;

// Clase que representa un Triángulo
// Aplica HERENCIA
public class Triangulo extends Figura {

    // Atributos: lados del triángulo
    private int lado1 = 0;
    private int lado2 = 0;
    private int lado3 = 0;

    // Calcula el perímetro (suma de lados)
    @Override
    public Long perimetro() {
        return Long.valueOf(lado1 + lado2 + lado3);
    }

    // Calcula el área usando fórmula de Herón
    @Override
    public Long area() {
        double s = (lado1 + lado2 + lado3) / 2.0;
        double area = Math.sqrt(s * (s - lado1) * (s - lado2) * (s - lado3));
        return (long) area;
    }

    // Valores por defecto
    @Override
    public void setDefaultParams() {
        lado1 = 3;
        lado2 = 4;
        lado3 = 5;
    }
}