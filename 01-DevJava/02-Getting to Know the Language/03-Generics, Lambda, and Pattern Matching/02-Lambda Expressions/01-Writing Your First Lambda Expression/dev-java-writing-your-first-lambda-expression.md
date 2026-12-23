# Writing Your First Lambda Expression

## 🎯 Objetivo

Compreender como escrever expressões lambda em Java a partir de interfaces funcionais. Identificar o tipo de destino, localizar o método abstrato implementado, construir e simplificar a sintaxe lambda, invocar a implementação, capturar valores locais e aplicar lambdas às coleções.

## 📚 Conceitos

### 1. O que é uma expressão lambda

Uma expressão lambda é uma forma concisa de fornecer uma implementação para o método abstrato de uma interface funcional. Foi introduzida no Java 8 e permite representar comportamento como um valor que pode ser atribuído a uma variável, passado como argumento ou retornado por um método. Ela não substitui qualquer classe anônima indiscriminadamente: o contexto precisa exigir uma interface funcional.

### 2. Interface funcional

Uma interface funcional possui exatamente um método abstrato relevante para a implementação lambda. Métodos default e static não contam como métodos abstratos.

```java
@FunctionalInterface
public interface Greeting {
    void greet(String name);
}
```

A anotação @FunctionalInterface é opcional. Ela solicita ao compilador que verifique o contrato; se a interface não for funcional, a compilação falha. Runnable, Consumer<T> e Predicate<T> são exemplos da API do JDK.

### 3. As três etapas para escrever uma lambda

1. Identificar o tipo funcional esperado pelo contexto.
2. Encontrar o método abstrato dessa interface.
3. Implementar os parâmetros e o corpo desse método com a sintaxe lambda.

O tipo esperado pode vir de uma variável, campo, parâmetro de método ou tipo de retorno. Esse contexto é chamado de tipo de destino (*target type*).

### 4. Sintaxe básica

A estrutura geral contém parâmetros, o operador seta -> e o corpo:

```java
(parameters) -> expression
```

Ou, quando o corpo possui várias instruções:

```java
(parameters) -> {
    // instruções
}
```

O operador utilizado em Java é ->, não =>.

### 5. Interfaces funcionais comuns

**Runnable:** não recebe parâmetros e não retorna valor. Método: void run().

```java
Runnable task = () -> System.out.println("Executando");
```

**Consumer<T>:** recebe um valor e não retorna resultado. Método: void accept(T value).

```java
Consumer<String> printer = text -> System.out.println(text);
```

**Predicate<T>:** recebe um valor e retorna boolean. Método: boolean test(T value).

```java
Predicate<String> hasThreeCharacters = text -> text.length() == 3;
```

**Supplier<T>:** não recebe parâmetros e fornece um resultado. Método: T get().

```java
Supplier<String> greeting = () -> "Hello, Java";
```

**Function<T, R>:** recebe T e produz R. Método: R apply(T value).

```java
Function<String, Integer> length = text -> text.length();
```

### 6. Simplificação da sintaxe

O compilador pode inferir os tipos dos parâmetros pelo contexto:

```java
Predicate<String> explicit = (String text) -> {
    return text.length() == 3;
};

Predicate<String> inferred = (text) -> {
    return text.length() == 3;
};

Predicate<String> concise = text -> text.length() == 3;
```

Regras práticas:

- Com um único parâmetro e tipo inferido, os parênteses podem ser omitidos.
- Com zero ou mais de um parâmetro, os parênteses são necessários.
- Um corpo de expressão única pode dispensar chaves e return.
- Um corpo com várias instruções utiliza chaves; quando precisa retornar valor, utiliza return.

### 7. Chamando uma lambda

A variável que recebe uma lambda possui o tipo da interface funcional. A chamada é feita pelo método declarado nessa interface:

| --- | --- |

```java
Predicate<String> hasThreeCharacters = text -> text.length() == 3;
boolean result = hasThreeCharacters.test("Java");
System.out.println(result);
```

A chamada ao método abstrato executa o corpo fornecido pela lambda. Métodos default continuam sendo implementações da própria interface; a lambda não os sobrescreve.

### 8. Captura de variáveis locais

Uma lambda pode acessar variáveis locais declaradas fora de seu corpo, desde que sejam final ou *effectively final* (efetivamente finais). Uma variável efetivamente final não recebe nova atribuição depois de inicializada, mesmo sem a palavra-chave final.

```java
int minimumLength = 3;
Predicate<String> longEnough = text -> text.length() >= minimumLength;
```

O código é válido porque minimumLength não é reatribuída. O exemplo seguinte não compila:

```java
int minimumLength = 3;
Predicate<String> longEnough = text -> text.length() >= minimumLength;
minimumLength = 5; // erro: a variável capturada deixou de ser efetivamente final
```

A restrição impede a reatribuição da variável local capturada. Isso não significa que todo objeto referenciado seja profundamente imutável: se a referência capturada for efetivamente final, o estado interno de um objeto mutável ainda pode ser alterado, observadas as regras normais de acesso e concorrência.

### 9. Serialização de lambdas

Uma lambda não é automaticamente serializável. Ela pode ser serializada quando seu tipo de destino também implementa Serializable, direta ou indiretamente, e quando as referências capturadas atendem aos requisitos de serialização. Não presuma que qualquer lambda possa ser armazenada ou transmitida por serialização apenas por ser uma expressão lambda.

### 10. Lambdas aplicadas a coleções

A API de coleções utiliza interfaces funcionais para receber comportamentos:

- forEach(Consumer): executa uma ação para cada elemento.
- replaceAll(UnaryOperator): substitui cada elemento pelo resultado, mantendo o tipo da lista.
- removeIf(Predicate): remove elementos para os quais o predicado retorna true.

```java
List<String> animals = new ArrayList<>(List.of("cat", "dog", "bee"));
animals.forEach(animal -> System.out.println(animal));
animals.replaceAll(animal -> animal.toUpperCase());
animals.removeIf(animal -> animal.startsWith("B"));
```

A lista precisa ser modificável para operações como replaceAll e removeIf. List.of(...) produz uma lista não modificável; por isso, o exemplo cria uma ArrayList antes de alterá-la.

## 🧠 O que memorizar

- Uma lambda implementa o método abstrato de uma interface funcional.
- Uma interface funcional possui um único método abstrato relevante.
- @FunctionalInterface é opcional e serve como verificação pelo compilador.
- A sequência é: identificar a interface, localizar o método abstrato e implementar seu comportamento.
- A sintaxe utiliza ->, nunca =>.
- O tipo de destino permite inferir os tipos dos parâmetros.
- Um único parâmetro pode ser escrito sem parênteses quando seu tipo é inferido.
- Um corpo de expressão única pode dispensar chaves e return.
- A lambda é chamada por meio do método da interface funcional.
- Variáveis locais capturadas devem ser finais ou efetivamente finais.
- Uma lambda só é serializável quando o tipo de destino e os valores capturados permitem a serialização.
- Consumer executa uma ação; Predicate testa uma condição; Supplier fornece um valor; Function transforma um valor; Runnable representa uma tarefa sem parâmetros nem retorno.
- Coleções usam lambdas em operações como forEach, replaceAll e removeIf.

## 💻 Exemplos de código

Os exemplos são trechos independentes. Inclua os imports de java.util.function quando montar um arquivo de teste. Não são um único programa compilável.

### Exemplo 1 — Predicate

```java
import java.util.function.Predicate;

Predicate<String> isShort = text -> text.length() < 5;
System.out.println(isShort.test("Java"));
System.out.println(isShort.test("Lambda"));
```

### Exemplo 2 — Consumer

```java
import java.util.function.Consumer;

Consumer<String> printer = text -> System.out.println("Mensagem: " + text);
printer.accept("Estudando lambdas");
```

### Exemplo 3 — Supplier

```java
import java.util.function.Supplier;

Supplier<String> message = () -> "Java";
System.out.println(message.get());
```

### Exemplo 4 — Function

```java
import java.util.function.Function;

Function<String, Integer> getLength = text -> text.length();
System.out.println(getLength.apply("Duke"));
```

### Exemplo 5 — Runnable

```java
Runnable job = () -> System.out.println("Tarefa executada");
job.run();
```

### Exemplo 6 — Uso com coleções

```java
import java.util.ArrayList;
import java.util.List;

List<String> animals = new ArrayList<>(List.of("cat", "dog", "bee", "ant"));
animals.forEach(System.out::println);
animals.replaceAll(String::toUpperCase);
animals.removeIf(animal -> animal.startsWith("B"));
System.out.println(animals);
```

Neste último exemplo, String::toUpperCase é uma referência a método, assunto relacionado, mas distinto da sintaxe lambda.

## 🔎 Explicação

### Por que a lambda precisa de uma interface funcional?

O compilador precisa saber qual contrato a expressão deve implementar: quantidade e tipos dos parâmetros, além do tipo de retorno. A interface funcional fornece esse contrato. Sem um tipo de destino funcional, o compilador não consegue determinar como interpretar a lambda.

### A lambda é a interface?

Não. A interface funcional define o contrato; a expressão lambda fornece uma implementação para seu método abstrato; a variável guarda uma referência compatível com esse tipo funcional.

### Por que o compilador consegue omitir o tipo do parâmetro?

O tipo de destino já informa a assinatura do método abstrato. Em Predicate<String>, por exemplo, o compilador sabe que o parâmetro de test é String; por isso, text -> text.length() == 3 é suficiente.

### Por que não posso reatribuir uma variável local capturada?

A lambda pode ser executada em um momento diferente daquele em que foi criada. Exigir que a variável local não seja reatribuída evita ambiguidades sobre qual valor deve ser observado. A captura é do valor de uma variável local final ou efetivamente final, não de uma variável local que possa receber novos valores.

### Por que o exemplo de total acumulado da fonte não compila?

O exemplo tenta executar totalPrice += product.getPrice() dentro da lambda. Isso modifica uma variável local externa, que deixa de ser efetivamente final. Para esse caso, um laço tradicional pode ser mais simples e claro; alternativas com acumuladores mutáveis exigem compreender seus efeitos e, em cenários concorrentes, suas garantias de segurança.

### Qual é a diferença entre Consumer e Predicate?

Ambos recebem um argumento, mas seus contratos são diferentes: Consumer<T> executa uma ação e retorna void; Predicate<T> avalia uma condição e retorna boolean.

## ⚠️ Pontos de atenção

- Nem toda classe anônima pode ser substituída por uma lambda; o alvo precisa ser uma interface funcional.
- Métodos default e static não contam como métodos abstratos para a regra funcional.
- A anotação @FunctionalInterface não transforma uma interface em funcional; ela permite verificar o contrato.
- O tipo de destino é necessário para determinar a assinatura da lambda.
- Java usa ->; => não é o operador de lambda da linguagem.
- Parâmetros sem parênteses só são permitidos na forma de um único parâmetro com tipo inferido.
- return pode ser omitido em um corpo de expressão única, não em um bloco com várias instruções que precisa retornar valor.
- A lambda não pode reatribuir variáveis locais capturadas.
- Uma referência local efetivamente final a um objeto mutável não torna o objeto profundamente imutável.
- Não presuma que lambdas são serializáveis por padrão.
- List.of(...) não permite modificações; crie uma lista modificável quando a operação exigir.
- O exemplo de acumulação de preço apresentado na fonte é intencionalmente inválido: além da captura não efetivamente final, o método ilustrativo não apresenta retorno para o tipo int.
- Os exemplos foram revisados conceitualmente, mas não foram compilados nem executados nesta etapa.

## 📝 Resumo

Uma expressão lambda fornece uma implementação concisa para o método abstrato de uma interface funcional. Para escrevê-la, identifique o tipo funcional esperado, encontre o método abstrato e implemente seus parâmetros e corpo com ->. O compilador infere informações a partir do tipo de destino, permitindo simplificar a sintaxe. A lambda é utilizada por meio do método da interface, pode capturar valores locais finais ou efetivamente finais e integra-se às operações da API de coleções. A serialização depende de um tipo de destino serializável e de suas referências capturadas.

## 🏋️ Prática

Atividades didáticas complementares elaboradas a partir dos conceitos da fonte oficial. Resolva primeiro sem consultar soluções.

1. Declare uma interface funcional própria chamada TextProcessor, com um método abstrato que receba uma String e retorne outra String. Implemente-a com uma lambda que converta o texto para maiúsculas.
2. Crie um Predicate<Integer> que verifique se um número é par. Teste com pelo menos quatro valores.
3. Crie um Consumer<String> que imprima o tamanho de cada texto recebido.
4. Crie um Supplier<Integer> que forneça um número e utilize get() para obtê-lo.
5. Crie uma Function<String, Integer> que converta um texto numérico em inteiro. Teste também uma entrada inválida e observe a exceção.
6. Escreva a mesma lambda em três formas: com tipo explícito, com tipo inferido e na forma simplificada.
7. Implemente um Runnable que imprima três mensagens. Explique por que os parênteses são obrigatórios.
8. Receba uma lista de palavras e use forEach para imprimi-las, replaceAll para convertê-las em maiúsculas e removeIf para remover as que começam com uma letra escolhida.
9. Crie uma variável local usada dentro de uma lambda. Depois tente reatribuí-la e explique o erro de compilação.
10. Explique por que não é possível acumular diretamente um total em uma variável local externa usando total += valor dentro de uma lambda.

## 🔄 Revisão

Responda sem consultar a documentação:

1. O que é uma interface funcional?
2. Uma interface com métodos default e static pode ser funcional? Justifique.
3. Para que serve @FunctionalInterface?
4. Quais são as três etapas para escrever uma lambda?
5. O que é o tipo de destino (target type)?
6. Qual é a estrutura sintática de uma expressão lambda?
7. Quando os parênteses dos parâmetros podem ser omitidos?
8. Qual é a diferença entre um corpo em forma de expressão e um corpo em bloco?
9. Como se chama o método utilizado para invocar uma lambda armazenada em um Predicate?
10. Diferencie Consumer, Supplier, Predicate e Function.
11. O que significa uma variável ser efetivamente final?
12. Uma lambda pode alterar o estado interno de um objeto cuja referência local capturada é efetivamente final? Explique a distinção.
13. Uma lambda é serializável automaticamente?
14. Qual é a diferença entre forEach, replaceAll e removeIf?
15. Por que uma lista criada com List.of(...) não serve diretamente para o exemplo de transformação e remoção?

## ✅ Checklist

- [ ]  Sei definir uma interface funcional.
- [ ]  Sei explicar o papel de @FunctionalInterface.
- [ ]  Consigo identificar o tipo de destino de uma lambda.
- [ ]  Consigo localizar o método abstrato que será implementado.
- [ ]  Sei escrever lambdas com zero, um e vários parâmetros.
- [ ]  Sei utilizar corretamente o operador ->.
- [ ]  Consigo simplificar a sintaxe sem alterar seu significado.
- [ ]  Sei invocar lambdas por meio dos métodos das interfaces funcionais.
- [ ]  Diferencio Runnable, Consumer, Supplier, Predicate e Function.
- [ ]  Entendo captura de valores e a exigência de final ou efetivamente final.
- [ ]  Diferencio a referência capturada do estado interno do objeto referenciado.
- [ ]  Sei que serialização de lambda depende do tipo de destino e das referências capturadas.
- [ ]  Consigo aplicar lambdas com forEach, replaceAll e removeIf.
- [ ]  Sei identificar quando uma coleção não permite modificações.

**Fonte oficial:** Writing Your First Lambda Expression — Dev.java

**Caminho na documentação oficial:** Learn Java → Getting to Know the Language → Generics, Lambda, and Pattern Matching → Lambda Expressions → Writing Your First Lambda Expression.

**Última atualização informada pela fonte:** 26 de outubro de 2021.

**Observação editorial:** a documentação foi organizada a partir do conteúdo oficial fornecido. Foram acrescentadas explicações sobre o tipo de destino, a serialização condicional e a diferença entre referência final e estado mutável, para evitar generalizações incorretas. Os exercícios e perguntas de revisão são complementos didáticos, não atividades originais da Oracle.

**Validação:** revisão conceitual e organização documental. Não foi executada compilação nem testes dos exemplos.