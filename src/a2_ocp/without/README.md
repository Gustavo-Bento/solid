# Princípio Aberto/Fechado (OCP) em Java

## 1. Exemplo sem aplicação do OCP

O **Open/Closed Principle (OCP)**, ou **Princípio Aberto/Fechado**, é um dos princípios SOLID. Ele orienta que componentes de software estejam **abertos para extensão, mas fechados para modificação**.

Imagine um sistema de descontos com dois tipos de clientes:

- **COMUM:** desconto de 5%.
- **VIP:** desconto de 15%.

A classe `CalculadoraDesconto` usa condições `if/else` para identificar o tipo de cliente e definir o desconto.

### Código Java

```java
// Classe responsável por calcular os descontos
class CalculadoraDesconto {

    public double calcular(String tipoCliente, double valor) {

        // Verifica o tipo de cliente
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

> **Observação:** o método `calcular()` retorna o **valor do desconto**, não o preço final após o desconto. Para tipos de cliente não reconhecidos, retorna `0`.

## 2. Onde está o problema?

Suponha que a empresa crie uma terceira categoria, **PREMIUM**, com desconto de **25%**.

Para atendê-la, seria necessário **modificar a classe existente** `CalculadoraDesconto`, acrescentando outra condição:

```java
else if (tipoCliente.equals("PREMIUM")) {
    return valor * 0.25;
}
```

Esse trecho seria inserido na sequência de condicionais do método `calcular()`.

Sempre que surgir uma nova modalidade de desconto, a mesma classe precisará ser alterada.

## 3. Por que isso viola o OCP?

O OCP recomenda que novos comportamentos possam ser adicionados por meio de **extensões**, sem exigir mudanças no código já existente que os utiliza.

Neste exemplo:

1. A classe `CalculadoraDesconto` conhece diretamente os tipos de cliente.
2. Cada nova categoria exige uma alteração no método `calcular()`.
3. A lógica de descontos existente precisa ser revisitada a cada expansão do sistema.

**Conclusão:** a classe não está adequadamente fechada para modificação quando novas regras de desconto são adicionadas.

## 4. Impactos dessa violação

- **Manutenção crescente:** a lista de condições tende a aumentar conforme surgem categorias.
- **Risco de regressões:** alterações na lógica central podem afetar descontos já implementados.
- **Testes mais abrangentes:** cada mudança demanda revalidar a calculadora e suas condições.
- **Extensibilidade limitada:** novos descontos dependem de edição direta da classe principal.

## 5. Como melhorar?

Uma alternativa alinhada ao OCP é utilizar **abstração e polimorfismo**:

- Criar uma interface `Desconto` com o método `calcular(double valor)`.
- Implementar classes específicas, como `DescontoComum`, `DescontoVIP` e `DescontoPremium`.
- Fazer `CalculadoraDesconto` receber um objeto do tipo `Desconto`, sem depender de verificações por nome de categoria.

Dessa forma, novas regras podem ser introduzidas por novas implementações da interface, mantendo a lógica da calculadora inalterada.

## 6. Conclusão

O exemplo mostra uma **violação do Princípio Aberto/Fechado**, pois adicionar uma categoria de desconto exige modificar a classe `CalculadoraDesconto`.

A aplicação do OCP ajuda a criar sistemas mais extensíveis, com alterações mais localizadas e menor risco de afetar funcionalidades existentes.
