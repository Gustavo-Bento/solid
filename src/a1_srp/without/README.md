# Princípio da Responsabilidade Única (SRP) em Java

## 1. Exemplo sem aplicação do SRP

O **Single Responsibility Principle (SRP)**, ou **Princípio da Responsabilidade Única**, estabelece que uma classe deve ter apenas um motivo para mudar.

Imagine um sistema de cadastro de funcionários em que a classe `Funcionario` concentra três responsabilidades:

- Cadastrar funcionários.
- Calcular salários.
- Salvar dados no banco de dados.

### Código Java

```java
class Funcionario {

    public void cadastrar() {
        System.out.println("Funcionário cadastrado.");
    }

    public double calcularSalario(double salario) {
        return salario * 1.10;
    }

    public void salvarBanco() {
        System.out.println("Salvando funcionário no banco...");
    }
}

public class Main {
    public static void main(String[] args) {

        Funcionario funcionario = new Funcionario();

        funcionario.cadastrar();

        double salario = funcionario.calcularSalario(3000);

        System.out.println("Salário: " + salario);

        funcionario.salvarBanco();
    }
}
```

> **Observação:** este exemplo é didático. Os métodos `cadastrar()` e `salvarBanco()` apenas exibem mensagens; não há cadastro nem persistência reais.

### Saída esperada

```text
Funcionário cadastrado.
Salário: 3300.0
Salvando funcionário no banco...
```

## 2. Onde está o problema?

A classe `Funcionario` reúne três responsabilidades distintas:

1. **Cadastro:** gerenciar a operação de cadastro do funcionário.
2. **Cálculo salarial:** aplicar a regra de reajuste de 10% ao salário informado.
3. **Persistência:** cuidar da operação de gravação dos dados.

Isso cria diferentes motivos para modificar a mesma classe. Por exemplo:

- Se a política salarial mudar, será necessário alterar `calcularSalario()`.
- Se a tecnologia ou a estratégia de persistência mudar, será necessário alterar `salvarBanco()`.
- Se as regras do cadastro mudarem, será necessário alterar `cadastrar()`.

### Por que isso viola o SRP?

O SRP recomenda separar responsabilidades que mudam por motivos diferentes. No exemplo, a classe `Funcionario` concentra regras de cadastro, cálculo e persistência, contrariando esse princípio.

## 3. Impactos dessa violação

- **Maior acoplamento:** alterações em uma área podem afetar uma classe utilizada por outras áreas.
- **Manutenção mais difícil:** a classe precisa ser revisada por motivos distintos.
- **Testes menos isolados:** comportamentos diferentes ficam concentrados no mesmo componente.
- **Menor clareza:** a classe deixa de ter um propósito bem delimitado.

## 4. Como melhorar?

Uma organização mais alinhada ao SRP seria separar as responsabilidades em componentes específicos:

- `Funcionario`: representa os dados do funcionário.
- `CadastroFuncionarioService`: coordena as regras de cadastro.
- `CalculadoraSalario`: calcula o salário conforme a política vigente.
- `FuncionarioRepository`: cuida da persistência dos dados.

Assim, uma mudança na regra salarial, por exemplo, tende a ficar restrita à calculadora, sem exigir alterações na lógica de persistência.

## 5. Conclusão

**Uma classe deve ter apenas um motivo para mudar.** Separar responsabilidades torna o código mais organizado, facilita testes e manutenção e reduz o impacto das mudanças.
