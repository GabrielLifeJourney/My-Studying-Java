# Type Erasure

## 🎯 Objetivo

Compreender como o compilador Java aplica o apagamento de tipos (*type erasure*) para implementar genéricos, quais transformações ocorrem em tipos e métodos genéricos, como métodos de ponte preservam o polimorfismo e quais riscos surgem com tipos não reificáveis, *heap pollution* e métodos varargs.

## 📚 Conceitos

### 1. Apagamento de tipos (*type erasure*)

Genéricos oferecem verificações de tipo mais rigorosas em tempo de compilação e permitem programação genérica. Para implementá-los, o compilador:

- Substitui parâmetros de tipo por seus limites; quando não há limite explícito, utiliza `Object`.
- Insere conversões de tipo quando necessárias para preservar a segurança de tipos.
- Gera métodos de ponte quando necessário para preservar o polimorfismo em hierarquias que utilizam genéricos.

Consequentemente, não é criada uma classe diferente para cada argumento de tipo. Os genéricos não exigem uma classe especializada em tempo de execução para cada parametrização.

**Parâmetro sem limite explícito**

Código-fonte:

```java
public class Node<T> {
    private T data;
    private Node<T> next;

    public Node(T data, Node<T> next) {
        this.data = data;
        this.next = next;
    }

    public T getData() {
        return data;
    }
}
```

Representação simplificada após o apagamento:

```java
public class Node {
    private Object data;
    private Node next;

    public Node(Object data, Node next) {
        this.data = data;
        this.next = next;
    }

    public Object getData() {
        return data;
    }
}
```

Como `T` não possui limite explícito, é substituído por `Object`.

**Parâmetro com limite**

```java
public class Node<T extends Comparable<T>> {
    private T data;
    private Node<T> next;

    public Node(T data, Node<T> next) {
        this.data = data;
        this.next = next;
    }

    public T getData() {
        return data;
    }
}
```

Após o apagamento, o primeiro limite de `T` é utilizado:

```java
public class Node {
    private Comparable data;
    private Node next;

    public Node(Comparable data, Node next) {
        this.data = data;
        this.next = next;
    }

    public Comparable getData() {
        return data;
    }
}
```

Neste caso, `T` é substituído por `Comparable`, seu primeiro limite.

### 2. Apagamento de métodos genéricos

O apagamento também se aplica aos parâmetros de tipo declarados em métodos.

Código-fonte:

```java
public static <T> int count(T[] anArray, T elem) {
    int count = 0;

    for (T element : anArray) {
        if (element.equals(elem)) {
            count++;
        }
    }

    return count;
}
```

Como `T` não possui limite explícito, a assinatura efetiva após o apagamento utiliza `Object`:

```java
public static int count(Object[] anArray, Object elem) {
    int count = 0;

    for (Object element : anArray) {
        if (element.equals(elem)) {
            count++;
        }
    }

    return count;
}
```

Com limite explícito, o limite é utilizado:

```java
public static <T extends Shape> void draw(T shape) {
    // ...
}
```

Após o apagamento:

```java
public static void draw(Shape shape) {
    // ...
}
```

### 3. Métodos de ponte (*bridge methods*)

Um método de ponte é um método sintético gerado pelo compilador. Ele pode ser necessário quando uma classe estende uma classe genérica ou implementa uma interface genérica e o apagamento faz com que as assinaturas deixem de coincidir.

Considere:

```java
public class Node<T> {
    public T data;

    public Node(T data) {
        this.data = data;
    }

    public void setData(T data) {
        System.out.println("Node.setData");
        this.data = data;
    }
}
```

```java
public class MyNode extends Node<Integer> {
    public MyNode(Integer data) {
        super(data);
    }

    public void setData(Integer data) {
        System.out.println("MyNode.setData");
        super.setData(data);
    }
}
```

Na classe-base, `setData(T)` é apagado para `setData(Object)`. Na subclasse, `setData(Integer)` continua recebendo `Integer`. Sem uma adaptação, os métodos não teriam assinaturas correspondentes para o mecanismo de sobrescrita.

O compilador gera, conceitualmente, um método de ponte semelhante a este:

```java
class MyNode extends Node {
    // Método sintético gerado pelo compilador.
    public void setData(Object data) {
        setData((Integer) data);
    }

    public void setData(Integer data) {
        System.out.println("MyNode.setData");
        super.setData(data);
    }
}
```

O método de ponte recebe `Object`, converte para `Integer` e delega ao método original. Assim, o polimorfismo é preservado após o apagamento.

**Consequência de misturar tipo bruto e tipo parametrizado**

```java
MyNode mn = new MyNode(5);
Node n = mn; // Tipo bruto: aviso unchecked.

n.setData("Hello"); // ClassCastException em tempo de execução.
Integer value = mn.data;
```

A chamada por meio de `Node` alcança o método de ponte. A conversão de `"Hello"` para `Integer` falha e provoca `ClassCastException`.

### 4. Tipos reificáveis e não reificáveis

Um tipo reificável mantém suas informações de tipo disponíveis em tempo de execução. Entre os exemplos apresentados pela fonte estão:

- Tipos primitivos.
- Tipos não genéricos.
- Tipos brutos (*raw types*).
- Invocações de curingas ilimitados, como `List<?>`.

Um tipo não reificável não possui todas as informações de tipo disponíveis em tempo de execução porque parte delas foi removida pelo apagamento. Exemplos:

- `List<String>`
- `List<Number>`

A JVM não consegue distinguir essas parametrizações apenas pelo tipo genérico em tempo de execução. Por isso, há restrições ao uso de tipos não reificáveis, por exemplo em determinadas expressões `instanceof` e na criação de arrays de tipos parametrizados.

### 5. Poluição do heap (*heap pollution*)

Ocorre quando uma variável de um tipo parametrizado passa a referenciar um objeto que não corresponde ao tipo parametrizado declarado.

Pode surgir, por exemplo, pela combinação de:

- Tipos brutos e tipos parametrizados.
- Conversões não verificadas (*unchecked casts*).
- Operações com arrays e parâmetros varargs de tipos não reificáveis.

Um aviso *unchecked* indica que o compilador não consegue verificar completamente a segurança da operação. Ele não significa necessariamente que a falha já ocorreu, mas sinaliza um risco que precisa ser analisado.

### 6. Varargs com parâmetros não reificáveis

Um método varargs recebe uma quantidade variável de argumentos por meio de uma sintaxe como `T... elements`. O compilador trata esse parâmetro como um array.

Exemplo:

```java
public static <T> void addToList(List<T> list, T... elements) {
    for (T element : elements) {
        list.add(element);
    }
}
```

Como arrays de tipos parametrizados não podem ser criados diretamente e `T` sofre apagamento, o parâmetro varargs pode ser representado como um array cujo tipo efetivo não preserva a parametrização. Isso pode abrir caminho para poluição do heap e gerar um aviso do compilador.

### 7. Exemplo de poluição do heap com varargs

```java
public class ArrayBuilder {
    public static void faultyMethod(List<String>... lists) {
        Object[] objectArray = lists;
        objectArray[0] = Arrays.asList(42);

        String value = lists[0].get(0); // ClassCastException
    }
}
```

A referência `lists` é um array de listas. Como arrays são covariantes, pode ser atribuída a uma referência `Object[]`. Essa referência permite inserir uma lista contendo `Integer`, embora o parâmetro tenha sido declarado como `List<String>...`.

Na leitura posterior, o código espera uma `String`, mas encontra um `Integer`. A conversão implícita necessária provoca `ClassCastException`.

A fonte também apresenta chamadas de `addToList` com listas de strings e com uma lista de listas, além do aviso:

```
warning: [varargs] Possible heap pollution from parameterized vararg type T
```

O aviso aponta a possibilidade de poluição do heap associada ao parâmetro varargs parametrizado.

### 8. Prevenção e supressão de avisos

A anotação `@SafeVarargs` documenta o compromisso de que a implementação não realizará operações inseguras com o parâmetro varargs. Ela deve ser utilizada somente quando essa garantia puder ser sustentada pela implementação.

```java
@SafeVarargs
public static <T> void addToList(List<T> list, T... elements) {
    for (T element : elements) {
        list.add(element);
    }
}
```

A fonte também apresenta a alternativa:

```java
@SuppressWarnings({"unchecked", "varargs"})
```

Essa supressão oculta avisos no escopo em que é aplicada, mas não elimina o risco real nem substitui a análise de segurança. A fonte observa que essa abordagem não suprime avisos emitidos no local da chamada.

## 🧠 O que memorizar

- Apagamento de tipos substitui parâmetros genéricos por seus limites ou por `Object`.
- O primeiro limite declarado é utilizado no apagamento de um parâmetro limitado.
- Métodos genéricos também sofrem apagamento.
- O compilador pode inserir conversões para preservar a segurança de tipos.
- Métodos de ponte são métodos sintéticos que ajudam a preservar o polimorfismo.
- Tipos reificáveis mantêm informações de tipo disponíveis em tempo de execução.
- `List<String>` e `List<Number>` são exemplos de tipos não reificáveis.
- *Heap pollution* ocorre quando uma referência parametrizada aponta para um objeto incompatível com a parametrização declarada.
- Varargs é tratado como array; combinado com tipos não reificáveis, pode permitir poluição do heap.
- `@SafeVarargs` documenta uma garantia de implementação segura; não deve ser usada para esconder uma implementação insegura.
- `@SuppressWarnings` suprime avisos, mas não corrige a causa do risco.

## 💻 Exemplos de código

Os trechos abaixo são exemplos independentes para estudo. Eles não formam um único programa compilável. Exemplos que usam `List`, `Arrays` ou `System.out` precisam dos imports e da estrutura de classe apropriados. O método de ponte é ilustrativo: o código-fonte da aplicação não deve declarar manualmente o método sintético gerado pelo compilador.

### Exemplo 1 — Apagamento de um parâmetro sem limite

```java
class Box<T> {
    private T value;

    Box(T value) {
        this.value = value;
    }

    T getValue() {
        return value;
    }
}
```

Após o apagamento, o parâmetro `T` é representado por `Object`.

### Exemplo 2 — Apagamento com limite

```java
class Box<T extends Number> {
    private T value;

    Box(T value) {
        this.value = value;
    }

    T getValue() {
        return value;
    }
}
```

O limite `Number` é utilizado na representação apagada.

### Exemplo 3 — Método genérico

```java
static <T> void print(T value) {
    System.out.println(value);
}
```

O parâmetro de tipo não limitado é apagado para `Object`.

### Exemplo 4 — Varargs parametrizado

```java
static <T> void display(T... values) {
    for (T value : values) {
        System.out.println(value);
    }
}
```

O parâmetro varargs é tratado como array; por ser parametrizado, pode gerar aviso de segurança.

## 🔎 Explicação

### Por que o Java utiliza apagamento de tipos?

O apagamento permite implementar genéricos sem criar uma classe de execução diferente para cada parametrização. O compilador realiza as transformações necessárias e mantém verificações de tipo no código-fonte.

### Por que o limite usado é o primeiro?

Quando um parâmetro possui limites, o apagamento substitui o parâmetro pelo primeiro limite declarado. No exemplo `T extends Comparable<T>`, a representação apagada utiliza `Comparable`.

### Qual é a função do método de ponte?

Ele adapta a assinatura apagada à assinatura especializada da subclasse. No exemplo, recebe `Object`, converte para `Integer` e encaminha a chamada. Isso preserva o comportamento polimórfico esperado.

### Por que ocorre a ClassCastException no exemplo MyNode?

A referência de tipo bruto permite chamar `setData` com uma `String`. O método de ponte tenta converter esse argumento para `Integer`, e a conversão falha.

### Qual é a diferença entre tipo reificável e não reificável?

O tipo reificável mantém suas informações disponíveis em tempo de execução. O não reificável depende de informações genéricas removidas pelo apagamento, como ocorre com `List<String>`.

### Como varargs pode provocar heap pollution?

O parâmetro varargs é representado como array. Quando o tipo formal é parametrizado e não reificável, a representação em tempo de execução não preserva a parametrização. Uma referência de array mais ampla pode permitir armazenar um valor incompatível, que falha quando for recuperado com o tipo esperado.

### Anotação de segurança é correção automática?

Não. `@SafeVarargs` expressa uma garantia que o programador assume sobre a implementação. Ela não transforma operações inseguras em seguras. `@SuppressWarnings` apenas reduz avisos de compilação no escopo indicado.

## ⚠️ Pontos de atenção

- O apagamento é uma transformação realizada pelo compilador; não significa que o código-fonte deixa de ser genérico.
- Não confunda a representação apagada com a assinatura que o programador escreve.
- Métodos de ponte são sintéticos e podem aparecer em rastreamentos de pilha, embora normalmente não precisem ser escritos manualmente.
- Tipos brutos permitem contornar parte das verificações genéricas e podem introduzir erros em tempo de execução.
- A conversão que falha no exemplo de `MyNode` ocorre no método de ponte, ao converter `Object` para `Integer`.
- `List<String>` e `List<Number>` não são distinguíveis pela JVM como parametrizações genéricas em tempo de execução.
- Não confunda tipo não reificável com tipo inválido: ele pode ser usado em muitos contextos, mas existem restrições específicas.
- O exemplo de `faultyMethod` depende da combinação de varargs, array, tipo bruto de execução e atribuição por uma referência `Object[]`.
- Um aviso *unchecked* ou *varargs* deve ser investigado. Suprimi-lo não elimina uma possível poluição do heap.
- Use `@SafeVarargs` somente quando a implementação realmente cumprir o contrato de segurança.
- A fonte recebida contém trechos com tradução automática defeituosa e mistura de português e inglês. A documentação normaliza os nomes e a redação, preservando os exemplos e conceitos centrais.
- Não foi executada compilação nem teste dos exemplos desta documentação.

## 📝 Resumo

O apagamento de tipos transforma parâmetros genéricos em seus limites ou em `Object`, insere conversões quando necessárias e pode gerar métodos de ponte para preservar o polimorfismo. Em tempo de execução, tipos parametrizados como `List<String>` não mantêm todas as informações genéricas. Essa limitação exige cuidado com tipos brutos, arrays e varargs parametrizados. A combinação inadequada desses recursos pode causar *heap pollution* e falhas como `ClassCastException`. Anotações como `@SafeVarargs` e `@SuppressWarnings` não substituem uma implementação efetivamente segura.

## 🏋️ Prática

Atividades didáticas complementares baseadas no conteúdo da fonte. Resolva primeiro sem consultar respostas prontas.

1. Escreva uma classe `Box<T>` e descreva como ela fica após o apagamento quando `T` não possui limite.
2. Altere a classe para `Box<T extends Number>`. Identifique o tipo utilizado no apagamento.
3. Escreva um método genérico `<T> void print(T value)` e descreva sua representação após o apagamento.
4. Explique a diferença entre `Node<T>.setData(T)` e a assinatura apagada `Node.setData(Object)`.
5. Reproduza o exemplo de `Node<T>` e `MyNode extends Node<Integer>`. Identifique a função do método de ponte.
6. Explique por que `n.setData("Hello")` pode compilar com tipo bruto e falhar em tempo de execução.
7. Classifique `int`, `String`, `List<?>` e `List<String>` como reificáveis ou não reificáveis, justificando.
8. Explique com suas palavras o que é *heap pollution*.
9. Analise o exemplo `faultyMethod(List<String>... lists)` e identifique em qual atribuição o tipo incompatível entra no array.
10. Explique por que a falha só aparece quando o elemento é recuperado como `String`.
11. Escreva um método varargs genérico e interprete o aviso que o compilador pode emitir.
12. Diferencie o propósito de `@SafeVarargs` e `@SuppressWarnings`.

## 🔄 Revisão

Responda sem consultar a documentação:

1. O que é apagamento de tipos?
2. O que acontece com um parâmetro genérico sem limite explícito?
3. O que acontece com um parâmetro que possui limite?
4. O apagamento também se aplica a métodos genéricos?
5. Para que servem as conversões inseridas pelo compilador?
6. O que é um método de ponte e por que ele é gerado?
7. Como o método de ponte participa do exemplo de `MyNode`?
8. Por que o uso de tipo bruto pode permitir uma chamada que falha depois?
9. O que caracteriza um tipo reificável?
10. Por que `List<String>` é não reificável?
11. Defina *heap pollution*.
12. Por que parâmetros varargs são relevantes para esse problema?
13. Como a atribuição para `Object[]` permite inserir uma lista incompatível?
14. Qual é a diferença entre `@SafeVarargs` e `@SuppressWarnings`?
15. Por que suprimir um aviso não prova que o código é seguro?

## ✅ Checklist

- [ ]  Sei explicar o objetivo do apagamento de tipos.
- [ ]  Sei identificar a substituição de parâmetros sem limite por `Object`.
- [ ]  Sei identificar a substituição de parâmetros limitados pelo primeiro limite.
- [ ]  Entendo que métodos genéricos também sofrem apagamento.
- [ ]  Entendo o papel das conversões inseridas pelo compilador.
- [ ]  Sei explicar o propósito dos métodos de ponte.
- [ ]  Consigo acompanhar o exemplo de `Node` e `MyNode`.
- [ ]  Sei explicar por que o uso de tipo bruto pode provocar `ClassCastException`.
- [ ]  Consigo diferenciar tipos reificáveis e não reificáveis.
- [ ]  Sei definir *heap pollution*.
- [ ]  Entendo por que varargs parametrizado pode gerar avisos.
- [ ]  Consigo explicar a vulnerabilidade do exemplo com `Object[]`.
- [ ]  Sei distinguir `@SafeVarargs` de `@SuppressWarnings`.
- [ ]  Entendo que suprimir avisos não corrige operações inseguras.

**Fonte oficial:** Type Erasure — Dev.java

**Caminho na documentação oficial:** Learn Java → Getting to Know the Language → Generics, Lambda, and Pattern Matching → Generics → Type Erasure.

**Última atualização informada pela fonte:** 14 de setembro de 2021.

**Observação editorial:** o conteúdo foi organizado a partir do material fornecido. A redação foi normalizada onde havia mistura de idiomas ou falhas de tradução. A prática e a revisão são complementos didáticos, não exercícios originais da Oracle.

**Validação:** revisão conceitual e organização documental. Não foi executada compilação nem testes.