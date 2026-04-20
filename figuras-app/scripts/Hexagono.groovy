import com.figuras.app.Figura

// Clase dinámica Hexágono
class Hexagono extends Figura {

    int lado = 0

    Long perimetro() {
        return lado * 6
    }

    Long area() {
        return (long)((3 * Math.sqrt(3) / 2) * lado * lado)
    }

    void setDefaultParams() {
        lado = 4
    }
}