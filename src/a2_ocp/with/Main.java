package a2_ocp.with;

public class Main {

    public static void main(String[] args) {

        CalculadoraDesconto calculadora = new CalculadoraDesconto();

        System.out.printf("Desconto comum: R$ %.2f\n",calculadora.calcular(new DescontoComum(), 1000));

        System.out.printf("Desconto VIP: R$ %.2f\n",calculadora.calcular(new DescontoVIP(), 1000));

        System.out.printf("Desconto Premium: R$ %.2f\n",calculadora.calcular(new DescontoPremium(), 1000));
    }
}
