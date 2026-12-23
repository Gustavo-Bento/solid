# Aplicando o Princípio da Substituição de Liskov (LSP) em Java

## Visão geral

O **Liskov Substitution Principle (LSP)**, ou **Princípio da Substituição de Liskov**, é um dos princípios SOLID. Segundo ele, objetos de diferentes implementações de uma abstração devem poder ser usados por seus consumidores **sem violar o contrato esperado**.

Neste exemplo, `Retangulo` e `Quadrado` implementam a interface `FiguraGeometrica`. Isso evita a herança direta entre figuras que possuem regras distintas para suas dimensões.

## 1. Responsabilidades dos componentes

| Componente | Responsabilidade |
| --- | --- |
| `FiguraGeometrica` | Definir o contrato `calcularArea()`. |
| `Retangulo` | Calcular a área utilizando largura e altura. |
| `Quadrado` | Calcular a área utilizando o tamanho do lado. |
| `Main` | Demonstrar o uso das implementações por meio da interface. |

## 2. Exemplo em Java

```java
interface FiguraGeometrica {
    int calcularArea();
}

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

        FiguraGeometrica retangulo = new Retangulo(5, 10);
        FiguraGeometrica quadrado = new Quadrado(5);

        System.out.println("Área do retângulo: "
                + retangulo.calcularArea());

        System.out.println("Área do quadrado: "
                + quadrado.calcularArea());
    }
}
```

## 3. Resultado esperado

```text
Área do retângulo: 50
Área do quadrado: 25
```

Os resultados correspondem aos cálculos:

- **Retângulo:** `5 × 10 = 50`.
- **Quadrado:** `5 × 5 = 25`.

## 4. Por que o LSP é respeitado?

A interface `FiguraGeometrica` estabelece um contrato simples: **toda implementação deve disponibilizar o cálculo de sua área**.

1. `Retangulo` implementa `calcularArea()` usando largura e altura.
2. `Quadrado` implementa `calcularArea()` usando um único lado.
3. O código que utiliza `FiguraGeometrica` pode chamar `calcularArea()` sem precisar distinguir o tipo concreto da figura.

Diferentemente do exemplo que viola o LSP, não existe uma relação de herança que obrigue `Quadrado` a oferecer métodos de alteração independente de largura e altura. Cada classe mantém suas próprias regras de dimensões.

> **Nota:** o exemplo demonstra a substituição em relação ao contrato específico de cálculo da área. Em um sistema real, esse contrato também deve definir eventuais expectativas sobre valores válidos, erros e resultados.

## 5. Benefícios da solução

- **Polimorfismo:** diferentes figuras podem ser acessadas pelo mesmo tipo de interface.
- **Contratos claros:** o consumidor depende apenas da operação compartilhada.
- **Menor acoplamento:** o código cliente não precisa conhecer como cada figura calcula sua área.
- **Manutenção:** mudanças internas em uma figura podem ser feitas sem alterar as demais.
- **Extensibilidade:** novas figuras podem implementar `FiguraGeometrica` desde que respeitem seu contrato.

## 6. Conclusão

A separação entre `Retangulo` e `Quadrado`, unificados pela interface `FiguraGeometrica`, demonstra uma aplicação adequada do **Princípio da Substituição de Liskov**: ambas as implementações podem ser utilizadas onde se espera uma figura capaz de calcular sua área.

**Lição principal:** a substituição segura depende da preservação do contrato comportamental, e não apenas de relações de herança ou semelhanças entre conceitos.
