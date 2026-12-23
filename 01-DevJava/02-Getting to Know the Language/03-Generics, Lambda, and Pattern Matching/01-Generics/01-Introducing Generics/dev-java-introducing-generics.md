# Introducing Generics

## 🎯 Objetivo

Compreender como os **genéricos (generics)** permitem parametrizar classes, interfaces e métodos com tipos. Identificar os benefícios da segurança de tipos, declarar tipos e métodos genéricos, utilizar parâmetros limitados e compreender a relação entre genéricos, herança e subtipos.

## 📚 Conceitos

### 1. Por que utilizar genéricos?

Genéricos permitem que tipos sejam parâmetros na definição de classes, interfaces e métodos. Diferentemente dos parâmetros comuns de métodos, que recebem valores, parâmetros de tipo recebem outros tipos.

Principais vantagens:

- **Verificação de tipos em tempo de compilação:** o compilador identifica usos incompatíveis antes da execução.
- **Menos conversões explícitas:** o tipo retornado já é conhecido pelo compilador.
- **Algoritmos reutilizáveis:** uma implementação pode trabalhar com diferentes tipos preservando a segurança de tipos.

Sem genéricos, uma coleção pode exigir conversão manual:

```java
List list = new ArrayList();
list.add("hello");
String s = (String) list.get(0);
```

Com genéricos:

```java
List<String> list = new ArrayList<String>();
list.add("hello");
String s = list.get(0);
```

### 2. Tipos genéricos

Um tipo genérico é uma classe ou interface que declara parâmetros de tipo.

A classe Box original utiliza Object:

```java
public class Box {
    private Object object;

    public void set(Object object) {
        this.object = object;
    }

    public Object get() {
        return object;
    }
}
```

O problema é que a classe aceita objetos de diferentes tipos. O compilador não consegue garantir que o tipo inserido será compatível com aquele que o código espera recuperar.

A versão genérica declara T:

```java
public class Box<T> {
    private T t;

    public void set(T t) {
        this.t = t;
    }

    public T get() {
        return t;
    }
}
```

T é um parâmetro de tipo. Ele pode representar um tipo de classe, interface, array ou outra variável de tipo. Não pode representar diretamente um tipo primitivo.

### 3. Convenções para nomes de parâmetros de tipo

Por convenção, os parâmetros de tipo usam uma única letra maiúscula:

| Letra | Significado comum |
| --- | --- |
| E | Element |
| K | Key |
| N | Number |
| T | Type |
| V | Value |
| S, U, V | Segundo, terceiro e quarto tipos, conforme o contexto |

Essas letras são convenções, não palavras reservadas da linguagem.

### 4. Invocar e instanciar um tipo genérico

Para declarar uma variável que referencia uma Box de Integer:

```java
Box<Integer> integerBox;
```

Isso declara uma referência; não cria o objeto.

Para instanciar:

```java
Box<Integer> integerBox = new Box<Integer>();
```

A partir do Java 7, quando o compilador consegue inferir os argumentos de tipo pelo contexto, pode-se utilizar o operador diamante:

```java
Box<Integer> integerBox = new Box<>();
```

**Terminologia:**

- **Parâmetro de tipo:** variável declarada na definição genérica, como T em Box<T>.
- **Argumento de tipo:** tipo concreto fornecido na utilização, como Integer em Box<Integer>.
- **Tipo parametrizado:** tipo genérico utilizado com argumentos de tipo, como Box<Integer>.

### 5. Múltiplos parâmetros de tipo

Uma classe ou interface pode declarar mais de um parâmetro.

```java
public interface Pair<K, V> {
    K getKey();
    V getValue();
}
```

```java
public class OrderedPair<K, V> implements Pair<K, V> {
    private K key;
    private V value;

    public OrderedPair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    public K getKey() {
        return key;
    }

    public V getValue() {
        return value;
    }
}
```

Utilização:

```java
Pair<String, Integer> p1 = new OrderedPair<>("Even", 8);
Pair<String, String> p2 = new OrderedPair<>("hello", "world");
```

O compilador infere os argumentos do construtor por meio do operador diamante. O valor inteiro 8 é convertido para Integer por autoboxing.

Um argumento de tipo também pode ser outro tipo parametrizado:

```java
OrderedPair<String, Box<Integer>> pair =
    new OrderedPair<>("primes", new Box<Integer>());
```

### 6. Tipos brutos (raw types)

Um tipo bruto é a utilização de uma classe ou interface genérica sem informar argumentos de tipo.

```java
Box rawBox = new Box();
```

Box é o tipo bruto de Box<T>. Isso não significa que toda classe não genérica seja um tipo bruto.

Tipos brutos aparecem principalmente em código legado, anterior à introdução dos genéricos no Java 5.0. Eles permitem compatibilidade retroativa, mas removem parte das verificações de tipos.

```java
Box<String> stringBox = new Box<>();
Box rawBox = stringBox; // permitido
```

A conversão inversa pode gerar aviso:

```java
Box rawBox = new Box();
Box<Integer> intBox = rawBox; // aviso de conversão não verificada
```

Invocar métodos genéricos por meio de tipos brutos também pode gerar avisos:

```java
Box<String> stringBox = new Box<>();
Box rawBox = stringBox;
rawBox.set(8); // invocação não verificada
```

A fonte recomenda evitar tipos brutos, pois eles enfraquecem a segurança de tipos e podem transferir problemas para o tempo de execução.

### 7. Avisos de operações não verificadas

O compilador pode emitir avisos como:

- unchecked conversion;
- unchecked invocation;
- unsafe operations.

O termo **unchecked** indica que o compilador não possui informação suficiente para realizar todas as verificações de segurança de tipos.

A opção de compilação **-Xlint:unchecked** apresenta detalhes adicionais desses avisos. A opção **-Xlint:-unchecked** desativa esses avisos específicos. A anotação **@SuppressWarnings("unchecked")** pode suprimir um aviso em um escopo apropriado, mas não corrige a causa do problema.

### 8. Métodos genéricos

Um método genérico declara seus próprios parâmetros de tipo. O escopo desses parâmetros fica limitado ao método.

A lista de parâmetros de tipo aparece antes do tipo de retorno:

```java
public class Util {
    public static <K, V> boolean compare(
        Pair<K, V> p1,
        Pair<K, V> p2
    ) {
        return p1.getKey().equals(p2.getKey())
            && p1.getValue().equals(p2.getValue());
    }
}
```

A chamada pode informar os tipos explicitamente:

```java
boolean same = Util.<Integer, String>compare(p1, p2);
```

Ou permitir que o compilador infira os tipos:

```java
boolean same = Util.compare(p1, p2);
```

Métodos estáticos e de instância podem ser genéricos. Construtores também podem declarar parâmetros de tipo.

### 9. Parâmetros de tipo limitados (bounded type parameters)

Às vezes, um método deve aceitar apenas argumentos de tipo que pertençam a uma determinada hierarquia.

A palavra-chave **extends** define o limite superior. Nesse contexto, ela pode representar tanto herança de classe quanto implementação de interface.

```java
public <U extends Number> void inspect(U value) {
    System.out.println(value.getClass().getName());
}
```

Assim, U pode ser Number ou um subtipo de Number, mas não String.

Um limite também permite utilizar os métodos declarados pelo tipo limite:

```java
public class NaturalNumber<T extends Integer> {
    private T n;

    public NaturalNumber(T n) {
        this.n = n;
    }

    public boolean isEven() {
        return n.intValue() % 2 == 0;
    }
}
```

Este é um exemplo didático baseado na fonte. Em código de produção, avalie se limitar a Integer atende ao objetivo ou se Number/uma abstração mais adequada seria necessária.

### 10. Múltiplos limites

Um parâmetro de tipo pode possuir vários limites:

```java
<T extends B1 & B2 & B3>
```

Se um dos limites for uma classe, ela deve aparecer primeiro. Os demais podem ser interfaces.

```java
class A { }
interface B { }
interface C { }

class D<T extends A & B & C> { }
```

A ordem abaixo é inválida porque a classe A não aparece primeiro:

```java
class D<T extends B & A & C> { } // erro de compilação
```

### 11. Métodos genéricos e limites: comparação

O operador relacional > não pode ser utilizado diretamente para comparar objetos genéricos:

```java
public static <T> int countGreaterThan(T[] array, T element) {
    int count = 0;

    for (T item : array) {
        if (item > element) { // não compila
            count++;
        }
    }

    return count;
}
```

Para comparar objetos, o tipo pode ser limitado pela interface Comparable:

```java
public static <T extends Comparable<T>> int countGreaterThan(
    T[] array,
    T element
) {
    int count = 0;

    for (T item : array) {
        if (item.compareTo(element) > 0) {
            count++;
        }
    }

    return count;
}
```

O limite garante que T disponibilize compareTo, permitindo que o algoritmo compare os elementos sem conhecer sua classe concreta.

### 12. Genéricos, herança e subtipos

A herança entre tipos comuns continua funcionando:

```java
Object someObject = Integer.valueOf(10);
Number number = Integer.valueOf(10);
```

Entretanto, a relação entre argumentos de tipo não é automaticamente transferida para os tipos parametrizados.

**Box<Integer> não é subtipo de Box<Number>**, mesmo que Integer seja subtipo de Number.

```java
public void boxTest(Box<Number> box) {
    // recebe exatamente Box<Number>
}

Box<Integer> integerBox = new Box<>();
// boxTest(integerBox); // não compila
```

Essa regra evita que uma referência Box<Number> receba um Box<Integer> e permita inserir, por exemplo, um Double em uma caixa destinada a Integer.

### 13. Subtipagem preservada ao estender ou implementar tipos genéricos

É possível estender uma classe genérica ou implementar uma interface genérica. Quando o argumento de tipo é preservado, a relação de subtipagem também é preservada.

Exemplo conceitual da hierarquia de coleções:

- ArrayList<String> é subtipo de List<String>.
- List<String> é subtipo de Collection<String>.

A fonte apresenta uma interface PayloadList que estende List:

```java
interface PayloadList<E, P> extends List<E> {
    void setPayload(int index, P value);
}
```

Consequentemente, parametrizações como PayloadList<String, String>, PayloadList<String, Integer> e PayloadList<String, Exception> são subtipos de List<String>, pois mantêm String como argumento E herdado de List<E>.

## 🧠 O que memorizar

- Genéricos parametrizam classes, interfaces e métodos com tipos.
- Parâmetros de tipo representam tipos; parâmetros comuns de métodos representam valores.
- Genéricos aumentam a segurança de tipos em tempo de compilação e reduzem casts.
- T em Box<T> é parâmetro de tipo; Integer em Box<Integer> é argumento de tipo.
- O operador diamante <> permite inferência de argumentos de tipo na instanciação.
- Uma classe ou interface pode declarar vários parâmetros de tipo.
- Tipos brutos omitem os argumentos e reduzem a segurança de tipos.
- Avisos unchecked indicam verificações que o compilador não conseguiu garantir.
- Métodos genéricos declaram seus parâmetros de tipo antes do retorno.
- extends define um limite superior, incluindo limites por classe ou interface.
- Em múltiplos limites, a classe deve aparecer primeiro.
- Comparable<T> permite comparar objetos por compareTo.
- Box<Integer> não é subtipo de Box<Number>.
- A subtipagem é preservada quando uma classe genérica estende ou implementa outra mantendo os argumentos compatíveis.

## 💻 Exemplos de código

Os exemplos desta seção são trechos independentes. Quando houver mais de um tipo público, cada tipo deve ser colocado em seu próprio arquivo com o mesmo nome.

### Exemplo 1 — Caixa genérica

**Arquivo: Box.java**

```java
public class Box<T> {
    private T value;

    public void set(T value) {
        this.value = value;
    }

    public T get() {
        return value;
    }
}
```

**Arquivo: BoxDemo.java**

```java
public class BoxDemo {
    public static void main(String[] args) {
        Box<String> box = new Box<>();
        box.set("Java");

        String value = box.get();
        System.out.println(value);
    }
}
```

### Exemplo 2 — Par de valores

**Arquivo: Pair.java**

```java
public interface Pair<K, V> {
    K getKey();
    V getValue();
}
```

**Arquivo: OrderedPair.java**

```java
public class OrderedPair<K, V> implements Pair<K, V> {
    private final K key;
    private final V value;

    public OrderedPair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    @Override
    public K getKey() {
        return key;
    }

    @Override
    public V getValue() {
        return value;
    }
}
```

**Arquivo: PairDemo.java**

```java
public class PairDemo {
    public static void main(String[] args) {
        Pair<String, Integer> pair =
            new OrderedPair<>("idade", 23);

        System.out.println(pair.getKey());
        System.out.println(pair.getValue());
    }
}
```

### Exemplo 3 — Método genérico com limite

**Arquivo: ArrayUtils.java**

```java
public class ArrayUtils {
    public static <T extends Comparable<T>> int countGreaterThan(
        T[] values,
        T target
    ) {
        int count = 0;

        for (T value : values) {
            if (value.compareTo(target) > 0) {
                count++;
            }
        }

        return count;
    }
}
```

Este método pode ser utilizado com tipos que implementam Comparable de forma compatível, como Integer e String.

## 🔎 Explicação

### Por que Box<T> é mais seguro que Box?

Box sem parâmetro de tipo armazena Object. Isso permite inserir valores de diferentes tipos e só descobrir uma incompatibilidade quando o programa tenta recuperar e converter um valor. Box<T> informa ao compilador qual tipo deve ser armazenado e recuperado.

### Por que <> é chamado de diamante?

O operador diamante representa os argumentos de tipo omitidos na expressão de instanciação. O compilador os infere a partir do contexto. Ele não elimina a parametrização: a variável continua sendo, por exemplo, Box<Integer>.

### Por que evitar tipos brutos?

Um tipo bruto permite operações que não respeitam o argumento de tipo esperado. O compilador emite avisos porque não consegue garantir a segurança de tipos. Evite introduzir tipos brutos em código novo e trate avisos de código legado de maneira explícita.

### Por que um limite é necessário para comparar objetos?

O compilador não sabe se qualquer T possui uma operação de comparação. Ao declarar T extends Comparable<T>, o método exige um contrato que fornece compareTo. Assim, o algoritmo pode comparar objetos sem depender de uma classe específica.

### Por que Box<Integer> não pode ser usado como Box<Number>?

Se essa conversão fosse permitida, um método que recebe Box<Number> poderia inserir um Double em uma caixa que originalmente deveria armazenar apenas Integer. A invariância dos tipos parametrizados evita essa quebra de segurança.

### Quando a subtipagem é preservada?

Quando uma classe ou interface genérica estende ou implementa outra, a relação é definida pelas cláusulas extends e implements. Por exemplo, ArrayList<String> implementa List<String>; o argumento String permanece o mesmo na relação.

## ⚠️ Pontos de atenção

- Tipos primitivos, como int e double, não podem ser usados diretamente como argumentos de tipo. Utilize os wrappers Integer e Double.
- Não confunda declaração de variável com instanciação de objeto.
- O parâmetro T não é uma classe concreta: é uma variável de tipo.
- O operador diamante depende de contexto suficiente para inferência.
- Tipos brutos podem produzir avisos unchecked e permitir erros que só aparecem em execução.
- @SuppressWarnings não corrige uma operação insegura; apenas suprime o aviso no escopo indicado.
- O exemplo da fonte que chama inspect com uma String é intencionalmente inválido quando U extends Number.
- A expressão item > element não compila para objetos genéricos; use um contrato de comparação, como Comparable.
- Em múltiplos limites, a classe deve vir antes das interfaces.
- Box<Integer> não é subtipo de Box<Number>. Não generalize a herança do argumento para o tipo parametrizado.
- O trecho original fornecido possui falhas de tradução em algumas ocorrências de Object, Integer e String. A documentação corrigiu essas referências pelo contexto técnico.
- O exemplo original utiliza new Integer(10), construtor obsoleto nas versões modernas de Java. Prefira Integer.valueOf(10) ou autoboxing.
- A fonte usa IO.println em um exemplo, mas a versão deste material prioriza System.out.println para manter os exemplos convencionais e portáveis.
- A lição fornecida termina na relação entre genéricos, herança e subtipos. Não foram acrescentadas regras de wildcards ou type erasure além das menções contextuais presentes no texto.

## 📝 Resumo

Genéricos permitem criar classes, interfaces e métodos reutilizáveis com segurança de tipos. Parâmetros como T, K e V representam tipos que serão definidos na utilização. O operador diamante simplifica a instanciação por inferência. Tipos brutos devem ser evitados porque enfraquecem as verificações. Métodos genéricos podem declarar limites com extends, garantindo acesso a contratos como Comparable. Por fim, tipos parametrizados são invariantes em relação aos argumentos: Box<Integer> não é subtipo de Box<Number>, embora classes genéricas possam estender ou implementar outras preservando seus argumentos.

## 🏋️ Prática

As atividades abaixo são complementos didáticos elaborados a partir dos conceitos da fonte oficial.

1. **Box:** implemente Box<T> com set e get. Crie uma Box<String> e uma Box<Integer>. Explique o que o compilador impede em cada uma.
2. **Sem genéricos:** implemente uma versão de Box que armazena Object. Insira um String e explique por que o cast é necessário ao recuperar.
3. **OrderedPair:** implemente Pair<K, V> e OrderedPair<K, V>. Instancie pares com String/Integer e String/String.
4. **Diamante:** compare a instanciação com argumentos explícitos e com <>. Explique o que o compilador infere.
5. **Tipo bruto:** crie um exemplo com Box rawBox e observe os avisos ao atribuí-lo a Box<Integer>. Explique por que o aviso existe.
6. **Método genérico:** implemente um método que receba dois valores do mesmo tipo T e retorne um deles. Declare o parâmetro de tipo corretamente.
7. **Limite Number:** crie um método genérico que receba U extends Number e retorne o valor convertido para double.
8. **Comparable:** implemente countGreaterThan para um array de Integer e depois teste com String. Explique qual contrato torna a comparação possível.
9. **Múltiplos limites:** declare um tipo genérico limitado por uma classe e duas interfaces. Coloque os limites na ordem correta.
10. **Invariância:** tente passar Box<Integer> para um método que recebe Box<Number>. Explique a rejeição do compilador e por que ela protege a segurança de tipos.
11. **Subtipagem:** implemente uma interface genérica que estenda outra interface genérica mantendo o mesmo argumento de tipo.

## 🔄 Revisão

Responda sem consultar a documentação:

1. O que são genéricos e qual diferença existe entre parâmetros de tipo e parâmetros comuns?
2. Quais três vantagens principais os genéricos oferecem?
3. Qual problema existe na classe Box que utiliza Object?
4. O que significa T em Box<T> e Integer em Box<Integer>?
5. Qual é a finalidade do operador diamante?
6. O que caracteriza um tipo bruto?
7. O que significa um aviso unchecked?
8. Onde os parâmetros de tipo aparecem na declaração de um método genérico?
9. Qual é a função de extends em um parâmetro de tipo limitado?
10. Qual regra deve ser respeitada quando existem múltiplos limites?
11. Por que o operador > não pode comparar diretamente dois objetos genéricos?
12. Como Comparable<T> permite implementar uma comparação genérica?
13. Por que Box<Integer> não pode ser atribuído a Box<Number>?
14. Em que situação a relação de subtipagem é preservada entre tipos parametrizados?
15. Qual risco existe em utilizar tipos brutos em código novo?

## ✅ Checklist

- [ ]  Consigo explicar o propósito dos genéricos.
- [ ]  Sei diferenciar parâmetro de tipo e argumento de tipo.
- [ ]  Consigo declarar uma classe genérica simples.
- [ ]  Sei utilizar tipos parametrizados e o operador diamante.
- [ ]  Consigo declarar classes e interfaces com múltiplos parâmetros.
- [ ]  Entendo o que são tipos brutos e por que devo evitá-los.
- [ ]  Sei interpretar avisos unchecked.
- [ ]  Consigo declarar e invocar métodos genéricos.
- [ ]  Sei restringir parâmetros de tipo com extends.
- [ ]  Entendo a ordem correta de múltiplos limites.
- [ ]  Sei utilizar Comparable<T> em algoritmos genéricos.
- [ ]  Consigo explicar a invariância de tipos parametrizados.
- [ ]  Sei diferenciar herança entre tipos comuns e subtipagem entre tipos genéricos.

**Fonte oficial:** Introducing Generics — Dev.java

**Caminho:** Learn Java → Getting to Know the Language → Generics, Lambda, and Pattern Matching → Generics → Introducing Generics.

**Última atualização informada pela fonte:** 14 de setembro de 2021.

**Observação editorial:** o texto fornecido contém corrupção de tradução em nomes de tipos e termos Java. As referências foram normalizadas pelo contexto técnico. Os exemplos de Box, Pair, OrderedPair, métodos limitados e subtipagem foram organizados a partir da fonte; os exercícios e alguns exemplos didáticos foram acrescentados para facilitar a prática. Os trechos identificados como erros intencionais não devem ser tratados como código compilável.

**Validação:** conteúdo revisado conceitualmente e organizado no padrão da documentação. Não foi executada compilação nem testes.