# Princípio LSP — Liskov Substitution Principle

> **Objetos de uma classe derivada devem poder substituir objetos da classe-base sem comprometer o comportamento esperado do sistema.**

Este projeto apresenta duas versões simples de um exemplo de figuras geométricas em Java:
- **Sem LSP:** `Quadrado` herda de `Retangulo`, mas altera o comportamento esperado dos métodos herdados.
- **Com LSP:** `Retangulo` e `Quadrado` implementam uma abstração comum, respeitando o contrato definido por ela.

O objetivo é demonstrar como o LSP, terceiro princípio do SOLID, contribui para hierarquias de tipos consistentes e código mais confiável.

---

## 1. Apresentação do princípio LSP

O **Liskov Substitution Principle (Princípio da Substituição de Liskov)** estabelece que objetos de uma classe derivada devem poder substituir objetos da classe-base sem alterar as propriedades desejáveis ou o comportamento esperado do programa.

Em termos práticos, uma subclasse deve respeitar o contrato estabelecido pela sua classe-base. Não basta que a herança seja permitida pela linguagem: a substituição também precisa fazer sentido do ponto de vista comportamental.

### Objetivos

- Preservar o comportamento esperado quando uma implementação substitui outra.
- Evitar hierarquias de herança que provoquem resultados inesperados.
- Garantir que subclasses respeitem os contratos definidos pelos tipos-base.
- Favorecer o uso seguro do polimorfismo.
- Tornar o código mais previsível, reutilizável e fácil de manter.

### Conceitos fundamentais

- **Substituição:** uma instância de um subtipo pode ser utilizada onde se espera o tipo-base.
- **Contrato:** conjunto de comportamentos e garantias que o tipo disponibiliza aos seus clientes.
- **Pré-condições:** requisitos que precisam ser atendidos para uma operação ser executada. Uma subclasse não deve torná-los mais restritivos.
- **Pós-condições:** garantias oferecidas após a execução. Uma subclasse não deve enfraquecê-las.
- **Invariantes:** condições que devem permanecer verdadeiras durante o ciclo de vida do objeto.
- **Polimorfismo:** permite trabalhar com diferentes implementações por meio de um tipo comum, desde que respeitem seu contrato.

---

## 2. Cenário sem LSP

Imagine um sistema que representa figuras geométricas. A classe `Retangulo` possui métodos para definir largura e altura. A classe `Quadrado` herda de `Retangulo` e sobrescreve esses métodos para manter os dois lados iguais.

Embora a herança seja válida em Java, o comportamento do `Quadrado` não preserva a expectativa de quem utiliza um `Retangulo`: alterar a altura também altera a largura.

### Diagrama de classes — sem LSP

```mermaid
classDiagram
    class Retangulo {
        #int largura
        #int altura
        +setLargura(int largura) void
        +setAltura(int altura) void
        +calcularArea() int
    }

    class Quadrado {
        +setLargura(int largura) void
        +setAltura(int altura) void
    }

    Retangulo <|-- Quadrado

    note for Quadrado "Sobrescreve os métodos e altera o comportamento esperado de Retangulo."
```

### Código Java

```java
// Classe-base: representa um retângulo.
// Espera-se que largura e altura possam ser alteradas independentemente.
class Retangulo {

    protected int largura;
    protected int altura;

    public void setLargura(int largura) {
        this.largura = largura;
    }

    public void setAltura(int altura) {
        this.altura = altura;
    }

    public int calcularArea() {
        return largura * altura;
    }
}

// Subclasse: tenta representar um quadrado herdando de Retangulo.
// O problema é que cada alteração também modifica o outro lado.
class Quadrado extends Retangulo {

    @Override
    public void setLargura(int largura) {
        this.largura = largura;
        this.altura = largura;
    }

    @Override
    public void setAltura(int altura) {
        this.altura = altura;
        this.largura = altura;
    }
}

public class Main {
    public static void main(String[] args) {

        // O código espera trabalhar com um Retangulo.
        Retangulo figura = new Quadrado();

        figura.setLargura(5);
        figura.setAltura(10);

        // A expectativa seria 5 * 10 = 50.
        // Porém, a última operação também alterou a largura para 10.
        System.out.println("Área: " + figura.calcularArea());
    }
}
```

### Saída esperada

```text
Área: 100
```

### Problema identificado

O código cliente utiliza uma referência do tipo `Retangulo` e espera que largura e altura sejam independentes.

Entretanto, ao receber um objeto `Quadrado`, a chamada `setAltura(10)` também modifica a largura. O resultado é diferente do comportamento esperado para um retângulo.

**Conclusão:** a subclasse `Quadrado` não pode substituir `Retangulo` sem alterar o comportamento esperado pelo código cliente. Portanto, essa hierarquia viola o LSP.

---

## 3. Cenário com LSP

Para corrigir o problema, podemos definir uma abstração comum chamada `FiguraGeometrica`.

Tanto `Retangulo` quanto `Quadrado` implementam essa interface e oferecem o comportamento definido pelo contrato: calcular a própria área.

Assim, não existe uma relação de herança inadequada entre as duas figuras.

### Diagrama de classes — com LSP

```mermaid
classDiagram
    class FiguraGeometrica {
        <<interface>>
        +calcularArea() int
    }

    class Retangulo {
        -int largura
        -int altura
        +Retangulo(int largura, int altura)
        +calcularArea() int
    }

    class Quadrado {
        -int lado
        +Quadrado(int lado)
        +calcularArea() int
    }

    FiguraGeometrica <|.. Retangulo
    FiguraGeometrica <|.. Quadrado
```

### Código Java

```java
// Abstração: define o contrato comum das figuras geométricas.
// Toda implementação deve saber calcular sua própria área.
interface FiguraGeometrica {

    int calcularArea();
}

// Implementação específica de um retângulo.
class Retangulo implements FiguraGeometrica {

    private int largura;
    private int altura;

    public Retangulo(int largura, int altura) {
        this.largura = largura;
        this.altura = altura;
    }

    @Override
    public int calcularArea() {
        return largura * altura;
    }
}

// Implementação específica de um quadrado.
class Quadrado implements FiguraGeometrica {

    private int lado;

    public Quadrado(int lado) {
        this.lado = lado;
    }

    @Override
    public int calcularArea() {
        return lado * lado;
    }
}

public class Main {
    public static void main(String[] args) {

        // Ambas as classes podem ser utilizadas pela abstração comum.
        FiguraGeometrica retangulo = new Retangulo(5, 10);
        FiguraGeometrica quadrado = new Quadrado(5);

        // Cada implementação respeita o contrato de calcular a área.
        System.out.println(
            "Área do retângulo: " + retangulo.calcularArea()
        );

        System.out.println(
            "Área do quadrado: " + quadrado.calcularArea()
        );
    }
}
```

### Saída esperada

```text
Área do retângulo: 50
Área do quadrado: 25
```

**Conclusão:** as duas classes implementam a mesma abstração e respeitam seu contrato. Qualquer implementação de `FiguraGeometrica` pode ser utilizada pelo código cliente que espera esse tipo, desde que cumpra o comportamento definido.

---

## 4. Comparação: com LSP x sem LSP

| Critério | Sem LSP | Com LSP |
|---|---|---|
| Hierarquia de tipos | Herança comportamentalmente inadequada | Abstração comum adequada |
| Substituição | Pode alterar o comportamento esperado | Implementações respeitam o contrato comum |
| Polimorfismo | Produz resultado inesperado no exemplo | Permite utilizar diferentes figuras pela interface |
| Contrato | A subclasse modifica expectativas da classe-base | Cada implementação cumpre o contrato da interface |
| Manutenção | Pode gerar efeitos inesperados em código cliente | Comportamento mais previsível |
| Extensibilidade | Depende de uma hierarquia problemática | Novas figuras podem implementar a abstração |

---

## 5. Benefícios do LSP

- **Confiabilidade:** subclasses e implementações podem ser utilizadas sem surpresas comportamentais.
- **Polimorfismo seguro:** diferentes tipos podem ser tratados por uma abstração comum.
- **Manutenibilidade:** reduz efeitos colaterais causados por heranças inadequadas.
- **Reutilização:** componentes podem trabalhar com abstrações cujas implementações respeitam o mesmo contrato.
- **Previsibilidade:** o código cliente pode confiar no comportamento prometido pelo tipo utilizado.

## 6. Boas práticas

1. Avalie se a relação de herança representa também uma relação comportamental válida.
2. Garanta que subclasses respeitem as pré-condições, pós-condições e invariantes do tipo-base.
3. Evite sobrescrever métodos de modo que alterem inesperadamente o contrato herdado.
4. Prefira composição ou interfaces quando a herança não representar uma substituição válida.
5. Escreva testes que verifiquem o comportamento esperado para todas as implementações de uma abstração.
6. Não confunda herança sintaticamente válida com conformidade ao LSP.

---

## 7. Estrutura sugerida do projeto

```text
lsp-exemplo/
├── README.md
└── src/
    ├── FiguraGeometrica.java
    ├── Retangulo.java
    ├── Quadrado.java
    └── Main.java
```

> Para executar o exemplo, salve cada classe ou interface pública em seu respectivo arquivo `.java`. As classes sem modificador `public` podem ficar no mesmo pacote.

## 8. Referências

- MARTIN, Robert C. *Código Limpo: habilidades práticas do Agile Software*. Rio de Janeiro: Alta Books.
- MARTIN, Robert C. *Agile Software Development: Principles, Patterns, and Practices*. Prentice Hall, 2002.
- LISKOV, Barbara; WING, Jeannette M. A behavioral notion of subtyping. *ACM Transactions on Programming Languages and Systems*, v. 16, n. 6, 1994.
- Documentação oficial Java: https://docs.oracle.com/en/java/
