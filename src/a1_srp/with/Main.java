package a1_srp.with;

public class Main {

    public static void main(String[] args) {

        Funcionario funcionario = new Funcionario("Carlos", 3000);

        CalculadoraSalario calculadora = new CalculadoraSalario();

        FuncionarioRepository repositorio = new FuncionarioRepository();

        double salario = calculadora.calcular(funcionario);

        System.out.printf("Salário: R$ .2f\n" + salario);

        repositorio.salvar(funcionario);
    }
}
