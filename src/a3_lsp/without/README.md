# Princípio da Substituição de Liskov (LSP) em Java

## 1. Exemplo sem aplicação do LSP

O **Liskov Substitution Principle (LSP)**, ou **Princípio da Substituição de Liskov**, é um dos princípios SOLID. Ele orienta que objetos de uma subclasse possam substituir objetos da classe-base **sem comprometer os comportamentos esperados pelos clientes**.

Imagine um sistema que trabalha com figuras geométricas. Nele, a classe `Quadrado` herda de `Retangulo`. Embora todo quadrado seja matematicamente um retângulo, a forma de alterar suas dimensões pode gerar um problema de substituição: no quadrado, largura e altura precisam permanecer iguais.

### Código Java

```java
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

        Retangulo figura = new Quadrado();

        figura.setLargura(5);
        figura.setAltura(10);

        System.out.println("Área: " + figura.calcularArea());
    }
}
```

### Saída esperada

```text
Área: 100
```

## 2. Onde está o problema?

Um cliente que utiliza `Retangulo` pode esperar que a largura e a altura sejam manipuladas de forma independente. Dessa maneira, ao definir **largura = 5** e **altura = 10**, obteria:

**Área = largura × altura = 5 × 10 = 50**

Entretanto, o objeto criado é `Quadrado`:

1. `figura.setLargura(5)` define **largura = 5** e **altura = 5**.
2. `figura.setAltura(10)` define **altura = 10** e também **largura = 10**.
3. `figura.calcularArea()` retorna **10 × 10 = 100**.

O cálculo da área não está incorreto para um quadrado de lado 10. O problema é que a substituição altera a expectativa de poder configurar as duas dimensões de maneira independente.

## 3. Por que isso viola o LSP?

O LSP exige que as subclasses preservem os contratos comportamentais relevantes da classe-base. Neste modelo:

- `Retangulo` permite alterar largura e altura independentemente.
- `Quadrado` sobrescreve os métodos para manter as duas medidas iguais.
- Código cliente que depende da independência das dimensões deixa de funcionar como esperado ao receber um `Quadrado`.

**Conclusão:** `Quadrado` não substitui adequadamente `Retangulo` sob esse contrato de alteração de dimensões.

## 4. Consequências dessa violação

- **Comportamentos inesperados:** o resultado depende da implementação concreta utilizada.
- **Maior fragilidade:** código que recebe `Retangulo` pode precisar verificar se o objeto é um `Quadrado`.
- **Testes mais complexos:** as expectativas da classe-base não valem necessariamente para a subclasse.
- **Acoplamento:** os consumidores podem passar a depender de detalhes das subclasses.

## 5. Como melhorar?

Uma alternativa é evitar a herança entre classes com contratos de modificação incompatíveis. Por exemplo:

- Criar uma abstração `Figura` que exponha apenas comportamentos comuns, como `calcularArea()`.
- Implementar `Retangulo` e `Quadrado` separadamente, cada um com regras próprias de dimensões.
- Fazer os consumidores dependerem da abstração compartilhada quando precisarem apenas calcular áreas.

Assim, diferentes figuras podem ser usadas de forma polimórfica sem prometer que todas permitem alterar largura e altura independentemente.

## 6. Conclusão

O exemplo demonstra uma **violação do Princípio da Substituição de Liskov**: a herança é válida do ponto de vista da classificação geométrica, mas o contrato mutável definido no código não é preservado pela subclasse.

**Lição principal:** herança deve respeitar as expectativas de comportamento, e não apenas a relação conceitual entre tipos.
