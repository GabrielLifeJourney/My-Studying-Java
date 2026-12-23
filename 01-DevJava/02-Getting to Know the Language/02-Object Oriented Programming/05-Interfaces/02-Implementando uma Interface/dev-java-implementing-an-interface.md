# Implementing an Interface

## 🎯 Objetivo

Compreender como uma classe implementa uma interface usando `implements`, como cumprir contratos de comparação entre objetos e como evoluir interfaces preservando compatibilidade. Estudar métodos `default` e `static`, a herança de métodos default e a evolução da interface `Comparator`.

## 📚 Conceitos

### 1. Implementar uma interface

Uma classe declara que implementa uma interface usando `implements`. Para implementar várias, separa os nomes por vírgulas. Se também estender uma classe, `extends` vem antes de `implements`.

```java
public class MinhaClasse extends ClasseBase
        implements InterfaceA, InterfaceB {
    // Implementações exigidas pelos contratos
}
```

Uma classe concreta precisa fornecer as implementações dos métodos abstratos exigidos, salvo se herdar implementações válidas. Caso contrário, deve ser declarada `abstract`.

### 2. O contrato Relatable

A fonte apresenta `Relatable`, que permite comparar o tamanho de dois objetos. O retorno representa a relação:

- `1`: o objeto atual é maior.
- `0`: os objetos têm o mesmo tamanho.
- `-1`: o objeto atual é menor.

```java
public interface Relatable {
    int isLargerThan(Relatable other);
}
```

O significado de “tamanho” depende da classe: caracteres em um texto, páginas em um livro, área em figuras planas ou volume em sólidos.

### 3. Implementando Relatable

A classe `RectanglePlus` implementa `Relatable` e utiliza a área como critério. O parâmetro é recebido como `Relatable`; o exemplo converte a referência para `RectanglePlus` para acessar `getArea()`.

```java
public class RectanglePlus implements Relatable {
    public int width;
    public int height;

    public RectanglePlus(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public int getArea() {
        return width * height;
    }

    @Override
    public int isLargerThan(Relatable other) {
        RectanglePlus otherRect = (RectanglePlus) other;

        if (this.getArea() < otherRect.getArea()) {
            return -1;
        } else if (this.getArea() > otherRect.getArea()) {
            return 1;
        } else {
            return 0;
        }
    }
}
```

Este é um recorte didático reduzido: a fonte também apresenta `Point`, quatro construtores e `move()`. A conversão pressupõe que o objeto recebido seja realmente um `RectanglePlus`; caso contrário, pode ocorrer `ClassCastException`.

### 4. Evolução de interfaces

Adicionar um método abstrato a uma interface já utilizada pode quebrar classes existentes que não implementam o novo método. A fonte apresenta duas alternativas.

**Criar uma interface nova que estende a antiga:**

```java
public interface DoIt {
    void doSomething(int i, double x);
    int doSomethingElse(String s);
}
```

```java
public interface DoItPlus extends DoIt {
    boolean didItWork(int i, double x, String s);
}
```

Os consumidores podem continuar usando `DoIt` ou adotar `DoItPlus`.

**Adicionar um método default:**

```java
public interface DoIt {
    void doSomething(int i, double x);
    int doSomethingElse(String s);

    default boolean didItWork(int i, double x, String s) {
        return true; // Implementação meramente ilustrativa
    }
}
```

O método default possui implementação na interface. O retorno acima é apenas ilustrativo, não uma regra da fonte.

### 5. Métodos default

Métodos default permitem acrescentar comportamento a uma interface e preservar compatibilidade binária com código antigo, desde que não entrem em conflito com métodos de outras interfaces implementadas pela classe.

A fonte utiliza `TimeClient` para demonstrar a inclusão de suporte a fuso horário:

```java
import java.time.LocalDateTime;

public interface TimeClient {
    void setTime(int hour, int minute, int second);
    void setDate(int day, int month, int year);
    void setDateAndTime(
        int day, int month, int year,
        int hour, int minute, int second
    );
    LocalDateTime getLocalDateTime();
}
```

Uma versão ampliada pode fornecer um método default:

```java
import java.time.DateTimeException;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;

public interface TimeClient {
    LocalDateTime getLocalDateTime();

    static ZoneId getZoneId(String zoneString) {
        try {
            return ZoneId.of(zoneString);
        } catch (DateTimeException e) {
            System.err.println("Fuso inválido: " + zoneString
                + "; usando o fuso padrão.");
            return ZoneId.systemDefault();
        }
    }

    default ZonedDateTime getZonedDateTime(String zoneString) {
        return ZonedDateTime.of(
            getLocalDateTime(),
            getZoneId(zoneString)
        );
    }
}
```

É um recorte para demonstrar os métodos, não a interface completa da fonte. O método default utiliza o método abstrato `getLocalDateTime()` e o método static `getZoneId()`.

### 6. Estender interfaces que contêm métodos default

Ao estender uma interface com método default, a interface filha pode:

1. Não declarar o método e herdar a implementação.
2. Declarar novamente apenas a assinatura, tornando-o abstrato.
3. Redefinir o método com outro corpo default.

```java
public interface AnotherTimeClient extends TimeClient {
    // Herda o método default
}
```

```java
public interface AbstractZoneTimeClient extends TimeClient {
    ZonedDateTime getZonedDateTime(String zoneString);
}
```

```java
public interface HandleInvalidTimeZoneClient extends TimeClient {
    @Override
    default ZonedDateTime getZonedDateTime(String zoneString) {
        try {
            return ZonedDateTime.of(
                getLocalDateTime(), ZoneId.of(zoneString)
            );
        } catch (DateTimeException e) {
            return ZonedDateTime.of(
                getLocalDateTime(), ZoneId.systemDefault()
            );
        }
    }
}
```

Os exemplos pressupõem os métodos descritos em `TimeClient` e os imports de `java.time` necessários.

### 7. Métodos static em interfaces

Um método static pertence à interface, não a um objeto. É chamado pelo nome da interface e pode organizar funções auxiliares relacionadas ao contrato.

```java
public interface TimeClient {
    static ZoneId getZoneId(String zoneString) {
        try {
            return ZoneId.of(zoneString);
        } catch (DateTimeException e) {
            return ZoneId.systemDefault();
        }
    }
}
```

A chamada é `TimeClient.getZoneId("America/Los_Angeles")`. Desde Java SE 9, interfaces também podem declarar métodos private para compartilhar código interno entre métodos default. Métodos private não fazem parte da API pública.

### 8. Evolução da Comparator

A fonte demonstra como `Comparator` foi aprimorada com métodos default e static para tornar a ordenação mais expressiva.

Uma classe comparadora explícita pode ordenar cartas por valor e depois por naipe:

```java
public class SortByRankThenSuit implements Comparator<Card> {
    @Override
    public int compare(Card firstCard, Card secondCard) {
        int result = firstCard.getRank().value()
            - secondCard.getRank().value();

        if (result != 0) {
            return result;
        }
        return firstCard.getSuit().value()
            - secondCard.getSuit().value();
    }
}
```

Como `Comparator` é uma interface funcional, também pode ser usada com lambda:

```java
myDeck.sort(
    (firstCard, secondCard) ->
        firstCard.getRank().value()
        - secondCard.getRank().value()
);
```

O método static `Comparator.comparing()` extrai uma chave:

```java
myDeck.sort(Comparator.comparing(Card::getRank));
```

O método default `thenComparing()` encadeia critérios:

```java
myDeck.sort(
    Comparator
        .comparing(Card::getRank)
        .thenComparing(Card::getSuit)
);
```

O método default `reversed()` inverte a ordenação:

```java
myDeck.sort(
    Comparator
        .comparing(Card::getRank)
        .reversed()
        .thenComparing(Card::getSuit)
);
```

A fonte também menciona `comparingDouble()`, `comparingLong()`, `thenComparingInt()`, `thenComparingLong()` e `thenComparingDouble()`. As variantes primitivas evitam boxing/unboxing da chave numérica.

## 🧠 O que memorizar

- Uma classe implementa uma interface usando `implements`.
- Se houver `extends` e `implements`, `extends` aparece primeiro.
- Uma classe pode implementar várias interfaces, separadas por vírgulas.
- Uma classe concreta precisa cumprir os métodos abstratos dos contratos.
- No exemplo de `Relatable`, os retornos são `-1`, `0` e `1`.
- A conversão para o tipo concreto permite acessar membros que não existem na interface, mas pode falhar em tempo de execução.
- Adicionar método abstrato a uma interface existente pode quebrar implementações antigas.
- Uma interface nova pode estender a antiga para ampliar o contrato.
- Métodos default fornecem implementação herdável.
- Uma interface filha pode herdar, reabstrair ou sobrescrever um método default.
- Métodos static pertencem à interface e são chamados pelo nome dela.
- Desde Java SE 9, interfaces podem declarar métodos private para reutilização interna.
- `Comparator.comparing()` extrai uma chave, `thenComparing()` encadeia critérios e `reversed()` inverte a ordenação.

## 💻 Exemplos de código

Os exemplos são recortes didáticos baseados na fonte, não um único projeto compilável.

### Exemplo 1 — Implementar e utilizar Relatable

**Arquivo: Relatable.java**

```java
public interface Relatable {
    int isLargerThan(Relatable other);
}
```

**Arquivo: RectanglePlus.java**

```java
public class RectanglePlus implements Relatable {
    private final int width;
    private final int height;

    public RectanglePlus(int width, int height) {
        this.width = width;
        this.height = height;
    }

    private int getArea() {
        return width * height;
    }

    @Override
    public int isLargerThan(Relatable other) {
        if (!(other instanceof RectanglePlus)) {
            throw new IllegalArgumentException(
                "A comparação exige outro RectanglePlus."
            );
        }

        RectanglePlus rectangle = (RectanglePlus) other;
        return Integer.compare(getArea(), rectangle.getArea());
    }
}
```

**Arquivo: Main.java**

```java
public class Main {
    public static void main(String[] args) {
        Relatable first = new RectanglePlus(10, 5);
        Relatable second = new RectanglePlus(4, 4);
        System.out.println(first.isLargerThan(second));
    }
}
```

O uso de `instanceof` e `Integer.compare()` é um complemento didático para validar o tipo e evitar subtrações como comparação. Cada tipo público deve ficar em arquivo próprio.

### Exemplo 2 — Evoluir uma interface com default

**Arquivo: Reportable.java**

```java
public interface Reportable {
    String getName();

    default String getSummary() {
        return "Relatório: " + getName();
    }
}
```

**Arquivo: SalesReport.java**

```java
public class SalesReport implements Reportable {
    @Override
    public String getName() {
        return "Vendas";
    }
}
```

**Trecho de uso dentro de um método:**

```java
Reportable report = new SalesReport();
System.out.println(report.getSummary());
```

A classe fornece `getName()` e herda `getSummary()` da interface.

### Exemplo 3 — Compor critérios de ordenação

**Trecho para uso dentro de um método, com `Card` e `Deck` já definidos:**

```java
myDeck.sort(
    Comparator
        .comparing(Card::getRank)
        .thenComparing(Card::getSuit)
);
```

O trecho depende dos tipos e métodos apresentados na fonte; não é um arquivo independente.

## 🔎 Explicação

### Por que o método recebe Relatable em vez de RectanglePlus?

O contrato define a operação em termos de um tipo comum. Isso permite que classes diferentes declarem a capacidade de comparação. Entretanto, `getArea()` não faz parte de `Relatable`; por isso, o exemplo converte o parâmetro para `RectanglePlus`.

A conversão pressupõe que o objeto seja desse tipo. Uma implementação robusta precisa tratar objetos incompatíveis ou definir um contrato que não dependa de uma classe concreta.

### Por que adicionar um método abstrato pode quebrar compatibilidade?

Uma classe antiga pode implementar todos os métodos abstratos existentes quando foi escrita. Se a interface ganhar outro método abstrato, essa classe deixa de cumprir o contrato quando recompilada. Um método default fornece uma implementação herdável e pode evitar que cada classe antiga precise escrever o novo método.

Isso não elimina conflitos: um novo método default não deve colidir com métodos existentes de outras interfaces implementadas pela classe.

### Diferença entre default e static

- **default:** método de instância; pode ser herdado e chamado por meio de um objeto.
- **static:** pertence à interface e é chamado pelo nome do tipo, sem depender de uma instância.

### Como a interface filha trata um método default?

Se não declarar o método, herda o comportamento. Se declarar apenas a assinatura, torna-o abstrato novamente. Se fornecer outro corpo default, substitui o comportamento herdado para os tipos que implementam a interface filha.

### Como Comparator reduz repetição?

`comparing()` extrai uma chave, `thenComparing()` adiciona critérios de desempate e `reversed()` inverte a ordem. Referências de método, como `Card::getRank`, deixam explícita a propriedade usada na comparação.

## ⚠️ Pontos de atenção

- A conversão `(RectanglePlus) other` pode lançar `ClassCastException` se o objeto não for `RectanglePlus`. O exemplo original pressupõe esse tipo.
- O contrato `Relatable` não define como comparar instâncias de classes diferentes.
- Adicionar método abstrato a uma interface pública utilizada pode exigir alterações nas classes implementadoras.
- Métodos default ajudam na evolução, mas conflitos com outras interfaces ainda precisam ser considerados.
- Métodos static são chamados pelo nome da interface; não são métodos de instância.
- Métodos private de interface servem à reutilização interna, não ao contrato público.
- Os exemplos de `TimeClient` dependem de classes de `java.time` e dos imports correspondentes.
- A fonte apresenta `LocalDate.of(day, month, year)` em `SimpleTimeClient.setDate()`. A API espera `of(year, month, day)`; a ordem exibida na fonte é inconsistente com a assinatura e pode produzir data incorreta ou exceção.
- O exemplo de `SimpleTimeClient` usa `IO.println`, recurso de exemplos Java mais recentes. Considere a versão do ambiente ao reproduzi-lo.
- Os exemplos de `Card`, `PlayingCard` e `StandardDeck` omitem partes das classes; não formam um projeto completo.
- O trecho de `compareTo()` baseado na subtração de hash codes é específico do exemplo, não uma regra geral para comparações.
- Trechos que utilizam `myDeck`, `Card`, `Deck` ou `TimeClient` dependem de declarações apresentadas em outras partes da fonte.
- Em um projeto Java convencional, cada classe ou interface pública deve ficar em arquivo próprio com o mesmo nome.

## 📝 Resumo

Uma classe implementa uma interface com `implements` e assume o compromisso de cumprir seus métodos abstratos. `Relatable` demonstra uma operação comum de comparação, mas a implementação concreta precisa definir o significado de tamanho e tratar corretamente o tipo recebido.

Interfaces existentes podem evoluir com uma nova interface que estende a antiga ou com métodos default. Métodos default fornecem comportamento herdável; métodos static organizam funções auxiliares pertencentes à interface; métodos private, disponíveis desde Java SE 9, permitem compartilhar código interno.

A interface `Comparator` demonstra essa evolução: `comparing()`, `thenComparing()` e `reversed()` permitem compor critérios de ordenação sem criar uma classe para cada combinação.

## 🏋️ Prática

As atividades abaixo são complementos didáticos, não exercícios reproduzidos da página oficial.

1. Crie `Measurable` com `compareSize(Measurable other)`. Defina o significado de tamanho para duas classes diferentes.
2. Implemente a interface em duas classes e explique como evitar conversões inseguras entre tipos.
3. Crie `Notifier` com um método abstrato e um default. Implemente-a em duas classes e demonstre o comportamento herdado.
4. Crie `NotifierPlus` que estenda `Notifier` e sobrescreva o método default. Explique qual implementação será utilizada.
5. Adicione um método static a uma interface utilitária e demonstre a chamada pelo nome da interface.
6. Ordene uma lista de objetos por um atributo numérico com `Comparator.comparing()`.
7. Acrescente um critério de desempate com `thenComparing()` e depois inverta a ordem com `reversed()`.
8. Explique por que adicionar um método default pode ser menos disruptivo do que adicionar um método abstrato a uma interface utilizada.

## 🔄 Revisão

Responda sem consultar a documentação:

1. Qual palavra-chave declara que uma classe implementa uma interface?
2. Em que ordem aparecem `extends` e `implements` na declaração de classe?
3. O que significam `-1`, `0` e `1` no exemplo de `Relatable`?
4. Por que o exemplo converte `other` para `RectanglePlus` antes de chamar `getArea()`?
5. Qual risco existe nessa conversão?
6. Por que adicionar método abstrato pode quebrar classes existentes?
7. Como uma interface filha permite ampliar um contrato gradualmente?
8. O que caracteriza um método default?
9. Quais são as três possibilidades para tratar um método default ao estender uma interface?
10. Qual é a diferença entre método default e método static?
11. Para que servem métodos private em interfaces desde Java SE 9?
12. Como `Comparator.comparing()`, `thenComparing()` e `reversed()` trabalham em conjunto?

## ✅ Checklist

- [ ]  Sei declarar uma classe que implementa uma ou várias interfaces.
- [ ]  Sei explicar o contrato de comparação de `Relatable`.
- [ ]  Entendo por que o exemplo converte `Relatable` para `RectanglePlus`.
- [ ]  Sei identificar o risco de uma conversão incompatível.
- [ ]  Consigo explicar por que adicionar método abstrato pode quebrar implementações.
- [ ]  Sei quando uma interface filha pode ampliar um contrato.
- [ ]  Sei declarar e utilizar um método default.
- [ ]  Sei explicar como uma interface filha herda, reabstrai ou sobrescreve um método default.
- [ ]  Sei declarar e chamar um método static de interface.
- [ ]  Sei a finalidade dos métodos private em interfaces.
- [ ]  Consigo compor critérios com `Comparator.comparing()` e `thenComparing()`.
- [ ]  Sei inverter a ordenação com `reversed()`.

**Fonte oficial:** Implementing an Interface — Dev.java

**Caminho:** Learn Java → Getting to Know the Language → Object Oriented Programming → Interfaces → Implementing an Interface.

**Última atualização informada pela fonte:** 14 de setembro de 2021.

**Observação:** os exemplos reduzidos de `RectanglePlus`, `TimeClient`, `Reportable` e `Comparator` foram organizados para fins didáticos. As atividades e perguntas de revisão são complementos pedagógicos, não exercícios originais da Oracle.

**Validação:** os exemplos foram revisados estruturalmente e os recortes foram identificados. Não foi realizada compilação nem execução neste registro. A inconsistência na ordem dos argumentos de `LocalDate.of` no trecho da fonte foi explicitada acima.