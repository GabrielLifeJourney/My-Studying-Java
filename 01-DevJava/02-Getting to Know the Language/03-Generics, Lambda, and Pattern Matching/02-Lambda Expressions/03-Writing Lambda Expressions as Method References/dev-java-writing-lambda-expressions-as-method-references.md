# Writing Lambda Expressions as Method References

## 🎯 Objetivo

Compreender como substituir expressões lambda que apenas encaminham chamadas por referências de métodos ou construtores. Identificar as quatro categorias e interpretar sua relação com a interface funcional de destino.

## 📚 Conceitos

### 1. Lambda e referência de método

Uma lambda implementa o único método abstrato de uma interface funcional. Quando seu corpo apenas chama um método existente, pode ser representada por uma referência de método usando `::`.

```java
Consumer<String> printer = text -> System.out.println(text);
Consumer<String> printer = System.out::println;
```

A referência fornece o comportamento funcional; a chamada ocorre quando a interface é utilizada.

### 2. As quatro categorias

- **Estática:** `Tipo::metodoEstatico`. Referencia um método estático.
- **Vinculada (bound):** `objeto::metodo`. O objeto receptor já está definido.
- **Não vinculada (unbound):** `Tipo::metodoDeInstancia`. O objeto receptor será fornecido como argumento funcional.
- **Construtor:** `Tipo::new`. Referencia um construtor.

### 3. Referências a métodos estáticos

A lambda que encaminha argumentos a um método estático pode ser simplificada:

```java
DoubleUnaryOperator sqrt = value -> Math.sqrt(value);
DoubleUnaryOperator sqrt = Math::sqrt;

IntBinaryOperator max = (a, b) -> Integer.max(a, b);
IntBinaryOperator max = Integer::max;
```

Forma geral: `Tipo::metodoEstatico`.

### 4. Referências a métodos não vinculadas

O tipo identifica o método de instância, mas não informa o objeto receptor. Esse objeto é recebido como argumento funcional.

```java
Function<String, Integer> toLength = text -> text.length();
Function<String, Integer> toLength = String::length;
```

Embora `String::length` pareça uma chamada estática, `length()` é um método de instância. O argumento String da função fornece o objeto receptor.

Outro exemplo:

```java
Function<User, String> getName = user -> user.getName();
Function<User, String> getName = User::getName;
```

A forma geral é `Tipo::metodoDeInstancia`.

### 5. Métodos de instância que recebem argumentos

Em uma referência não vinculada, o primeiro argumento funcional é o objeto receptor; os argumentos seguintes são encaminhados ao método.

```java
BiFunction<String, String, Integer> indexOf =
        (sentence, word) -> sentence.indexOf(word);

BiFunction<String, String, Integer> indexOf = String::indexOf;
```

O primeiro String é o objeto no qual `indexOf()` será chamado; o segundo é o argumento do método. Observe os tipos e a ordem dos parâmetros para reconstruir a lambda.

### 6. Referências a métodos vinculadas

O objeto receptor aparece na própria referência:

```java
Consumer<String> printer = System.out::println;
```

`System.out` já identifica o objeto no qual `println()` será chamado. Compare com `User::getName`: nessa referência não vinculada, o objeto User é fornecido como argumento quando a função é aplicada.

Forma geral: `expressao::metodoDeInstancia`, em que a expressão retorna o objeto receptor.

### 7. Referências a construtores

Uma referência a construtor utiliza `::new`:

```java
Supplier<List<String>> newList = () -> new ArrayList<>();
Supplier<List<String>> newList = ArrayList::new;
```

O tipo funcional de destino determina os parâmetros e o construtor compatível. O diamond pode ser omitido quando o tipo genérico é inferido; também é possível explicitar o tipo:

```java
Supplier<List<String>> newList = ArrayList<String>::new;
```

A mesma referência textual pode representar construtores diferentes conforme a interface funcional:

```java
Supplier<List<String>> emptyList = ArrayList::new;
Function<Integer, List<String>> listWithCapacity = ArrayList::new;
```

A primeira não fornece argumentos e seleciona o construtor sem argumentos; a segunda fornece um Integer e pode selecionar o construtor que recebe a capacidade inicial.

### 8. Quadro-resumo

| Categoria | Sintaxe | Equivalente conceitual |
| --- | --- | --- |
| Estática | `Tipo::metodoEstatico` | `args -> Tipo.metodoEstatico(args)` |
| Vinculada | `objeto::metodo` | `args -> objeto.metodo(args)` |
| Não vinculada | `Tipo::metodo` | `(objeto, args) -> objeto.metodo(args)` |
| Construtor | `Tipo::new` | `args -> new Tipo(args)` |

As equivalências são esquemáticas: parâmetros e retorno precisam ser compatíveis com a interface funcional.

## 🧠 O que memorizar

- O operador de referência de método é `::`.
- Estática: `Tipo::metodoEstatico`.
- Vinculada: `objeto::metodo`; o receptor já está definido.
- Não vinculada: `Tipo::metodo`; o receptor chega como argumento funcional.
- Construtor: `Tipo::new`.
- A interface funcional de destino determina parâmetros, retorno e, para construtores, a sobrecarga compatível.
- A referência fornece um comportamento funcional; não significa que o método será executado no momento da atribuição.

## 💻 Exemplos de código

Os trechos são independentes. Considere imports de `java.util.*` e `java.util.function.*`. O exemplo com User pressupõe uma classe que declara `getName()`.

### Exemplo 1 — Método estático

```java
DoubleUnaryOperator squareRoot = Math::sqrt;
System.out.println(squareRoot.applyAsDouble(25.0));
```

### Exemplo 2 — Método não vinculado

```java
Function<String, Integer> length = String::length;
System.out.println(length.apply("Java"));
```

### Exemplo 3 — Método vinculado

```java
Consumer<String> printer = System.out::println;
printer.accept("Java");
```

### Exemplo 4 — Construtores diferentes

```java
Supplier<List<String>> emptyList = ArrayList::new;
Function<Integer, List<String>> listWithCapacity = ArrayList::new;

System.out.println(emptyList.get());
System.out.println(listWithCapacity.apply(10).size());
```

## 🔎 Explicação

### Como distinguir vinculada de não vinculada?

Observe onde está o objeto receptor:

- Em `System.out::println`, o objeto `System.out` aparece na referência: vinculada.
- Em `String::length`, o objeto String não aparece na referência; é fornecido como argumento da função: não vinculada.

### Como identificar o construtor?

Observe a interface funcional de destino. `Supplier<List<String>>` não fornece argumentos; `Function<Integer, List<String>>` fornece um Integer. Isso altera qual sobrecarga de construtor é compatível.

### Quando substituir uma lambda?

Quando ela apenas encaminha uma chamada para um método ou construtor existente e a assinatura é compatível. A IDE pode sugerir a simplificação, mas é necessário verificar se o comportamento foi preservado.

## ⚠️ Pontos de atenção

- Não confunda método estático e método de instância não vinculado: contexto e assinatura determinam a categoria.
- Em referências não vinculadas, o primeiro parâmetro funcional representa o objeto receptor.
- Em referências vinculadas, a expressão antes de `::` fornece o receptor.
- O tipo funcional de destino participa da escolha da sobrecarga de construtor.
- `ArrayList::new` não identifica sozinho um único construtor.
- A IDE pode sugerir conversões, mas é necessário compreender a assinatura.
- O texto fornecido mistura português e inglês e contém falhas de espaçamento em expressões como `println()` e `System.out`; a nomenclatura foi normalizada sem alterar os conceitos.
- Os exemplos foram revisados conceitualmente, mas não foram compilados nem executados.

## 📝 Resumo

Referências de método simplificam lambdas que apenas encaminham chamadas para métodos ou construtores existentes. As quatro categorias são estática, vinculada, não vinculada e construtor. A diferença central entre vinculada e não vinculada está na origem do objeto receptor. Para construtores, a interface funcional de destino determina qual construtor será utilizado.

## 🏋️ Prática

Resolva sem copiar os exemplos:

1. Reescreva `Consumer<String> printer = text -> System.out.println(text);` como referência e identifique a categoria.
2. Reescreva `DoubleUnaryOperator sqrt = value -> Math.sqrt(value);` e identifique a categoria.
3. Reescreva `Function<String, Integer> length = text -> text.length();`. Explique por que não é estática.
4. Reescreva uma lambda que chama `user.getName()` como referência não vinculada. De onde vem o objeto receptor?
5. Escreva uma referência vinculada para um objeto StringBuilder já criado, utilizando um método compatível com Consumer.
6. Crie um Supplier de List com referência a construtor.
7. Crie um Function que recebe Integer e retorna List com referência a construtor. Explique a diferença em relação ao exercício anterior.
8. Para cada exemplo, identifique interface funcional, parâmetros, retorno e categoria.

## 🔄 Revisão

1. O que uma lambda representa em relação a uma interface funcional?
2. Quando uma lambda pode ser substituída por uma referência de método?
3. Quais são as quatro categorias?
4. Qual é a sintaxe de uma referência estática?
5. O que torna uma referência vinculada?
6. O que torna uma referência não vinculada?
7. Em `String::length`, quem fornece o objeto receptor?
8. Em `System.out::println`, por que a referência é vinculada?
9. Como a interface funcional determina o construtor usado por `ArrayList::new`?
10. Por que não basta observar apenas `Tipo::metodo` para identificar a categoria?

## ✅ Checklist

- [ ]  Sei explicar a relação entre lambda e referência de método.
- [ ]  Reconheço a sintaxe `::`.
- [ ]  Diferencio referências estáticas, vinculadas e não vinculadas.
- [ ]  Identifico quem fornece o objeto receptor em cada categoria.
- [ ]  Sei escrever referências a construtores com `::new`.
- [ ]  Entendo como a interface funcional influencia a escolha do construtor.
- [ ]  Consigo converter lambdas simples sem alterar seu comportamento.
- [ ]  Consigo justificar a categoria pela assinatura e pelo contexto.

**Fonte oficial:** Writing Lambda Expressions as Method References — Dev.java

**Caminho:** Learn Java → Getting to Know the Language → Generics, Lambda, and Pattern Matching → Lambda Expressions → Writing Lambda Expressions as Method References.

**Observação editorial:** conteúdo organizado a partir do texto fornecido. Foram corrigidas falhas evidentes de tradução, espaçamento e formatação. Explicações comparativas, exemplos adicionais, prática e revisão são complementos didáticos.

**Validação:** revisão conceitual e organização documental. Não houve compilação nem execução dos exemplos.