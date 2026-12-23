package a3_lsp.with;

public class Main {

    public static void main(String[] args) {

        FiguraGeometrica retangulo = new Retangulo(5, 10);

        FiguraGeometrica quadrado = new Quadrado(5);

        System.out.println("Área do retângulo: " + retangulo.calcularArea());

        System.out.println("Área do quadrado: " + quadrado.calcularArea());
    }
}
