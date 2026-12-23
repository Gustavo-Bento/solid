package a3_lsp.with;

class Retangulo implements FiguraGeometrica {

    private int largura;
    private int altura;

    public Retangulo(int largura, int altura) {
        this.largura = largura;
        this.altura = altura;
    }

    @Override
    public int calcularArea() {
        return this.largura * this.altura;
    }
}
