# Aplicando o Princípio da Responsabilidade Única (SRP) em Java

## Visão geral

O **Single Responsibility Principle (SRP)**, ou **Princípio da Responsabilidade Única**, é um dos princípios SOLID. Ele orienta que uma classe tenha **apenas um motivo para mudar**, mantendo responsabilidades diferentes em componentes separados.

Neste exemplo, um sistema de funcionários é organizado em três classes: uma para representar os dados, outra para calcular o salário e outra para cuidar da persistência.

## 1. Responsabilidades das classes

| Classe | Responsabilidade |
| --- | --- |
| `Funcionario` | Representar os dados do funcionário: nome e salário. |
| `CalculadoraSalario` | Aplicar a regra de cálculo salarial. |
| `FuncionarioRepository` | Encapsular a operação de persistência. |

## 2. Exemplo em Java

```java
class Funcionario {

    private String nome;
    private double salario;

    public Funcionario(String nome, double salario) {
        this.nome = nome;
        this.salario = salario;
    }

    public String getNome() {
        return nome;
    }

    public double getSalario() {
        return salario;
    }
}

class CalculadoraSalario {

    public double calcular(Funcionario funcionario) {
        return funcionario.getSalario() * 1.10;
    }
}

class FuncionarioRepository {

    public void salvar(Funcionario funcionario) {
        System.out.println("Salvando "
                + funcionario.getNome() + " no banco...");
    }
}

public class Main {
    public static void main(String[] args) {

        Funcionario funcionario =
                new Funcionario("Carlos", 3000);

        CalculadoraSalario calculadora =
                new CalculadoraSalario();

        FuncionarioRepository repositorio =
                new FuncionarioRepository();

        double salario = calculadora.calcular(funcionario);

        System.out.println("Salário: " + salario);

        repositorio.salvar(funcionario);
    }
}
```

> **Nota:** o método `salvar()` apenas simula a persistência exibindo uma mensagem no console. Nenhum banco de dados é acessado neste exemplo.

## 3. Resultado esperado

```text
Salário: 3300.0
Salvando Carlos no banco...
```

O cálculo aplica um acréscimo de **10%** sobre o salário-base de `3000`, resultando em `3300.0`.

## 4. Por que o SRP é respeitado?

Cada classe concentra uma responsabilidade específica:

1. **`Funcionario`** guarda os dados do funcionário e disponibiliza métodos para consultá-los.
2. **`CalculadoraSalario`** implementa a regra de cálculo, sem precisar salvar dados.
3. **`FuncionarioRepository`** é responsável pela operação de armazenamento, sem calcular salários.

Assim, diferentes motivos para alteração ficam separados:

- **Mudança na regra salarial:** alterar `CalculadoraSalario`.
- **Mudança no mecanismo de persistência:** alterar `FuncionarioRepository`.
- **Mudança na estrutura dos dados do funcionário:** avaliar alterações em `Funcionario`.

## 5. Benefícios dessa organização

- **Manutenção:** mudanças ficam mais localizadas.
- **Testabilidade:** é possível testar o cálculo salarial sem envolver persistência.
- **Legibilidade:** o propósito de cada classe fica explícito.
- **Evolução:** novas implementações de persistência ou regras salariais podem ser desenvolvidas de forma mais isolada.

## Conclusão

Ao separar a representação dos dados, o cálculo do salário e a persistência, o exemplo demonstra como aplicar o **SRP**. O objetivo não é apenas criar mais classes, mas estabelecer limites claros entre responsabilidades que podem mudar por motivos diferentes.
