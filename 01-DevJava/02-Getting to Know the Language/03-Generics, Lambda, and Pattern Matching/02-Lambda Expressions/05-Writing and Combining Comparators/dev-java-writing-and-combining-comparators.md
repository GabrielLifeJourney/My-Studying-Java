# Writing and Combining Comparators

## 🎯 Objetivo

Compreender como implementar, criar, combinar e personalizar comparadores com a API `Comparator<T>`, utilizando expressões lambda, referências de métodos e métodos de fábrica. Aprender a ordenar por múltiplos critérios, utilizar comparadores especializados, inverter a ordem e tratar valores `null`.

## 📚 Conceitos

### 1. Comparator como interface funcional

`Comparator<T>` é uma interface funcional porque possui um único método abstrato:

```java
@FunctionalInterface
public interface Comparator<T> {
    int compare(T o1, T o2);
}
```

O contrato de `compare(o1, o2)` estabelece:

- Retorno negativo: `o1` deve vir antes de `o2`.
- Retorno positivo: `o1` deve vir depois de `o2`.
- Retorno zero: os elementos são equivalentes para os critérios de ordenação.
- A comparação invertida deve produzir sinais opostos: `compare(o1, o2)` e `compare(o2, o1)`.

O contrato não exige estritamente que objetos considerados iguais por `equals()` retornem zero na comparação. Ainda assim, manter consistência entre igualdade e ordenação costuma ser importante para evitar comportamentos surpreendentes em estruturas ordenadas.

### 2. Implementando Comparator com lambda

Uma comparação de inteiros em ordem natural pode ser expressa com lambda:

```java
Comparator<Integer> comparator =
        (i1, i2) -> Integer.compare(i1, i2);
```

Como a lambda apenas encaminha os argumentos para um método estático existente, também pode ser escrita como referência de método:

```java
Comparator<Integer> comparator = Integer::compare;
```

Evite implementar a comparação por subtração, como `i1 - i2`. A subtração pode sofrer overflow e produzir um sinal incorreto em valores extremos. Utilize `Integer.compare(i1, i2)`.

### 3. Método de fábrica Comparator.comparing()

Considere ordenar Strings pelo comprimento. Uma implementação direta seria:

```java
Comparator<String> byLength =
        (s1, s2) -> Integer.compare(s1.length(), s2.length());
```

A lógica pode ser entendida como a extração de uma chave de cada objeto e a comparação dessas chaves. A API oferece o método estático `Comparator.comparing()` para esse padrão:

```java
Comparator<String> byLength =
        Comparator.comparing(String::length);
```

O método recebe uma função extratora de chave. O tipo retornado pela função precisa implementar `Comparable`, pois as chaves serão comparadas pela sua ordem natural.

Exemplo com uma classe `User` que possui o método `getName()`:

```java
List<User> users = ...;

Comparator<User> byName =
        Comparator.comparing(User::getName);

users.sort(byName);
```

### 4. Encadeamento de comparadores

Quando o primeiro critério não diferencia dois elementos — isto é, retorna zero — um segundo critério pode desempatar a ordenação.

```java
Comparator<User> byLastName =
        Comparator.comparing(User::getLastName);

Comparator<User> byFirstName =
        Comparator.comparing(User::getFirstName);

Comparator<User> byLastNameThenFirstName =
        byLastName.thenComparing(byFirstName);
```

A ordem é determinada pelo encadeamento: primeiro sobrenome; se houver empate, nome.

Também é possível escrever a composição diretamente:

```java
Comparator<User> byLastNameThenFirstName =
        Comparator.comparing(User::getLastName)
                  .thenComparing(User::getFirstName);
```

**Regra de leitura:** em `A.thenComparing(B)`, o comparador A é aplicado primeiro. B só é utilizado quando A retorna zero.

### 5. Comparadores especializados para tipos primitivos

Quando a chave extraída é primitiva, os métodos genéricos podem envolver boxing para transformar o valor em um objeto wrapper. Para evitar essa conversão desnecessária, a API disponibiliza métodos especializados:

- `Comparator.comparingInt(ToIntFunction<T>)`
- `Comparator.comparingLong(ToLongFunction<T>)`
- `Comparator.comparingDouble(ToDoubleFunction<T>)`

Há métodos correspondentes para encadeamento:

- `thenComparingInt(ToIntFunction<T>)`
- `thenComparingLong(ToLongFunction<T>)`
- `thenComparingDouble(ToDoubleFunction<T>)`

Exemplo:

```java
Comparator<User> byAge =
        Comparator.comparingInt(User::getAge);
```

Esses métodos permitem extrair diretamente uma chave primitiva, evitando boxing/unboxing nessa etapa da comparação.

### 6. Ordem natural: Comparable e Comparator.naturalOrder()

A interface `Comparable<T>` define o método:

```java
int compareTo(T other);
```

Uma classe que implementa `Comparable` define sua própria ordem natural. Entre os exemplos comuns estão `Integer`, `Long`, `String` e classes de data e hora.

A fábrica `Comparator.naturalOrder()` cria um comparador que utiliza essa ordem natural:

```java
Comparator<String> natural =
        Comparator.naturalOrder();
```

Ele é útil como critério secundário:

```java
Comparator<String> byLengthThenAlphabetically =
        Comparator.comparing(String::length)
                  .thenComparing(Comparator.naturalOrder());

List<String> strings =
        Arrays.asList("one", "two", "three", "four", "five");

strings.sort(byLengthThenAlphabetically);
System.out.println(strings);
```

Resultado:

```
[one, two, five, four, three]
```

### 7. Invertendo a ordenação com reversed()

O método `List.sort()`, disponível desde Java 8, recebe um comparador. Para inverter a ordenação definida por um comparador, utilize `reversed()`:

```java
strings.sort(byLengthThenAlphabetically.reversed());
System.out.println(strings);
```

Resultado:

```
[three, four, five, two, one]
```

`reversed()` retorna um comparador com a ordem invertida; não altera a lógica original do comparador.

### 8. Tratamento de valores null

Comparar valores `null` sem uma regra específica pode provocar `NullPointerException`. A API oferece duas fábricas:

- `Comparator.nullsFirst(comparator)`: posiciona valores nulos antes dos não nulos.
- `Comparator.nullsLast(comparator)`: posiciona valores nulos depois dos não nulos.

Exemplo: valores não nulos em ordem natural e nulos no final.

```java
Comparator<Integer> naturalOrder =
        Comparator.naturalOrder();

Comparator<Integer> naturalOrderNullsLast =
        Comparator.nullsLast(naturalOrder);
```

Aplicação:

```java
List<String> strings =
        Arrays.asList("one", null, "two", "three",
                      null, null, "four", "five");

Comparator<String> naturalNullsLast =
        Comparator.nullsLast(Comparator.naturalOrder());

strings.sort(naturalNullsLast);
System.out.println(strings);
```

Resultado:

```
[five, four, one, three, two, null, null, null]
```

A fábrica externa define a política para valores nulos; o comparador recebido define como os valores não nulos serão comparados.

## 🧠 O que memorizar

- `Comparator<T>` compara dois objetos e retorna um inteiro negativo, zero ou positivo.
- `Integer.compare(a, b)` é preferível a `a - b`.
- `Comparator.comparing(chave)` cria um comparador a partir de uma função extratora.
- `thenComparing()` adiciona um critério de desempate, mantendo a ordem dos critérios encadeados.
- `comparingInt()`, `comparingLong()` e `comparingDouble()` trabalham com extratores primitivos.
- `Comparable<T>` define a ordem natural por meio de `compareTo()`.
- `Comparator.naturalOrder()` utiliza a ordem natural.
- `reversed()` inverte a ordenação.
- `nullsFirst()` e `nullsLast()` definem onde os valores nulos aparecem.

## 💻 Exemplos de código

Os trechos abaixo são independentes. Considere os imports de `java.util.*`. Os exemplos com `User` pressupõem uma classe que disponibiliza os métodos `getName()`, `getFirstName()`, `getLastName()` e `getAge()`, com tipos de retorno compatíveis.

### Exemplo 1 — Comparador por comprimento

```java
Comparator<String> byLength =
        Comparator.comparingInt(String::length);

List<String> words =
        Arrays.asList("Java", "API", "Lambda");

words.sort(byLength);
System.out.println(words);
```

### Exemplo 2 — Dois critérios de ordenação

```java
Comparator<User> byName =
        Comparator.comparing(User::getLastName)
                  .thenComparing(User::getFirstName);

users.sort(byName);
```

### Exemplo 3 — Nulos no início

```java
Comparator<Integer> nullsFirst =
        Comparator.nullsFirst(Comparator.naturalOrder());

List<Integer> values =
        Arrays.asList(8, null, 3, 1, null);

values.sort(nullsFirst);
System.out.println(values);
```

### Exemplo 4 — Inverter a ordem

```java
values.sort(nullsFirst.reversed());
System.out.println(values);
```

A inversão também inverte a posição relativa dos valores nulos, pois o comparador inteiro é invertido.

## 🔎 Explicação

### Por que Comparator é uma interface funcional?

Porque possui apenas um método abstrato, `compare(T, T)`. Uma lambda ou referência de método pode fornecer a implementação desse método.

### Como Comparator.comparing() sabe o que comparar?

A função recebida extrai uma chave de cada objeto. O comparador compara essas chaves, que precisam possuir uma ordem natural compatível com `Comparable`.

### Quando o segundo critério é aplicado?

Somente quando o comparador anterior retorna zero. Portanto, a sequência de chamadas a `thenComparing()` determina a prioridade dos critérios.

### Qual a diferença entre Comparable e Comparator?

- `Comparable`: a própria classe implementa `compareTo()` e define sua ordem natural.
- `Comparator`: um objeto separado define uma estratégia de comparação, permitindo múltiplas ordenações para o mesmo tipo.

### Por que existem métodos especializados?

Para extrair chaves primitivas sem precisar convertê-las em objetos wrapper por boxing. Isso pode reduzir conversões e custos associados em comparações repetidas.

## ⚠️ Pontos de atenção

- Não use subtração para implementar comparadores numéricos; overflow pode quebrar o contrato.
- Em `a.thenComparing(b)`, A é o critério principal e B é o desempate.
- O texto-fonte contém uma inconsistência: após declarar `byLastNameThenFirstName = byLastName.thenComparing(byFirstName)`, afirma que a comparação começa por `byFirstName`. O código efetivamente compara primeiro por sobrenome e depois por nome; a documentação segue o comportamento real do código.
- `Comparator.comparing()` exige que a chave extraída seja comparável, salvo quando se utiliza uma sobrecarga que recebe um comparador explícito.
- `nullsFirst()` e `nullsLast()` tratam a posição dos valores nulos; não tornam automaticamente seguros os métodos chamados dentro da função extratora para objetos não nulos.
- `reversed()` inverte a ordem completa do comparador, inclusive a política relativa de nulos.
- Os métodos especializados evitam boxing da chave primitiva, mas isso não significa que toda a operação de ordenação esteja livre de qualquer custo adicional.
- Os exemplos foram revisados conceitualmente; não foram compilados nem executados.

## 📝 Resumo

A API `Comparator` permite criar estratégias de ordenação por lambda, referências de métodos e fábricas como `comparing()`. Comparadores podem ser encadeados para aplicar critérios secundários, especializados para chaves primitivas, invertidos com `reversed()` e configurados para posicionar valores nulos com `nullsFirst()` ou `nullsLast()`. A distinção central é entre a ordem natural definida por `Comparable` e estratégias externas definidas por `Comparator`.

## 🏋️ Prática

Resolva sem copiar os exemplos:

1. Implemente um `Comparator<Integer>` usando lambda e explique o significado dos três sinais de retorno.
2. Reescreva esse comparador usando `Integer::compare`. Por que não deve usar subtração?
3. Crie um comparador de Strings por comprimento usando `Comparator.comparing()`.
4. Reescreva o exercício anterior com `comparingInt()`. Qual é a diferença na chave extraída?
5. Considerando uma classe `User`, ordene primeiro por sobrenome e depois por nome.
6. Inverta o comparador do exercício anterior. Explique o efeito de `reversed()`.
7. Ordene uma lista de inteiros com valores nulos no final, usando `nullsLast()`.
8. Modifique a regra para colocar nulos no início, usando `nullsFirst()`.
9. Explique a diferença entre implementar `Comparable` em uma classe e fornecer um `Comparator` externo.
10. Identifique um caso em que dois objetos diferentes podem retornar zero em `compare()` e explique o que isso significa para a ordenação.

## 🔄 Revisão

1. Qual é o único método abstrato de `Comparator<T>`?
2. O que significam os retornos negativo, zero e positivo?
3. Por que `Integer.compare()` é mais seguro que subtrair dois inteiros?
4. O que a função passada para `Comparator.comparing()` deve retornar?
5. Qual é a prioridade de comparação em `a.thenComparing(b)`?
6. Para que servem `comparingInt()`, `comparingLong()` e `comparingDouble()`?
7. Qual é a responsabilidade de `Comparable<T>`?
8. O que `Comparator.naturalOrder()` faz?
9. Qual é o efeito de `reversed()`?
10. Qual é a diferença entre `nullsFirst()` e `nullsLast()`?

## ✅ Checklist

- [ ]  Sei explicar o contrato de `Comparator<T>`.
- [ ]  Consigo implementar um comparador com lambda e referência de método.
- [ ]  Sei por que não devo comparar inteiros por subtração.
- [ ]  Consigo criar comparadores com `Comparator.comparing()`.
- [ ]  Sei encadear critérios e identificar sua prioridade.
- [ ]  Entendo quando utilizar comparadores especializados para primitivos.
- [ ]  Diferencio `Comparable` de `Comparator`.
- [ ]  Consigo utilizar `naturalOrder()` e `reversed()`.
- [ ]  Sei tratar valores nulos com `nullsFirst()` e `nullsLast()`.
- [ ]  Consigo explicar e implementar uma ordenação com múltiplos critérios sem depender de um exemplo pronto.

**Fonte oficial:** Writing and Combining Comparators — Dev.java

**Caminho:** Learn Java → Getting to Know the Language → Generics, Lambda, and Pattern Matching → Lambda Expressions → Writing and Combining Comparators.

**Última atualização da fonte:** 24 de fevereiro de 2023.

**Observação editorial:** conteúdo organizado a partir do material fornecido. Foram corrigidas falhas de tradução, espaçamento e nomenclatura. A inconsistência na explicação da prioridade de `thenComparing()` foi identificada e explicitada em Pontos de atenção. Explicações, exemplos adicionais, prática e revisão são complementos didáticos.

**Validação:** revisão conceitual e organização documental. Não houve compilação nem execução dos exemplos.