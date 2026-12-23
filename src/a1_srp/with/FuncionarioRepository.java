package a1_srp.with;

public class FuncionarioRepository {

    public void salvar(Funcionario funcionario){
        System.out.println("Salvando funcionario"
                + funcionario.getNome() + " no banco...");
    }
}
