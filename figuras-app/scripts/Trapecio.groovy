import com.figuras.app.Figura

// Clase dinámica Trapecio
class Trapecio extends Figura {

    int baseMayor = 0
    int baseMenor = 0
    int altura = 0
    int lado1 = 0
    int lado2 = 0

    Long perimetro() {
        return baseMayor + baseMenor + lado1 + lado2
    }

    Long area() {
        return (long)((baseMayor + baseMenor) * altura / 2)
    }

    void setDefaultParams() {
        baseMayor = 8
        baseMenor = 5
        altura = 4
        lado1 = 3
        lado2 = 3
    }
}