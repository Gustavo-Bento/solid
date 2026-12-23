# ISP: Princípio da Segregação de Interfaces em Java

## 1. O ISP dentro do SOLID

O **Interface Segregation Principle (ISP)**, ou **Princípio da Segregação de Interfaces**, é o quarto princípio do conjunto **SOLID**, utilizado para orientar o design de software orientado a objetos.

A ideia central é:

> Nenhum cliente deve ser obrigado a depender de métodos que não utiliza.

Na prática, isso significa preferir **interfaces pequenas, coesas e específicas** a uma interface genérica que imponha funcionalidades desnecessárias aos seus implementadores e consumidores.

## 2. Objetivos e conceitos fundamentais

- **Segregar responsabilidades:** definir contratos voltados a capacidades específicas.
- **Reduzir dependências desnecessárias:** evitar que classes implementem operações que não suportam.
- **Melhorar a coesão:** cada interface representa uma finalidade bem delimitada.
- **Facilitar a evolução:** mudanças em uma capacidade não precisam afetar quem depende de outra.
- **Favorecer a composição de capacidades:** um equipamento pode implementar uma ou várias interfaces conforme seus recursos.

**Importante:** o ISP não exige que toda interface tenha apenas um método. O critério é a coesão do contrato e as necessidades de quem o utiliza.

## 3. Cenário sem ISP

Uma interface `Equipamento` obriga todas as implementações a oferecer impressão, digitalização e envio de fax. Uma impressora simples, entretanto, só imprime e lança exceções nas outras operações.

### 3.1 Diagrama UML de classes (Mermaid)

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

A relação de implementação obriga `Impressora` a disponibilizar operações que seu equipamento não suporta.

### 3.2 Exemplo Java sem ISP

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

**Saída esperada:**

```text
Imprimindo documento...
```

**Problema:** `Impressora` precisa implementar `digitalizar()` e `enviarFax()` apenas para cumprir o contrato, e essas operações lançam `UnsupportedOperationException` se forem chamadas. Isso sinaliza uma interface ampla demais para o caso.

## 4. Cenário com ISP

Dividimos `Equipamento` em três interfaces independentes:

- `Imprimivel`: impressão.
- `Digitalizavel`: digitalização.
- `Faxavel`: envio de fax.

Cada classe implementa **somente as capacidades suportadas**.

### 4.1 Diagrama UML de classes (Mermaid)

```mermaid
classDiagram
    class Imprimivel {
        <<interface>>
        +imprimir() void
    }
    class Digitalizavel {
        <<interface>>
        +digitalizar() void
    }
    class Faxavel {
        <<interface>>
        +enviarFax() void
    }
    class Impressora {
        +imprimir() void
    }
    class Scanner {
        +digitalizar() void
    }
    class Multifuncional {
        +imprimir() void
        +digitalizar() void
        +enviarFax() void
    }
    Imprimivel <|.. Impressora : implementa
    Digitalizavel <|.. Scanner : implementa
    Imprimivel <|.. Multifuncional : implementa
    Digitalizavel <|.. Multifuncional : implementa
    Faxavel <|.. Multifuncional : implementa
```

O diagrama mostra que a impressora e o scanner possuem contratos específicos, enquanto o equipamento multifuncional combina três capacidades sem métodos artificiais.

### 4.2 Exemplo Java aplicando ISP

```java
// Interface específica para impressão
interface Imprimivel {

    void imprimir();
}

// Interface específica para digitalização
interface Digitalizavel {

    void digitalizar();
}

// Interface específica para envio de fax
interface Faxavel {

    void enviarFax();
}

// Impressora simples: implementa somente impressão
class Impressora implements Imprimivel {

    @Override
    public void imprimir() {
        System.out.println("Imprimindo documento...");
    }
}

// Scanner: implementa somente digitalização
class Scanner implements Digitalizavel {

    @Override
    public void digitalizar() {
        System.out.println("Digitalizando documento...");
    }
}

// Equipamento multifuncional: implementa as três funcionalidades
class Multifuncional implements Imprimivel,
        Digitalizavel, Faxavel {

    @Override
    public void imprimir() {
        System.out.println("Imprimindo documento...");
    }

    @Override
    public void digitalizar() {
        System.out.println("Digitalizando documento...");
    }

    @Override
    public void enviarFax() {
        System.out.println("Enviando fax...");
    }
}

public class Main {
    public static void main(String[] args) {

        // Cada equipamento utiliza somente suas funcionalidades.
        Impressora impressora = new Impressora();
        impressora.imprimir();

        Scanner scanner = new Scanner();
        scanner.digitalizar();

        Multifuncional multifuncional = new Multifuncional();
        multifuncional.imprimir();
        multifuncional.digitalizar();
        multifuncional.enviarFax();
    }
}
```

**Saída esperada:**

```text
Imprimindo documento...
Digitalizando documento...
Imprimindo documento...
Digitalizando documento...
Enviando fax...
```

> **Nota:** ambos os exemplos são didáticos. Os métodos apenas exibem mensagens no console; não há comunicação real com dispositivos.

## 5. Comparação entre as implementações

| Critério | Sem ISP | Com ISP |
| --- | --- | --- |
| **Contrato** | Interface única `Equipamento` com três operações. | Interfaces `Imprimivel`, `Digitalizavel` e `Faxavel`. |
| **Impressora simples** | Implementa até operações que não suporta. | Implementa apenas `imprimir()`. |
| **Operações não suportadas** | Lançam `UnsupportedOperationException`. | Não fazem parte do contrato da classe. |
| **Acoplamento** | Dependência de métodos desnecessários. | Dependência apenas das capacidades relevantes. |
| **Evolução** | Mudanças na interface ampla podem afetar todas as implementações. | Capacidades podem evoluir de maneira mais independente. |
| **Flexibilidade** | Todos seguem o mesmo contrato abrangente. | Cada equipamento combina as interfaces necessárias. |

### Por que a segunda abordagem é melhor?

No cenário com ISP, `Impressora` não precisa conhecer recursos de scanner ou fax. `Scanner` depende apenas do contrato de digitalização, e `Multifuncional` pode reunir as três capacidades. Isso torna as dependências explícitas e evita métodos que existem apenas para lançar exceções.

## 6. Conclusão

O **ISP** melhora a organização do código ao dividir contratos excessivamente amplos em interfaces específicas e coesas. O objetivo não é multiplicar interfaces sem necessidade, mas garantir que cada classe e cada consumidor dependam **apenas das operações de que realmente precisam**.

Nos exemplos apresentados, a segregação permite evoluir impressoras, scanners e multifuncionais com menor acoplamento e contratos mais claros.
