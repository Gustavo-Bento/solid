# Aplicando o Princípio da Segregação de Interfaces (ISP) em Java

## Visão geral

O **Interface Segregation Principle (ISP)**, ou **Princípio da Segregação de Interfaces**, é um dos princípios SOLID. Ele estabelece que uma classe não deve ser obrigada a depender de métodos que não utiliza.

Neste exemplo, uma interface genérica de equipamentos é dividida em interfaces menores. Assim, impressoras, scanners e equipamentos multifuncionais implementam **somente as funcionalidades que oferecem**.

## 1. Interfaces e responsabilidades

| Interface | Responsabilidade | Método |
| --- | --- | --- |
| `Imprimivel` | Impressão de documentos | `imprimir()` |
| `Digitalizavel` | Digitalização de documentos | `digitalizar()` |
| `Faxavel` | Envio de fax | `enviarFax()` |

### Implementações

| Classe | Interfaces implementadas |
| --- | --- |
| `Impressora` | `Imprimivel` |
| `Scanner` | `Digitalizavel` |
| `Multifuncional` | `Imprimivel`, `Digitalizavel` e `Faxavel` |

## 2. Exemplo em Java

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

## 3. Saída esperada

```text
Imprimindo documento...
Digitalizando documento...
Imprimindo documento...
Digitalizando documento...
Enviando fax...
```

> **Observação:** as operações são simuladas por mensagens no console. O exemplo não se comunica com equipamentos físicos.

## 4. Por que o ISP é respeitado?

No exemplo sem ISP, a interface `Equipamento` exigia os métodos `imprimir()`, `digitalizar()` e `enviarFax()` de todas as classes, mesmo quando um dispositivo não tinha essas capacidades.

Agora:

1. **`Impressora`** implementa somente `Imprimivel`, sem métodos de digitalização ou fax que lançariam exceções.
2. **`Scanner`** implementa somente `Digitalizavel`.
3. **`Multifuncional`** implementa as três interfaces porque suporta todas as operações.

Assim, os contratos são específicos e cada implementação depende apenas das funcionalidades necessárias.

## 5. Benefícios dessa organização

- **Menor acoplamento:** classes não dependem de operações irrelevantes.
- **Maior coesão:** cada interface descreve uma capacidade bem definida.
- **Manutenção mais simples:** mudanças em uma funcionalidade ficam mais localizadas.
- **Testabilidade:** cada capacidade pode ser testada de maneira independente.
- **Flexibilidade:** novos equipamentos podem combinar apenas as interfaces que fazem sentido.

## 6. Conclusão

A divisão da interface original em `Imprimivel`, `Digitalizavel` e `Faxavel` demonstra a aplicação do **Interface Segregation Principle (ISP)**. Uma impressora simples não precisa implementar funcionalidades que não possui, enquanto um equipamento multifuncional pode combinar os três contratos.

**Lição principal:** prefira interfaces pequenas e específicas às necessidades de seus implementadores e consumidores.
