# Type Inference

## 🎯 Objetivo

Compreender como o compilador Java infere argumentos de tipo em métodos, classes, construtores e expressões lambda, utilizando os argumentos, o tipo de destino e o contexto da expressão para determinar uma tipagem compatível.

## 📚 Conceitos

### 1. Inferência de tipos em métodos genéricos

A inferência de tipos é a capacidade do compilador de analisar uma chamada de método e sua declaração para determinar os argumentos de tipo aplicáveis. O compilador considera os argumentos da chamada e, quando disponível, o tipo de destino ou o tipo esperado para o resultado.

O algoritmo procura um tipo suficientemente específico que seja compatível com os argumentos envolvidos.

```java
static <T> T pick(T first, T second) {
    return second;
}

Serializable result = pick("texto", new ArrayList<String>());
```

Neste exemplo, o compilador infere um tipo compatível com os dois argumentos. O material da fonte destaca `Serializable` como o tipo inferido para o segundo argumento no contexto apresentado.

Um método genérico pode ser chamado com uma testemunha de tipo explícita:

```java
BoxDemo.<Integer>addBox(
    Integer.valueOf(10),
    listOfIntegerBoxes
);
```

Ou sem ela, permitindo a inferência:

```java
BoxDemo.addBox(
    Integer.valueOf(20),
    listOfIntegerBoxes
);
```

A testemunha de tipo é o argumento de tipo escrito explicitamente entre os sinais de menor e maior antes do nome do método. Na segunda chamada, o compilador infere `Integer` a partir dos argumentos e dos parâmetros formais.

### 2. Inferência na instanciação de classes genéricas: operador diamante

Ao instanciar uma classe genérica, o operador diamante `<>` permite omitir os argumentos de tipo do construtor quando o compilador consegue inferi-los pelo contexto.

```java
Map<String, List<String>> map =
    new HashMap<String, List<String>>();
```

Com o diamante:

```java
Map<String, List<String>> map = new HashMap<>();
```

Sem o diamante, o uso de um tipo bruto pode gerar aviso de conversão não verificada:

```java
Map<String, List<String>> map = new HashMap(); // aviso unchecked
```

O tipo bruto `HashMap` não informa os argumentos genéricos. O diamante não remove a tipagem genérica: ele permite que o compilador deduza os argumentos omitidos.

### 3. Construtores genéricos em classes genéricas e não genéricas

Um construtor pode declarar seus próprios parâmetros de tipo, independentemente dos parâmetros declarados pela classe.

```java
class MyClass<X> {
    <T> MyClass(T value) {
        // ...
    }
}
```

Na instanciação:

```java
MyClass<Integer> object = new MyClass<>("");
```

O compilador infere `Integer` para o parâmetro `X` da classe, conforme o tipo declarado à esquerda, e `String` para o parâmetro `T` do construtor, a partir do argumento recebido.

O algoritmo de inferência utiliza argumentos da invocação, tipos de destino e, quando aplicável, o tipo de retorno esperado. Ele não utiliza resultados de instruções posteriores do programa para deduzir tipos retroativamente.

### 4. Tipos de destino (target types)

O tipo de destino é o tipo que o compilador espera para uma expressão em razão do contexto em que ela aparece.

A fonte apresenta o método:

```java
static <T> List<T> emptyList();
```

Na atribuição:

```java
List<String> list = Collections.emptyList();
```

O tipo de destino é `List<String>`. Como `emptyList()` retorna `List<T>`, o compilador infere `T` como `String`.

Também é possível escrever uma testemunha de tipo:

```java
List<String> list = Collections.<String>emptyList();
```

Nesse contexto, ela é desnecessária porque o tipo de destino fornece informação suficiente.

### 5. Tipos de destino em argumentos de métodos

A fonte compara o comportamento do Java SE 7 com o Java SE 8.

Considere:

```java
void processStringList(List<String> values) {
    // processa a lista
}
```

No Java SE 7, a chamada abaixo não compilava:

```java
processStringList(Collections.emptyList());
```

O compilador podia inferir `Object`, produzindo `List<Object>`, incompatível com `List<String>`. A testemunha de tipo resolvia a chamada:

```java
processStringList(Collections.<String>emptyList());
```

A partir do Java SE 8, o tipo de destino também considera o contexto do argumento do método. Como o parâmetro exige `List<String>`, o compilador pode inferir `String`:

```java
processStringList(Collections.emptyList());
```

### 6. Tipagem de destino em expressões lambda

Uma expressão lambda precisa ter um tipo funcional de destino, normalmente fornecido por uma interface funcional esperada no contexto.

A fonte apresenta chamadas conceitualmente equivalentes a:

```java
printPersons(
    people,
    p -> p.getGender() == Person.Sex.MALE
        && p.getAge() >= 18
        && p.getAge() <= 25
);
```

Se o segundo parâmetro de `printPersons` é `CheckPerson`, a lambda é verificada em relação ao método funcional dessa interface.

Em outra chamada:

```java
printPersonsWithPredicate(
    people,
    p -> p.getGender() == Person.Sex.MALE
        && p.getAge() >= 18
        && p.getAge() <= 25
);
```

Se o parâmetro esperado é `Predicate<Person>`, a lambda é verificada em relação ao método funcional de `Predicate<Person>`.

O compilador usa o tipo esperado no contexto para determinar o tipo funcional e os tipos dos parâmetros da lambda. Portanto, uma lambda só pode ser usada em um contexto no qual seu tipo funcional de destino possa ser determinado.

A fonte enumera contextos em que podem existir tipos de destino, incluindo declarações de variáveis, atribuições, instruções de retorno, inicializadores de array, argumentos de métodos ou construtores, corpos de expressões lambda, expressões condicionais e expressões de conversão.

### 7. Tipos de destino, resolução de sobrecarga e argumentos de métodos

Para determinar o tipo de uma lambda usada como argumento, o compilador também considera a resolução de sobrecarga e a inferência dos argumentos de tipo.

A fonte utiliza duas interfaces funcionais:

```java
interface Runnable {
    void run();
}

interface Callable<V> {
    V call();
}
```

Uma não retorna valor; a outra retorna um valor do tipo `V`.

Considere métodos sobrecarregados:

```java
void invoke(Runnable action) {
    action.run();
}

<T> T invoke(Callable<T> action) {
    return action.call();
}
```

Na chamada:

```java
String result = invoke(() -> "done");
```

A sobrecarga compatível é `invoke(Callable<T>)`, porque a lambda retorna uma expressão com valor. O tipo de destino da lambda é `Callable<T>`, e o contexto da atribuição permite inferir `T` como `String`.

## 🧠 O que memorizar

- Inferência de tipos é realizada pelo compilador; não é uma decisão tomada em tempo de execução.
- O compilador considera argumentos da invocação e, quando disponível, o tipo de destino.
- Testemunhas de tipo permitem informar explicitamente os argumentos de tipo de um método genérico.
- O operador diamante `<>` permite inferir argumentos de tipo na instanciação de classes genéricas.
- O diamante não é equivalente a utilizar um tipo bruto.
- Classes genéricas e construtores podem declarar parâmetros de tipo diferentes.
- Tipo de destino é o tipo esperado para uma expressão conforme seu contexto.
- Java SE 8 ampliou a inferência com tipos de destino em argumentos de métodos, em comparação ao Java SE 7.
- Expressões lambda dependem de um tipo funcional de destino.
- Resolução de sobrecarga participa da determinação do tipo de uma lambda passada como argumento.
- `Runnable` representa uma operação sem valor de retorno; `Callable<V>` representa uma operação que retorna `V`.

## 💻 Exemplos de código

Os exemplos abaixo são trechos independentes, organizados para estudo. Alguns dependem de tipos e métodos auxiliares mencionados na seção de conceitos; não constituem um único arquivo compilável.

### Exemplo 1 — Inferência em método genérico

```java
public class GenericMethods {
    static <T> T choose(T first, T second) {
        return second;
    }

    public static void main(String[] args) {
        String value = choose("primeiro", "segundo");
        System.out.println(value);
    }
}
```

O tipo `T` é inferido como `String` pelo contexto dos argumentos e da atribuição.

### Exemplo 2 — Operador diamante

```java
Map<String, List<String>> names = new HashMap<>();
```

O compilador infere os argumentos de tipo da instanciação de `HashMap` a partir do tipo de destino.

### Exemplo 3 — Construtor com parâmetro de tipo próprio

```java
class Sample<X> {
    <T> Sample(T value) {
        System.out.println(value);
    }
}

Sample<Integer> sample = new Sample<>("");
```

`X` pertence à classe; `T` pertence ao construtor. O exemplo pressupõe que a declaração da classe e a instanciação estejam no mesmo contexto de compilação.

### Exemplo 4 — Tipo de destino em método

```java
List<String> values = Collections.emptyList();
```

O tipo de destino permite inferir `T` como `String`.

### Exemplo 5 — Lambda com Callable

```java
import java.util.concurrent.Callable;

public class LambdaTarget {
    static <T> T invoke(Callable<T> action) throws Exception {
        return action.call();
    }

    public static void main(String[] args) throws Exception {
        String result = invoke(() -> "done");
        System.out.println(result);
    }
}
```

A lambda retorna uma String; por isso, a inferência determina `T` como `String`.

## 🔎 Explicação

### Por que o compilador consegue omitir o argumento de tipo?

Porque a chamada fornece informações suficientes para deduzir um tipo compatível. Essas informações podem vir dos argumentos, da variável que recebe o resultado ou do parâmetro do método que recebe a expressão.

### O operador diamante cria uma classe diferente?

Não. Ele apenas omite os argumentos de tipo na expressão de instanciação, deixando que o compilador os infira. A referência continua parametrizada.

### Qual é a diferença entre inferência e tipo bruto?

Na inferência, os argumentos genéricos continuam determinados pelo compilador. No tipo bruto, os argumentos são omitidos sem inferência genérica equivalente, o que pode causar avisos e perda de segurança de tipos.

### Por que uma lambda precisa de um tipo de destino?

A sintaxe da lambda não declara, por si só, o nome de uma interface funcional. O contexto informa qual contrato funcional deve ser atendido e quais tipos devem ser usados nos parâmetros.

### Por que a sobrecarga importa?

Uma mesma expressão lambda pode ser compatível com mais de uma interface funcional em certos contextos. O compilador analisa as assinaturas dos métodos sobrecarregados e as características da lambda, incluindo se ela produz ou não um resultado, para resolver a chamada.

## ⚠️ Pontos de atenção

- Não descreva a inferência como comportamento do ambiente de execução: ela é uma etapa de análise do compilador.
- Não confunda parâmetro de tipo da classe com parâmetro de tipo declarado pelo construtor.
- Não confunda operador diamante com tipo bruto. `new HashMap<>()` preserva a tipagem genérica; `new HashMap()` usa tipo bruto.
- O compilador não utiliza resultados de linhas posteriores para inferir retroativamente o tipo de uma expressão anterior.
- A comparação entre Java SE 7 e Java SE 8 é histórica e se refere à ampliação da inferência de tipos de destino descrita pela fonte.
- Uma expressão lambda precisa de um tipo funcional de destino determinável.
- A escolha entre `Runnable` e `Callable<T>` depende da compatibilidade da lambda e da resolução de sobrecarga; não basta olhar apenas o nome da interface.
- O texto recebido contém corrupção de tradução em identificadores e termos, como `__init__`, `int` e ocorrências de `T` no lugar de nomes de métodos ou tipos. A documentação normaliza esses trechos pelo contexto técnico.
- A fonte usa `IO.println` em um exemplo. Os exemplos didáticos desta página usam `System.out.println` para manter o formato convencional.
- O exemplo `pick` da fonte menciona `Serializable`; a inferência efetiva depende das regras de inferência e dos tipos concretos dos argumentos. Não generalize o resultado para chamadas diferentes.
- Não foi executada compilação nem teste dos exemplos desta documentação.

## 📝 Resumo

A inferência de tipos permite que o compilador determine argumentos genéricos sem que o programador precise informá-los em todas as chamadas. A análise considera os argumentos, o tipo de destino e o contexto da expressão. O operador diamante aplica essa ideia à instanciação de classes genéricas. Construtores podem declarar parâmetros de tipo próprios. Em expressões lambda, o tipo funcional esperado orienta a tipagem; quando há métodos sobrecarregados, a resolução de sobrecarga também participa da decisão.

## 🏋️ Prática

As atividades são complementos didáticos baseados nos conceitos da fonte. Resolva primeiro sem consultar respostas prontas.

1. Declare um método genérico `identity` que recebe um valor e o devolve. Faça chamadas com `String` e `Integer` sem testemunha de tipo e explique como o compilador infere `T`.
2. Reescreva uma instanciação de `HashMap<String, Integer>` usando o operador diamante. Explique qual informação permite a inferência.
3. Compare `new HashMap<>()` com `new HashMap()`. Identifique qual utiliza inferência e qual utiliza tipo bruto.
4. Crie uma classe genérica com parâmetro `X` e um construtor que declare seu próprio parâmetro `T`. Explique a origem de cada inferência.
5. Declare um método que recebe `List<String>` e teste a chamada com `Collections.emptyList()`. Explique a função do tipo de destino.
6. Crie duas interfaces funcionais: uma cujo método não retorna valor e outra cujo método retorna `String`. Escreva uma lambda compatível com cada contrato.
7. Implemente duas sobrecargas, uma com `Runnable` e outra com `Callable<T>`. Teste uma lambda com bloco sem retorno e outra que retorna uma String. Explique a resolução.
8. Explique por que o compilador não pode inferir o tipo de uma lambda quando não existe contexto funcional de destino.

## 🔄 Revisão

Responda sem consultar a documentação:

1. O que é inferência de tipos?
2. Quais informações o compilador pode utilizar para inferir argumentos de tipo?
3. O que é uma testemunha de tipo? Quando ela pode ser omitida?
4. Qual é a função do operador diamante?
5. Por que `new HashMap()` não equivale a `new HashMap<>()`?
6. Qual diferença existe entre o parâmetro de tipo de uma classe e o parâmetro de tipo de seu construtor?
7. O que significa tipo de destino?
8. Como o tipo de destino ajuda a inferir o tipo de `Collections.emptyList()`?
9. Qual diferença histórica a fonte apresenta entre Java SE 7 e Java SE 8 para argumentos de métodos?
10. Por que uma expressão lambda precisa de um tipo funcional de destino?
11. Como a resolução de sobrecarga participa da inferência de tipos de uma lambda?
12. Qual diferença existe entre `Runnable` e `Callable<V>`?
13. Por que a lambda `() -> "done"` é compatível com `Callable<T>` no exemplo apresentado?

## ✅ Checklist

- [ ]  Consigo explicar inferência de tipos com minhas próprias palavras.
- [ ]  Sei quando o compilador infere argumentos de tipo em métodos genéricos.
- [ ]  Consigo escrever uma chamada com testemunha de tipo explícita.
- [ ]  Sei utilizar o operador diamante em instanciações genéricas.
- [ ]  Consigo diferenciar diamante e tipo bruto.
- [ ]  Entendo os parâmetros de tipo declarados por construtores.
- [ ]  Consigo explicar o conceito de tipo de destino.
- [ ]  Entendo o exemplo de `Collections.emptyList()`.
- [ ]  Sei explicar a diferença entre Java SE 7 e Java SE 8 apresentada pela fonte.
- [ ]  Entendo por que lambdas precisam de um tipo funcional de destino.
- [ ]  Consigo explicar como a resolução de sobrecarga afeta uma chamada com lambda.
- [ ]  Sei diferenciar o contrato de `Runnable` e `Callable<V>`.

**Fonte oficial:** Inferência de tipo — Dev.java

**Caminho:** Learn Java → Getting to Know the Language → Generics, Lambda, and Pattern Matching → Generics → Type Inference.

**Última atualização informada pela fonte:** 14 de setembro de 2021.

**Observação editorial:** o material fornecido contém erros de tradução automática e identificadores corrompidos. Os trechos foram normalizados para os termos Java correspondentes, preservando os tópicos e a sequência conceitual da fonte. As seções de prática e revisão são complementos didáticos.

**Validação:** revisão conceitual e organização documental. Não foi executada compilação nem testes.