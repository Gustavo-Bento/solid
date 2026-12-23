package a1_srp.without;

public class Funcionario {

    public void cadastrar(){
        System.out.println("Funcionario cadastrado com sucesso!");
    }

    public double calcularSalario(double salario){
        return salario * 1.10;
    }

    public void salvarBanco(){
        System.out.println("Salvando funcionário no banco...");
    }
}

