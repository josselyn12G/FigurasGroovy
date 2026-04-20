import com.figuras.app.Figura

// Clase dinámica Rombo
class Rombo extends Figura {

    int diagonalMayor = 0
    int diagonalMenor = 0

    Long perimetro() {
        // Aproximación (lado calculado)
        double lado = Math.sqrt(Math.pow(diagonalMayor/2,2) + Math.pow(diagonalMenor/2,2))
        return (long)(lado * 4)
    }

    Long area() {
        return (diagonalMayor * diagonalMenor) / 2
    }

    void setDefaultParams() {
        diagonalMayor = 6
        diagonalMenor = 4
    }
}