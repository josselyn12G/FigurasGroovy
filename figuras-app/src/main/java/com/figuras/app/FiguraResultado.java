package com.figuras.app;

public class FiguraResultado {
    private String tipo;
    private String figura;
    private Long perimetro;
    private Long area;

    public FiguraResultado(String tipo, String figura, Long perimetro, Long area) {
        this.tipo = tipo;
        this.figura = figura;
        this.perimetro = perimetro;
        this.area = area;
    }

    public String getTipo() {
        return tipo;
    }

    public String getFigura() {
        return figura;
    }

    public Long getPerimetro() {
        return perimetro;
    }

    public Long getArea() {
        return area;
    }
}
