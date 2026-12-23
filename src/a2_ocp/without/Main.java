package a2_ocp.without;

public class Main {

    public static void main(String[] args) {

        CalculadorDesconto calculadora = new CalculadorDesconto();

        System.out.println("Desconto comum; "
                + calculadora.calcular("COMUM", 1000.0));

        System.out.println("Desconto VIP; "
                + calculadora.calcular("VIP", 1000.0));
    }
}
