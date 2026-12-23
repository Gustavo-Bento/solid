# Princípio OCP — Open/Closed Principle

> **Uma classe deve estar aberta para extensão, mas fechada para modificação.**

Este projeto apresenta duas versões simples de um sistema de cálculo de descontos em Java:
- **Sem OCP:** a inclusão de novos tipos de desconto exige modificar uma classe existente.
- **Com OCP:** novos tipos de desconto podem ser adicionados por meio de novas implementações de uma abstração, sem alterar a calculadora.

O objetivo é demonstrar como o OCP, segundo princípio do SOLID, ajuda a criar sistemas mais flexíveis e fáceis de evoluir.

---

## 1. Apresentação do princípio OCP

O **Open/Closed Principle (Princípio Aberto/Fechado)** estabelece que entidades de software, como classes, módulos e funções, devem estar abertas para extensão e fechadas para modificação.

Isso significa que o sistema deve permitir a inclusão de novos comportamentos sem exigir alterações recorrentes no código que já funciona.

### Objetivos

- Facilitar a inclusão de novas funcionalidades.
- Reduzir alterações em código existente e já testado.
- Diminuir o risco de introduzir erros em funcionalidades existentes.
- Favorecer baixo acoplamento e maior flexibilidade.
- Facilitar a manutenção e a evolução do sistema.

### Conceitos fundamentais

- **Aberto para extensão:** novos comportamentos podem ser adicionados ao sistema.
- **Fechado para modificação:** o código existente deve, sempre que possível, permanecer inalterado para receber essas novas funcionalidades.
- **Abstração:** interfaces e classes abstratas permitem definir contratos que diferentes implementações podem seguir.
- **Polimorfismo:** possibilita utilizar diferentes implementações por meio de uma mesma abstração.

---

## 2. Cenário sem OCP

Imagine um sistema que calcula descontos para diferentes categorias de clientes. Inicialmente, existem clientes comuns e VIP.

A classe `CalculadoraDesconto` utiliza estruturas condicionais (`if/else`) para identificar o tipo de cliente e aplicar o desconto correspondente.

### Diagrama de classes — sem OCP

```mermaid
classDiagram
    class CalculadoraDesconto {
        +calcular(String tipoCliente, double valor) double
    }

    note for CalculadoraDesconto "Concentra as regras de desconto e precisa ser modificada a cada nova categoria."
```

### Código Java

```java
// Classe responsável por calcular os descontos.
// Cada nova categoria exige uma alteração nesta classe.
class CalculadoraDesconto {

    public double calcular(String tipoCliente, double valor) {

        // Verifica a categoria do cliente e aplica o desconto.
        if (tipoCliente.equals("COMUM")) {
            return valor * 0.05; // Desconto de 5%
        }

        else if (tipoCliente.equals("VIP")) {
            return valor * 0.15; // Desconto de 15%
        }

        return 0;
    }
}

public class Main {
    public static void main(String[] args) {

        CalculadoraDesconto calculadora =
            new CalculadoraDesconto();

        System.out.println("Desconto comum: "
            + calculadora.calcular("COMUM", 1000));

        System.out.println("Desconto VIP: "
            + calculadora.calcular("VIP", 1000));
    }
}
```

### Saída esperada

```text
Desconto comum: 50.0
Desconto VIP: 150.0
```

### Problema identificado

Imagine que a empresa crie uma nova categoria de cliente, chamada `PREMIUM`, com desconto de 25%.

Será necessário modificar a classe `CalculadoraDesconto`, adicionando outra condição:

```java
else if (tipoCliente.equals("PREMIUM")) {
    return valor * 0.25;
}
```

A cada nova categoria, a classe precisa ser alterada. Isso aumenta o risco de modificar acidentalmente comportamentos que já funcionavam.

**Conclusão:** a classe não está adequadamente fechada para modificação, pois novas regras exigem alterações em seu código.

---

## 3. Cenário com OCP

Para aplicar o princípio, vamos criar uma interface chamada `Desconto`, que define um contrato para o cálculo dos descontos.

Cada categoria de cliente terá sua própria classe, responsável por implementar esse contrato.

A classe `CalculadoraDesconto` receberá qualquer implementação de `Desconto`, sem precisar conhecer os detalhes de cada categoria.

### Diagrama de classes — com OCP

```mermaid
classDiagram
    class Desconto {
        <<interface>>
        +calcular(double valor) double
    }

    class DescontoComum {
        +calcular(double valor) double
    }

    class DescontoVIP {
        +calcular(double valor) double
    }

    class DescontoPremium {
        +calcular(double valor) double
    }

    class CalculadoraDesconto {
        +calcular(Desconto desconto, double valor) double
    }

    Desconto <|.. DescontoComum
    Desconto <|.. DescontoVIP
    Desconto <|.. DescontoPremium
    CalculadoraDesconto ..> Desconto : utiliza
```

### Código Java

```java
// Abstração: define o contrato para os tipos de desconto.
interface Desconto {

    double calcular(double valor);
}

// Implementação do desconto para clientes comuns.
class DescontoComum implements Desconto {

    @Override
    public double calcular(double valor) {
        return valor * 0.05; // Desconto de 5%
    }
}

// Implementação do desconto para clientes VIP.
class DescontoVIP implements Desconto {

    @Override
    public double calcular(double valor) {
        return valor * 0.15; // Desconto de 15%
    }
}

// Implementação do desconto para clientes Premium.
class DescontoPremium implements Desconto {

    @Override
    public double calcular(double valor) {
        return valor * 0.25; // Desconto de 25%
    }
}

// Classe principal: depende da abstração Desconto.
// Não precisa conhecer cada implementação concreta.
class CalculadoraDesconto {

    public double calcular(Desconto desconto, double valor) {
        return desconto.calcular(valor);
    }
}

public class Main {
    public static void main(String[] args) {

        CalculadoraDesconto calculadora =
            new CalculadoraDesconto();

        // Cada objeto fornece sua própria regra de desconto.
        System.out.println("Desconto comum: "
            + calculadora.calcular(new DescontoComum(), 1000));

        System.out.println("Desconto VIP: "
            + calculadora.calcular(new DescontoVIP(), 1000));

        System.out.println("Desconto Premium: "
            + calculadora.calcular(new DescontoPremium(), 1000));
    }
}
```

### Saída esperada

```text
Desconto comum: 50.0
Desconto VIP: 150.0
Desconto Premium: 250.0
```

### Como adicionar uma nova funcionalidade?

Se surgir uma nova categoria, como `DescontoFuncionario`, basta criar uma classe que implemente a interface `Desconto`:

```java
// Nova implementação: desconto para funcionários.
class DescontoFuncionario implements Desconto {

    @Override
    public double calcular(double valor) {
        return valor * 0.30; // Desconto de 30%
    }
}
```

A classe `CalculadoraDesconto` não precisa ser modificada. Ela já trabalha com qualquer objeto que implemente a interface `Desconto`.

**Conclusão:** o sistema permite adicionar novos comportamentos por extensão, preservando a implementação da calculadora.

---

## 4. Comparação: com OCP x sem OCP

| Critério | Sem OCP | Com OCP |
|---|---|---|
| Inclusão de funcionalidades | Exige modificar a classe existente | Permite adicionar novas implementações |
| Organização | Regras concentradas em uma classe | Regras distribuídas em implementações específicas |
| Acoplamento | Maior dependência das categorias concretas | Calculadora depende de uma abstração |
| Extensibilidade | Mais limitada | Mais flexível |
| Manutenção | Alterações podem afetar regras existentes | Alterações tendem a ficar isoladas |
| Polimorfismo | Não é utilizado no exemplo | Utilizado por meio da interface `Desconto` |

---

## 5. Benefícios do OCP

- **Extensibilidade:** permite adicionar novos comportamentos sem modificar a estrutura central do sistema.
- **Manutenibilidade:** reduz a necessidade de alterar código existente para incorporar novas regras.
- **Reutilização:** abstrações podem ser aproveitadas por diferentes implementações.
- **Redução de riscos:** diminui a possibilidade de introduzir defeitos em funcionalidades já testadas.
- **Flexibilidade:** facilita a evolução do sistema diante de novas necessidades.

## 6. Boas práticas

1. Identifique pontos do sistema que provavelmente receberão novas variações de comportamento.
2. Utilize interfaces ou classes abstratas para definir contratos quando houver implementações alternativas.
3. Prefira polimorfismo a condicionais extensas quando novas variações forem adicionadas frequentemente.
4. Evite criar abstrações desnecessárias para cenários que não exigem variação.
5. Mantenha cada implementação responsável por seu próprio comportamento.
6. Procure preservar o código estável e testado ao adicionar novas funcionalidades.

---

## 7. Estrutura sugerida do projeto

```text
ocp-exemplo/
├── README.md
└── src/
    ├── Desconto.java
    ├── DescontoComum.java
    ├── DescontoVIP.java
    ├── DescontoPremium.java
    ├── CalculadoraDesconto.java
    └── Main.java
```

> Para executar o exemplo, salve cada classe ou interface pública em seu respectivo arquivo `.java`. As classes sem modificador `public` podem ficar no mesmo pacote.

## 8. Referências

- MARTIN, Robert C. *Código Limpo: habilidades práticas do Agile Software*. Rio de Janeiro: Alta Books.
- MARTIN, Robert C. *Agile Software Development: Principles, Patterns, and Practices*. Prentice Hall, 2002.
- Documentação oficial Java: https://docs.oracle.com/en/java/
