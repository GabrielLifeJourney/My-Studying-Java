# Using Lambda Expressions in Your Application

## 🎯 Objetivo

Aplicar expressões lambda por meio das interfaces funcionais do pacote `java.util.function`. Reconhecer as quatro categorias fundamentais, suas variantes com dois argumentos, versões especializadas para primitivos e integração com o Collections Framework.

## 📚 Conceitos

### 1. java.util.function

Introduzido no Java 8 e incluído no módulo `java.base`, esse pacote reúne interfaces funcionais amplamente utilizadas no JDK, especialmente em Collections e Streams.

Quatro categorias fundamentais:

- **Supplier<T>:** não recebe argumentos e retorna um valor.
- **Consumer<T>:** recebe um argumento e não retorna resultado.
- **Predicate<T>:** recebe um argumento e retorna `boolean`.
- **Function<T, R>:** recebe T e retorna R.

### 2. Supplier<T>

Seu método abstrato é `get()`: não recebe parâmetros e retorna T.

```java
@FunctionalInterface
public interface Supplier<T> {
    T get();
}

Supplier<String> greeting = () -> "Hello Duke!";
System.out.println(greeting.get());
```

Uma lambda pode capturar uma variável externa efetivamente final:

```java
Random random = new Random(314L);
Supplier<Integer> newRandom = () -> random.nextInt(10);
System.out.println(newRandom.get());
```

### 3. Suppliers especializados

`Supplier<Integer>` pode envolver boxing (int para Integer) e unboxing (Integer para int). Para evitar essas conversões em operações com primitivos, existem:

| Interface | Método | Retorno |
| --- | --- | --- |
| BooleanSupplier | getAsBoolean() | boolean |
| IntSupplier | getAsInt() | int |
| LongSupplier | getAsLong() | long |
| DoubleSupplier | getAsDouble() | double |

```java
Random random = new Random(314L);
IntSupplier nextRandom = () -> random.nextInt();
int value = nextRandom.getAsInt();
```

### 4. Consumer<T> e BiConsumer<T, U>

`Consumer<T>` recebe um argumento e retorna `void`. Método: `accept(T t)`.

```java
@FunctionalInterface
public interface Consumer<T> {
    void accept(T t);
}

Consumer<String> printer = text -> System.out.println(text);
printer.accept("Java");
```

Versões especializadas: `IntConsumer`, `LongConsumer` e `DoubleConsumer`.

`BiConsumer<T, U>` recebe dois argumentos e retorna void. Método: `accept(T t, U u)`.

```java
BiConsumer<Random, Integer> randomPrinter =
        (random, amount) -> {
            for (int i = 0; i < amount; i++) {
                System.out.println(random.nextInt());
            }
        };
randomPrinter.accept(new Random(314L), 5);
```

Variantes especializadas: `ObjIntConsumer<T>`, `ObjLongConsumer<T>` e `ObjDoubleConsumer<T>`.

### 5. Consumer com Iterable.forEach()

`Iterable.forEach()` recebe um Consumer e aplica sua ação a todos os elementos:

```java
List<String> words = List.of("Java", "Lambda", "JDK");
words.forEach(text -> System.out.println(text));
```

A estrutura realiza a iteração; a lambda define a ação para cada elemento.

### 6. Predicate<T> e BiPredicate<T, U>

`Predicate<T>` recebe um argumento e retorna boolean. Método: `test(T t)`.

```java
@FunctionalInterface
public interface Predicate<T> {
    boolean test(T t);
}

Predicate<String> length3 = text -> text.length() == 3;
System.out.println(length3.test("Java"));
```

Versões especializadas: `IntPredicate`, `LongPredicate` e `DoublePredicate`. O método continua sendo `test()`.

```java
IntPredicate greaterThan10 = number -> number > 10;
System.out.println(greaterThan10.test(12));
```

`BiPredicate<T, U>` testa dois argumentos e retorna boolean:

```java
BiPredicate<String, Integer> hasLength =
        (word, length) -> word.length() == length;
System.out.println(hasLength.test("Java", 4));
```

A fonte informa que não existe versão especializada de BiPredicate para primitivos.

### 7. Predicate com Collection.removeIf()

`removeIf()` recebe um Predicate e remove elementos cujo teste retorna true.

```java
List<String> words = new ArrayList<>(
        List.of("one", "two", "three", "four", "five")
);
Predicate<String> evenLength = word -> word.length() % 2 == 0;
words.removeIf(evenLength);
System.out.println(words); // [one, two, three]
```

O método modifica a coleção. Não funciona diretamente em listas não modificáveis, como as produzidas por `List.of()`. `Arrays.asList()` permite substituir elementos existentes, mas não adicionar nem remover elementos.

### 8. Function<T, R> e funções especializadas

`Function<T, R>` recebe T e retorna R. Método: `apply(T t)`.

```java
@FunctionalInterface
public interface Function<T, R> {
    R apply(T t);
}

Function<String, Integer> toLength = text -> text.length();
int length = toLength.apply("Java");
```

O retorno `int` de `length()` é convertido para `Integer` para atender ao tipo da Function e depois convertido novamente para `int` na atribuição.

A fonte organiza as funções especializadas considerando quatro tipos de entrada e saída: T, `int`, `long` e `double`.

| Entrada | Retorno T | Retorno int | Retorno long | Retorno double |
| --- | --- | --- | --- | --- |
| T | UnaryOperator<T> | ToIntFunction<T> | ToLongFunction<T> | ToDoubleFunction<T> |
| int | IntFunction<T> | IntUnaryOperator | IntToLongFunction | IntToDoubleFunction |
| long | LongFunction<T> | LongToIntFunction | LongUnaryOperator | LongToDoubleFunction |
| double | DoubleFunction<T> | DoubleToIntFunction | DoubleToLongFunction | DoubleUnaryOperator |

Os métodos abstratos seguem o tipo retornado: `apply()`, `applyAsInt()`, `applyAsLong()` e `applyAsDouble()`.

### 9. UnaryOperator<T> com List.replaceAll()

`UnaryOperator<T>` estende `Function<T, T>`: recebe e retorna o mesmo tipo. `List.replaceAll()` recebe esse operador e transforma os elementos sem alterar o tipo da lista.

```java
List<String> words = Arrays.asList("one", "two", "three");
UnaryOperator<String> uppercase = word -> word.toUpperCase();
words.replaceAll(uppercase);
System.out.println(words); // [ONE, TWO, THREE]
```

A lista de `Arrays.asList()` permite substituir elementos existentes; a operação não exige alterar seu tamanho.

### 10. BiFunction<T, U, R> e BinaryOperator<T>

`BiFunction<T, U, R>` recebe dois argumentos e retorna R. Método: `apply(T t, U u)`.

```java
BiFunction<String, String, Integer> findWord =
        (word, sentence) -> sentence.indexOf(word);
int position = findWord.apply("Java", "Studying Java");
```

`BinaryOperator<T>` estende `BiFunction<T, T, T>`: recebe dois valores do mesmo tipo e retorna esse tipo. A fonte também cita `IntBinaryOperator`, `LongBinaryOperator`, `DoubleBinaryOperator`, `ToIntBiFunction<T, U>`, `ToLongBiFunction<T, U>` e `ToDoubleBiFunction<T, U>`.

## 🧠 O que memorizar

- Supplier: zero argumentos, retorna valor; `get()`.
- Consumer: recebe valor, retorna void; `accept()`.
- Predicate: recebe valor, retorna boolean; `test()`.
- Function: recebe T, retorna R; `apply()`.
- Variantes Bi recebem dois argumentos.
- Interfaces especializadas trabalham com primitivos e evitam boxing/unboxing.
- UnaryOperator recebe e retorna o mesmo tipo; BinaryOperator recebe dois valores e retorna esse tipo.
- `forEach()` recebe Consumer; `removeIf()` recebe Predicate; `replaceAll()` recebe UnaryOperator.
- `List.of()` não permite modificações; `Arrays.asList()` permite substituição, mas não alteração de tamanho.

## 💻 Exemplos de código

Os trechos são independentes e não formam um único programa compilável. Inclua os imports necessários, como `java.util.*` e `java.util.function.*`.

### Exemplo 1 — Supplier e IntSupplier

```java
Supplier<String> greeting = () -> "Hello";
System.out.println(greeting.get());

IntSupplier number = () -> new Random().nextInt(10);
System.out.println(number.getAsInt());
```

### Exemplo 2 — Consumer e BiConsumer

```java
Consumer<String> printer = text -> System.out.println(text);
printer.accept("Java");

BiConsumer<String, Integer> repeat = (text, amount) -> {
    for (int i = 0; i < amount; i++) {
        System.out.println(text);
    }
};
repeat.accept("Lambda", 3);
```

### Exemplo 3 — Predicate e BiPredicate

```java
Predicate<Integer> positive = number -> number > 0;
System.out.println(positive.test(10));

BiPredicate<String, Integer> hasLength =
        (text, length) -> text.length() == length;
System.out.println(hasLength.test("Java", 4));
```

### Exemplo 4 — Function e UnaryOperator

```java
Function<String, Integer> length = text -> text.length();
System.out.println(length.apply("Java"));

UnaryOperator<String> uppercase = text -> text.toUpperCase();
System.out.println(uppercase.apply("java"));
```

### Exemplo 5 — Operações em coleção

```java
List<String> words = new ArrayList<>(List.of("one", "two", "three", "four"));
words.forEach(System.out::println);
words.replaceAll(String::toUpperCase);
words.removeIf(word -> word.length() == 3);
System.out.println(words);
```

## 🔎 Explicação

### Por que existem tantas interfaces?

As quatro categorias representam formatos diferentes de operação. Variantes Bi cobrem dois argumentos; versões especializadas atendem combinações com tipos primitivos. Assim, APIs recebem comportamentos com contratos claros.

### Quando usar uma versão especializada?

Quando a operação trabalha com primitivos e evitar boxing/unboxing for relevante. A fonte observa que esse custo pode ser pequeno diante de operações como acesso a banco ou serviços remotos; portanto, não se deve presumir ganho perceptível em todo cenário.

### Supplier versus Consumer

Supplier não recebe argumentos e retorna valor. Consumer recebe argumento e não retorna resultado.

### Predicate versus Function

Predicate testa uma condição e retorna boolean. Function transforma um valor e pode retornar outro tipo.

### UnaryOperator versus Function

UnaryOperator exige que entrada e retorno tenham o mesmo tipo. Function permite tipos diferentes.

### Por que a mutabilidade da lista importa?

`removeIf()` remove elementos e `replaceAll()` substitui elementos. A implementação concreta da lista determina quais operações são permitidas.

## ⚠️ Pontos de atenção

- Boxing converte um primitivo em wrapper; unboxing extrai o primitivo do wrapper.
- Não presuma que boxing sempre represente gargalo relevante.
- Supplier<Integer> e IntSupplier têm métodos e tipos de retorno diferentes.
- Consumer retorna void; Predicate retorna boolean.
- A fonte informa que BiPredicate não possui versão especializada para primitivos.
- `removeIf()` não funciona em coleções que não permitem remoção.
- `Arrays.asList()` permite substituição, mas não adição ou remoção.
- `replaceAll()` transforma elementos sem alterar o tipo da lista.
- Na matriz de funções, a linha representa o tipo de entrada e a coluna o tipo de retorno.
- O texto fornecido apresenta falhas de tradução e formatação, inclusive trechos corrompidos na conclusão. A nomenclatura foi normalizada para `UnaryOperator<T>` e `BinaryOperator<T>`; termos corrompidos como `std::vector` e `std::string` não pertencem a essa API Java.
- Os exemplos foram revisados conceitualmente, mas não foram compilados nem executados.

## 📝 Resumo

O pacote `java.util.function` reúne interfaces para fornecer, consumir, testar e transformar valores. Supplier, Consumer, Predicate e Function são as quatro categorias centrais. Variantes Bi recebem dois argumentos; versões especializadas trabalham com primitivos para evitar boxing/unboxing. UnaryOperator e BinaryOperator preservam o tipo dos valores. No Collections Framework, essas interfaces são utilizadas por `forEach()`, `removeIf()` e `replaceAll()`.

## 🏋️ Prática

Atividades didáticas complementares elaboradas a partir da fonte. Resolva sem consultar soluções.

1. Crie um Supplier<String> e invoque get().
2. Compare Supplier<Integer> e IntSupplier, identificando retorno e método.
3. Crie um Consumer<Integer> que imprima o dobro do valor.
4. Crie um BiConsumer<String, Integer> que repita uma mensagem.
5. Crie um Predicate<String> que teste se o texto possui mais de cinco caracteres.
6. Crie um BiPredicate<String, Integer> que compare o tamanho de uma palavra com um número.
7. Crie uma Function<String, Integer> que retorne o tamanho do texto e explique boxing/unboxing.
8. Crie um UnaryOperator<String> que converta o texto para maiúsculas.
9. Use forEach(), replaceAll() e removeIf() em uma lista modificável. Identifique a interface recebida por cada método.
10. Explique por que removeIf() não deve ser aplicado diretamente a uma lista de List.of().
11. Na matriz, identifique a interface que recebe long e retorna double.
12. Explique a diferença entre UnaryOperator<T> e BinaryOperator<T>.

## 🔄 Revisão

Responda sem consultar a documentação:

1. Qual é a finalidade de java.util.function?
2. Quais são as quatro categorias fundamentais?
3. Qual método pertence a Supplier? E a IntSupplier?
4. Explique boxing e unboxing.
5. Quais são as versões especializadas de Supplier?
6. Diferencie Consumer e BiConsumer.
7. O que Iterable.forEach() faz com um Consumer?
8. Qual método pertence a Predicate?
9. Diferencie Predicate e BiPredicate.
10. Quando removeIf() remove um elemento?
11. Por que Arrays.asList() não permite remoção?
12. Qual método pertence a Function?
13. O que caracteriza UnaryOperator?
14. Como interpretar a matriz de funções especializadas?
15. Diferencie UnaryOperator e BinaryOperator.
16. Qual interface é utilizada por forEach(), removeIf() e replaceAll()?

## ✅ Checklist

- [ ]  Sei explicar as quatro categorias fundamentais.
- [ ]  Sei implementar Supplier, Consumer, Predicate e Function.
- [ ]  Sei diferenciar as variantes Bi.
- [ ]  Entendo boxing e unboxing.
- [ ]  Reconheço as versões especializadas para tipos primitivos.
- [ ]  Sei interpretar a matriz de funções especializadas.
- [ ]  Diferencio UnaryOperator e BinaryOperator.
- [ ]  Sei qual interface é recebida por forEach(), removeIf() e replaceAll().
- [ ]  Sei distinguir listas não modificáveis de listas que permitem substituição ou remoção.

**Fonte oficial:** Using Lambda Expressions in Your Application — Dev.java

**Caminho:** Learn Java → Getting to Know the Language → Generics, Lambda, and Pattern Matching → Lambda Expressions → Using Lambda Expressions in Your Application.

**Última atualização informada pela fonte:** 26 de outubro de 2021.

**Observação editorial:** conteúdo organizado a partir do texto fornecido. Foram corrigidas falhas evidentes de tradução, espaçamento e nomenclatura. Exemplos adicionais, explicações, prática e revisão são complementos didáticos.

**Validação:** revisão conceitual e organização documental. Não houve compilação nem execução dos exemplos.