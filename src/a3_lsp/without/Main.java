package a3_lsp.without;

public class Main {

    public static void main(String[] args) {

        Retangulo figura = new Quadrado();

        figura.setLargura(5);
        figura.setAltura(10);

        System.out.println("Area: " + figura.calcularArea());
    }
}
