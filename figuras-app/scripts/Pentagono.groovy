import com.figuras.app.Figura;

// Clase dinámica creada en tiempo de ejecución
class Pentagono extends Figura {

    int lado = 0

    Long perimetro() {
        return lado * 5
    }

    Long area() {
        // Fórmula simple aproximada
        return (long)(1.72 * lado * lado)
    }

    void setDefaultParams() {
        lado = 3
    }
}