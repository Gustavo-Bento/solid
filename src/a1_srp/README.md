# Princípio SRP --- Single Responsibility Principle

> **Uma classe deve possuir apenas um motivo para mudar.**

Este projeto apresenta duas versões simples de um sistema de cadastro de
funcionários em Java: - **Sem SRP:** uma única classe concentra
responsabilidades diferentes. - **Com SRP:** as responsabilidades são
separadas em classes específicas.

O objetivo é demonstrar como o SRP, primeiro princípio do SOLID,
contribui para um código mais organizado, coeso, testável e fácil de
manter.

------------------------------------------------------------------------

## 1. O que é SRP?

O **Single Responsibility Principle (Princípio da Responsabilidade
Única)** estabelece que uma classe deve ter uma única responsabilidade,
isto é, um único motivo para sofrer alterações.

Isso não significa que a classe deva possuir apenas um método. Ela pode
ter vários métodos, desde que estejam relacionados à mesma
responsabilidade.

### Objetivos

-   Reduzir o acoplamento entre responsabilidades diferentes.
-   Aumentar a coesão das classes.
-   Facilitar manutenção e evolução do sistema.
-   Tornar testes e identificação de defeitos mais simples.
-   Diminuir o risco de uma alteração afetar funcionalidades não
    relacionadas.

------------------------------------------------------------------------

## 2. Cenário sem SRP

Neste exemplo, a classe `Funcionario` concentra três responsabilidades:

1.  Representar os dados do funcionário.
2.  Calcular o salário.
3.  Salvar os dados no banco de dados.

### Diagrama de classes --- sem SRP

``` mermaid
classDiagram
    class Funcionario {
        -String nome
        -double salario
        +cadastrar() void
        +calcularSalario(double salario) double
        +salvarBanco() void
    }

    note for Funcionario "Concentra cadastro, cálculo salarial e persistência"
```

### Código Java

``` java
// A classe possui mais de uma responsabilidade.
class Funcionario {

    // Responsabilidade 1: representar/cadastrar o funcionário.
    public void cadastrar() {
        System.out.println("Funcionário cadastrado.");
    }

    // Responsabilidade 2: calcular o salário.
    public double calcularSalario(double salario) {
        return salario * 1.10;
    }

    // Responsabilidade 3: persistir os dados.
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

### Saída esperada

``` text
Funcionário cadastrado.
Salário: 3300.0
Salvando funcionário no banco...
```

### Problemas identificados

-   Uma mudança na regra de cálculo salarial exige alterar
    `Funcionario`.
-   Uma mudança na tecnologia de banco de dados também exige alterar
    `Funcionario`.
-   A classe acumula motivos de mudança que pertencem a áreas diferentes
    do sistema.
-   A manutenção e os testes podem se tornar mais difíceis.

**Conclusão:** a classe possui múltiplas responsabilidades e, portanto,
não respeita o SRP.

------------------------------------------------------------------------

## 3. Cenário com SRP

Para aplicar o princípio, as responsabilidades são divididas:

  Classe                    Responsabilidade
  ------------------------- --------------------------------------
  `Funcionario`             Representar os dados do funcionário.
  `CalculadoraSalario`      Calcular o salário.
  `FuncionarioRepository`   Salvar os dados do funcionário.
  `Main`                    Demonstrar a utilização das classes.

### Diagrama de classes --- com SRP

``` mermaid
classDiagram
    class Funcionario {
        -String nome
        -double salario
        +Funcionario(String nome, double salario)
        +getNome() String
        +getSalario() double
    }

    class CalculadoraSalario {
        +calcular(Funcionario funcionario) double
    }

    class FuncionarioRepository {
        +salvar(Funcionario funcionario) void
    }

    CalculadoraSalario ..> Funcionario : consulta dados
    FuncionarioRepository ..> Funcionario : persiste dados
```

### Código Java

``` java
// Responsabilidade: representar os dados do funcionário.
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

// Responsabilidade: realizar o cálculo salarial.
class CalculadoraSalario {

    public double calcular(Funcionario funcionario) {
        return funcionario.getSalario() * 1.10;
    }
}

// Responsabilidade: realizar a persistência dos dados.
class FuncionarioRepository {

    public void salvar(Funcionario funcionario) {
        System.out.println(
            "Salvando " + funcionario.getNome() + " no banco..."
        );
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

### Saída esperada

``` text
Salário: 3300.0
Salvando Carlos no banco...
```

**Conclusão:** cada classe possui uma responsabilidade bem definida. Uma
mudança na regra salarial fica concentrada em `CalculadoraSalario`; uma
mudança na persistência fica concentrada em `FuncionarioRepository`.

------------------------------------------------------------------------

## 4. Comparação: com SRP x sem SRP

  -----------------------------------------------------------------------
  Critério                Sem SRP                 Com SRP
  ----------------------- ----------------------- -----------------------
  Organização             Responsabilidades       Responsabilidades
                          concentradas            separadas

  Motivos para mudança    Vários na mesma classe  Um motivo principal por
                                                  classe

  Coesão                  Menor                   Maior

  Manutenção              Mais difícil            Mais simples

  Testabilidade           Pode ser prejudicada    Mais facilitada

  Evolução                Pode exigir alterações  Permite alterações mais
                          em classes com várias   localizadas
                          funções                 
  -----------------------------------------------------------------------

------------------------------------------------------------------------

## 5. Benefícios do SRP

-   **Manutenibilidade:** alterações tendem a ficar restritas à classe
    responsável pelo comportamento.
-   **Coesão:** os métodos de uma classe trabalham em torno de uma
    finalidade relacionada.
-   **Testabilidade:** cada responsabilidade pode ser testada de forma
    mais isolada.
-   **Legibilidade:** a finalidade de cada classe fica mais clara.
-   **Evolução:** novas regras podem ser incorporadas com menor impacto
    sobre outras responsabilidades.

## 6. Boas práticas

1.  Identifique os diferentes motivos que podem levar uma classe a
    mudar.
2.  Agrupe métodos e atributos que pertencem à mesma responsabilidade.
3.  Separe regras de negócio, apresentação e persistência quando forem
    responsabilidades distintas.
4.  Evite criar classes excessivamente genéricas que concentrem funções
    sem relação.
5.  Evite também fragmentar o sistema em classes desnecessariamente
    pequenas: a separação deve fazer sentido para o domínio.
6.  Utilize nomes que expressem claramente a responsabilidade de cada
    classe.

------------------------------------------------------------------------

## 7. Estrutura sugerida do projeto

``` text
srp-exemplo/
├── README.md
└── src/
    ├── Funcionario.java
    ├── CalculadoraSalario.java
    ├── FuncionarioRepository.java
    └── Main.java
```

> Para executar o exemplo, salve cada classe pública em seu respectivo
> arquivo `.java`. As classes sem modificador `public` podem ficar no
> mesmo pacote.

## 8. Referências

-   MARTIN, Robert C. *Código Limpo: habilidades práticas do Agile
    Software*. Rio de Janeiro: Alta Books.
-   MARTIN, Robert C. *Agile Software Development: Principles, Patterns,
    and Practices*. Prentice Hall, 2002.
-   Documentação oficial Java: https://docs.oracle.com/en/java/
