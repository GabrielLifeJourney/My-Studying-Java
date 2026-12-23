# Combining Lambda Expressions

## 🎯 Objetivo

Compreender como combinar comportamentos funcionais por meio dos métodos padrão e dos métodos de fábrica das interfaces `Predicate`, `Consumer` e `Function`. Diferenciar encadeamento (`andThen`) de composição (`compose`) e reconhecer a função identidade.

## 📚 Conceitos

### 1. Métodos padrão em interfaces funcionais

Interfaces funcionais podem declarar métodos padrão além do seu único método abstrato. Esses métodos fornecem operações reutilizáveis para combinar comportamentos sem adicionar outro método abstrato à interface.

No pacote `java.util.function`, métodos como `and`, `or`, `negate`, `andThen` e `compose` permitem montar operações maiores a partir de funções menores.

A vantagem é expressar a intenção do código de forma declarativa, separando cada regra ou etapa.

### 2. Encadeamento de predicados

Um `Predicate<T>` representa um teste que recebe um valor do tipo `T` e retorna `boolean`.

Considere três condições para uma String: não ser nula, não estar vazia e ter menos de cinco caracteres.

Uma única expressão pode representar todas as condições:

```java
Predicate<String> valid =
        text -> text != null && !text.isEmpty() && text.length() < 5;
```

Também é possível separar cada regra e combiná-las:

```java
Predicate<String> nonNull = text -> text != null;
Predicate<String> nonEmpty = text -> !text.isEmpty();
Predicate<String> shorterThan5 = text -> text.length() < 5;

Predicate<String> valid = nonNull.and(nonEmpty).and(shorterThan5);
```

Os principais métodos padrão de `Predicate<T>` são:

- `and(other)`: retorna um predicado verdadeiro quando o predicado atual e o recebido como argumento são verdadeiros.
- `or(other)`: retorna um predicado verdadeiro quando pelo menos um dos dois predicados é verdadeiro.
- `negate()`: retorna um predicado que inverte o resultado do predicado atual.

**Avaliação em curto-circuito:** `and()` não avalia o segundo predicado se o primeiro for falso. `or()` não avalia o segundo se o primeiro for verdadeiro. Isso importa quando uma condição depende de outra.

### 3. Combinando referências de métodos e predicados

Métodos existentes podem ser utilizados como referências de métodos, tornando as regras mais concisas:

```java
Predicate<String> isNull = Objects::isNull;
Predicate<String> isEmpty = String::isEmpty;

Predicate<String> isNullOrEmpty = isNull.or(isEmpty);
Predicate<String> isNotNullNorEmpty = isNullOrEmpty.negate();

Predicate<String> shorterThan5 = text -> text.length() < 5;

Predicate<String> valid =
        isNotNullNorEmpty.and(shorterThan5);
```

A ordem é importante: `isNotNullNorEmpty` é avaliado antes de `shorterThan5`. Como `and()` utiliza curto-circuito, `length()` só é chamado quando a String não é nula nem vazia.

### 4. Métodos de fábrica de Predicate

Além dos métodos padrão de combinação, `Predicate<T>` oferece métodos estáticos de fábrica.

- `Predicate.isEqual(target)`: cria um predicado que compara o valor recebido com o objeto de referência usando igualdade baseada em `Objects.equals`.
- `Predicate.not(predicate)`: cria um predicado que representa a negação do predicado fornecido. Esse método está disponível desde Java 11.

Exemplos:

```java
Predicate<String> isEqualToDuke = Predicate.isEqual("Duke");

Predicate<Collection<String>> isEmpty = Collection::isEmpty;
Predicate<Collection<String>> isNotEmpty = Predicate.not(isEmpty);
```

O método `isEqual` é genérico e pode criar predicados para diferentes tipos de objetos. O método `not` permite negar um predicado sem chamar diretamente `negate()` na instância.

### 5. Encadeamento de consumidores

Um `Consumer<T>` recebe um valor do tipo `T` e executa uma ação, sem retornar resultado. A interface oferece o método padrão `andThen()` para executar dois consumidores em sequência.

```java
Logger logger = Logger.getLogger("MyApplicationLogger");

Consumer<String> log = message -> logger.info(message);
Consumer<String> print = message -> System.out.println(message);

Consumer<String> logAndPrint = log.andThen(print);
```

Quando `logAndPrint.accept(message)` é chamado, primeiro o consumidor `log` é executado e depois `print`.

A ordem é definida: o consumidor original é executado antes do consumidor passado para `andThen()`. Se a primeira ação lançar uma exceção, a segunda não será executada.

### 6. Encadeamento e composição de funções

Uma `Function<T, R>` recebe um valor do tipo `T` e retorna um resultado do tipo `R`.

A interface oferece dois métodos padrão para combinar funções:

- `f1.andThen(f2)`: executa primeiro `f1` e passa seu resultado para `f2`.
- `f2.compose(f1)`: executa primeiro `f1` e passa seu resultado para `f2`.

As duas expressões podem produzir a mesma sequência de processamento. A diferença está em qual função recebe a chamada.

Exemplo:

```java
Function<String, String> trim = String::trim;
Function<String, Integer> length = String::length;

Function<String, Integer> chained = trim.andThen(length);
Function<String, Integer> composed = length.compose(trim);
```

Em ambos os casos, a String é primeiro processada por `trim`; em seguida, o resultado é passado para `length`.

As funções podem ter tipos diferentes, desde que o tipo retornado pela primeira função seja compatível com o tipo de entrada da segunda.

### 7. Função identidade

A interface `Function<T, R>` também oferece o método estático `identity()`, que cria uma função identidade.

Uma função identidade retorna exatamente o valor que recebeu, sem transformá-lo:

```java
Function<String, String> identity = Function.identity();

String result = identity.apply("Java");
System.out.println(result);
```

A função identidade é útil quando uma operação exige uma função, mas nenhum processamento precisa ser realizado. Ela pode ser utilizada com qualquer tipo compatível, pois mantém o tipo de entrada e o de saída iguais.

## 🧠 O que memorizar

- `Predicate<T>` testa uma condição e retorna `boolean`.
- `and()` combina predicados com lógica E; `or()` combina com lógica OU; `negate()` inverte o resultado.
- `Predicate.isEqual(valor)` cria um predicado de igualdade.
- `Predicate.not(predicate)` cria a negação de outro predicado; disponível desde Java 11.
- `and()` e `or()` usam avaliação em curto-circuito.
- `Consumer<T>` executa uma ação sem retornar resultado.
- `Consumer.andThen()` executa primeiro o consumidor atual e depois o consumidor recebido.
- `Function<T, R>` transforma um valor de entrada em um resultado.
- `f1.andThen(f2)` e `f2.compose(f1)` executam primeiro `f1` e depois `f2`.
- `Function.identity()` retorna o próprio valor recebido.

## 💻 Exemplos de código

Os trechos são exemplos independentes. Considere os imports necessários de `java.util.*`, `java.util.function.*` e `java.util.logging.Logger`.

### Exemplo 1 — Validar String com predicados

```java
Predicate<String> nonNull = Objects::nonNull;
Predicate<String> nonEmpty = text -> !text.isEmpty();
Predicate<String> shorterThan5 = text -> text.length() < 5;

Predicate<String> valid =
        nonNull.and(nonEmpty).and(shorterThan5);

System.out.println(valid.test("Java")); // true
System.out.println(valid.test(""));     // false
System.out.println(valid.test(null));   // false
```

### Exemplo 2 — Negar um predicado

```java
Predicate<String> isEmpty = String::isEmpty;
Predicate<String> isNotEmpty = Predicate.not(isEmpty);

System.out.println(isNotEmpty.test("Java")); // true
System.out.println(isNotEmpty.test(""));     // false
```

### Exemplo 3 — Executar dois consumidores em sequência

```java
Consumer<String> printUppercase =
        text -> System.out.println(text.toUpperCase());

Consumer<String> printLength =
        text -> System.out.println(text.length());

Consumer<String> printDetails =
        printUppercase.andThen(printLength);

printDetails.accept("Java");
```

### Exemplo 4 — Encadear e compor funções

```java
Function<String, String> trim = String::trim;
Function<String, Integer> length = String::length;

Function<String, Integer> chained = trim.andThen(length);
Function<String, Integer> composed = length.compose(trim);

System.out.println(chained.apply("  Java  "));  // 4
System.out.println(composed.apply("  Java  ")); // 4
```

### Exemplo 5 — Função identidade

```java
Function<String, String> identity = Function.identity();

String value = identity.apply("Java");
System.out.println(value); // Java
```

## 🔎 Explicação

### Por que separar predicados?

Separar cada condição em um predicado nomeado permite reutilizar regras e comunicar a intenção do código. Em vez de concentrar todas as condições em uma expressão extensa, cada parte possui uma responsabilidade identificável.

### Por que a ordem dos predicados importa?

No exemplo de validação, chamar `length()` antes de verificar se a String é nula causaria `NullPointerException`. Ao utilizar `nonNull.and(nonEmpty).and(shorterThan5)`, o curto-circuito impede que as condições seguintes sejam executadas quando uma anterior já falhou.

### Qual é a diferença entre andThen e compose?

Imagine duas funções: uma remove espaços externos de uma String e outra calcula seu tamanho.

- `trim.andThen(length)`: a chamada começa na função `trim`.
- `length.compose(trim)`: a chamada começa na função `length`, mas `compose` recebe `trim` como etapa anterior.

Ambas executam `trim` antes de `length`. A regra prática é: `andThen` é chamado na primeira função; `compose` é chamado na segunda.

### Por que os tipos precisam ser compatíveis?

Se `f1` retorna um Integer, por exemplo, `f2` precisa aceitar um Integer como entrada. O compilador verifica essa compatibilidade ao construir a função combinada.

## ⚠️ Pontos de atenção

- `Predicate.and()` e `Predicate.or()` usam curto-circuito; a ordem pode ser necessária para evitar operações inválidas.
- `Predicate.not()` foi introduzido no Java 11. Em versões anteriores, utilize `predicate.negate()`.
- `Predicate.isEqual()` utiliza a semântica de igualdade de `Objects.equals`; não confunda com comparação por identidade de referência (`==`).
- `Consumer.andThen()` preserva a ordem. Se o primeiro consumidor lançar uma exceção, o segundo não será executado.
- `Function.andThen()` e `Function.compose()` não invertem a ordem lógica das etapas; apenas mudam o ponto em que a combinação é escrita.
- Os tipos de saída e entrada das funções precisam ser compatíveis.
- `Function.identity()` mantém o mesmo tipo de entrada e saída.
- O texto original apresenta falhas de espaçamento e trechos de sintaxe corrompidos em chamadas como `andThen()` e `compose()`; a notação foi normalizada.
- Os exemplos foram revisados conceitualmente, mas não foram compilados nem executados.

## 📝 Resumo

As interfaces funcionais oferecem métodos padrão e métodos estáticos para combinar comportamentos. Predicados podem ser unidos com `and` e `or`, ou invertidos com `negate` e `not`. Consumidores podem ser encadeados com `andThen`. Funções podem ser encadeadas com `andThen` ou compostas com `compose`, respeitando a compatibilidade de tipos. `Function.identity()` cria uma função que devolve o próprio argumento.

## 🏋️ Prática

Resolva sem copiar os exemplos:

1. Crie três predicados para verificar se uma String não é nula, não está vazia e possui até dez caracteres. Combine-os em um único predicado.
2. Explique por que a verificação de nulidade deve ocorrer antes de chamar `isEmpty()` ou `length()`.
3. Crie um predicado que verifica se uma String é igual a `"Duke"` usando `Predicate.isEqual()`.
4. Dado um predicado `isEmpty`, crie outro que represente sua negação usando `Predicate.not()`. Depois, explique como faria sem esse método.
5. Crie dois consumidores: um que exibe uma String em maiúsculas e outro que exibe seu tamanho. Combine-os com `andThen()`.
6. Crie uma função que remove espaços externos de uma String e outra que retorna seu tamanho. Combine-as usando `andThen()`.
7. Reescreva a combinação anterior utilizando `compose()`. Explique por que o resultado é equivalente.
8. Crie uma função identidade para Integer e demonstre o resultado de sua aplicação.
9. Dê um exemplo de incompatibilidade de tipos entre duas funções que não poderiam ser combinadas diretamente.
10. Explique a diferença entre método padrão e método estático de fábrica nas interfaces funcionais estudadas.

## 🔄 Revisão

1. O que é um `Predicate<T>` e qual é seu tipo de retorno?
2. Qual é a diferença entre `and()`, `or()` e `negate()`?
3. O que significa avaliação em curto-circuito?
4. Por que a ordem dos predicados é importante ao validar uma referência que pode ser nula?
5. Para que servem `Predicate.isEqual()` e `Predicate.not()`?
6. Qual é a função de `Consumer.andThen()`?
7. O que acontece se o primeiro consumidor lançar uma exceção?
8. Qual é a diferença de escrita entre `f1.andThen(f2)` e `f2.compose(f1)`?
9. Qual condição de tipos deve ser respeitada ao combinar funções?
10. O que faz `Function.identity()`?

## ✅ Checklist

- [ ]  Sei explicar o papel dos métodos padrão em interfaces funcionais.
- [ ]  Sei combinar predicados com `and()` e `or()`.
- [ ]  Sei inverter predicados com `negate()` e `Predicate.not()`.
- [ ]  Entendo a avaliação em curto-circuito e sua importância para evitar erros.
- [ ]  Sei criar predicados com `Predicate.isEqual()`.
- [ ]  Sei encadear consumidores com `andThen()`.
- [ ]  Diferencio `Function.andThen()` de `Function.compose()`.
- [ ]  Verifico a compatibilidade entre os tipos de entrada e saída das funções.
- [ ]  Sei utilizar `Function.identity()`.
- [ ]  Consigo explicar e implementar combinações sem depender dos exemplos prontos.

**Fonte oficial:** Combining Lambda Expressions — Dev.java

**Caminho:** Learn Java → Getting to Know the Language → Generics, Lambda, and Pattern Matching → Lambda Expressions → Combining Lambda Expressions.

**Última atualização da fonte:** 26 de outubro de 2021.

**Observação editorial:** conteúdo organizado a partir do texto fornecido. Foram corrigidas falhas evidentes de tradução, espaçamento e sintaxe. As explicações sobre curto-circuito, compatibilidade de tipos, exceções e exemplos adicionais são complementos didáticos.

**Validação:** revisão conceitual e organização documental. Não houve compilação nem execução dos exemplos.