package a1_srp.without;

public class Main {
    static void main(String[] args) {

        Funcionario funcionario = new Funcionario();

        funcionario.cadastrar();

        double salario = funcionario.calcularSalario(3000);

        System.out.printf("Salário: R$ %.2f\n", salario);

        funcionario.salvarBanco();
    }
}
