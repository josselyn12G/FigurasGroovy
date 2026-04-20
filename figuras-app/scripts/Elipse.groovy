import com.figuras.app.Figura

// Clase dinámica Elipse
class Elipse extends Figura {

    int a = 0 // eje mayor
    int b = 0 // eje menor

    Long perimetro() {
        // Aproximación de Ramanujan
        double p = Math.PI * (3*(a+b) - Math.sqrt((3*a+b)*(a+3*b)))
        return (long)p
    }

    Long area() {
        return (long)(Math.PI * a * b)
    }

    void setDefaultParams() {
        a = 5
        b = 3
    }
}