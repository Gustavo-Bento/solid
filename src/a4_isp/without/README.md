# Violação do Princípio da Segregação de Interfaces (ISP) em Java

## 1. Apresentação do ISP dentro do SOLID

O **Interface Segregation Principle (ISP)**, ou **Princípio da Segregação de Interfaces**, é o quarto princípio do **SOLID**. Sua ideia central é que **nenhum cliente deve ser obrigado a depender de métodos que não utiliza**.

Ele favorece interfaces específicas e coesas, evitando contratos que exigem operações incompatíveis com as capacidades das classes que os implementam.

## 2. Cenário: equipamentos de escritório

Imagine um sistema que controla equipamentos com três funcionalidades:

- Imprimir documentos.
- Digitalizar documentos.
- Enviar fax.

A interface `Equipamento` reúne as três operações. Entretanto, uma impressora simples apenas imprime. Ao implementar essa interface, a classe `Impressora` é obrigada a fornecer métodos de digitalização e fax que não consegue executar.

### Diagrama UML de classes (Mermaid)

```mermaid
classDiagram
    class Equipamento {
        <<interface>>
        +imprimir() void
        +digitalizar() void
        +enviarFax() void
    }
    class Impressora {
        +imprimir() void
        +digitalizar() void
        +enviarFax() void
    }
    Equipamento <|.. Impressora : implementa
```

O diagrama evidencia que a classe `Impressora` precisa cumprir todo o contrato de `Equipamento`, mesmo sem possuir todas as funcionalidades.

## 3. Código Java sem ISP

```java
// Interface com várias funcionalidades
interface Equipamento {

    void imprimir();

    void digitalizar();

    void enviarFax();
}

// Impressora simples: implementa a interface inteira,
// mesmo não possuindo recursos de digitalização e fax.
class Impressora implements Equipamento {

    @Override
    public void imprimir() {
        System.out.println("Imprimindo documento...");
    }

    @Override
    public void digitalizar() {
        // Método sem utilidade para esta impressora.
        throw new UnsupportedOperationException(
            "Impressora não possui scanner."
        );
    }

    @Override
    public void enviarFax() {
        // Método sem utilidade para esta impressora.
        throw new UnsupportedOperationException(
            "Impressora não possui fax."
        );
    }
}

public class Main {
    public static void main(String[] args) {

        Impressora impressora = new Impressora();

        impressora.imprimir();

        // Estas operações não são suportadas pelo equipamento.
        // impressora.digitalizar();
        // impressora.enviarFax();
    }
}
```

### Resultado esperado

```text
Imprimindo documento...
```

> **Nota:** a implementação é didática. `imprimir()` apenas exibe uma mensagem; nenhuma impressão real é realizada. As chamadas de `digitalizar()` e `enviarFax()` estão comentadas, pois lançariam `UnsupportedOperationException`.

## 4. Onde está o problema?

A interface `Equipamento` mistura três capacidades diferentes. Isso obriga uma impressora simples a implementar operações que não fazem parte de suas funcionalidades.

As principais consequências são:

1. **Métodos desnecessários:** `Impressora` implementa `digitalizar()` e `enviarFax()` sem oferecer essas capacidades.
2. **Exceções em operações previstas pelo contrato:** chamadas a esses métodos falham em tempo de execução.
3. **Baixa coesão da interface:** capacidades independentes são reunidas em um único contrato.
4. **Menor flexibilidade:** novos equipamentos com diferentes combinações de recursos também precisariam implementar métodos irrelevantes.
5. **Maior custo de manutenção:** alterações na interface abrangente podem impactar implementações que não usam a funcionalidade alterada.

## 5. Por que ocorre uma violação do ISP?

O ISP orienta que consumidores e implementadores dependam apenas das operações de que necessitam. Neste exemplo, porém, a interface não considera as capacidades específicas dos equipamentos.

A classe `Impressora` **depende de um contrato maior do que precisa**, sendo forçada a disponibilizar métodos que apenas lançam exceções. Isso caracteriza a violação.

## 6. Como corrigir?

Uma solução é **separar as capacidades em interfaces menores**:

- `Imprimivel`, com `imprimir()`.
- `Digitalizavel`, com `digitalizar()`.
- `Faxavel`, com `enviarFax()`.

Assim, `Impressora` implementaria somente `Imprimivel`; um scanner, somente `Digitalizavel`; e um equipamento multifuncional poderia implementar as três interfaces.

| Critério | Sem ISP | Aplicando ISP |
| --- | --- | --- |
| Contrato | `Equipamento` com todas as operações | Interfaces separadas por capacidade |
| Impressora simples | Precisa implementar impressão, digitalização e fax | Implementa apenas impressão |
| Recursos não suportados | Métodos que lançam exceções | Métodos ausentes do contrato da classe |
| Manutenção | Mudanças em um contrato amplo podem afetar todos | Mudanças mais localizadas por funcionalidade |

## 7. Conclusão

O exemplo demonstra uma **violação do Interface Segregation Principle (ISP)**: a interface `Equipamento` é abrangente demais para a impressora simples. Ao dividir responsabilidades em contratos menores, o sistema pode se tornar mais coeso, flexível e fácil de manter.

**Lição principal:** uma classe não deve ser obrigada a implementar capacidades que não possui.
