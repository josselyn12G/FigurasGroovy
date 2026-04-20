package com.figuras.app;

// Clase abstracta base
// Define el comportamiento común que deben cumplir todas las figuras
public abstract class Figura {

    // Constructor vacío (necesario para reflexión)
    public Figura() {}

    // Método abstracto para calcular el perímetro
    public abstract Long perimetro();

    // Método abstracto para calcular el área
    public abstract Long area();

    // Método abstracto para asignar valores por defecto
    // Se usa cuando se crean objetos dinámicamente
    public abstract void setDefaultParams();
}