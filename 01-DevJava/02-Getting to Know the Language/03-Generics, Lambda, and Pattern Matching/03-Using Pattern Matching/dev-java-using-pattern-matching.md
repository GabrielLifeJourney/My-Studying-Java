# Using Pattern Matching

## 🎯 Objetivo

Compreender como o pattern matching reduz verificações de tipo e conversões explícitas, utilizando padrões de tipo em `instanceof` e `switch`, guardas com `when` e desconstrução de records. Identificar também a disponibilidade das funcionalidades por versão do Java e as restrições de escopo e compatibilidade dos padrões.

## 📚 Conceitos

### 1. O que é pattern matching?

Pattern matching é uma forma de verificar se um valor corresponde a determinado padrão e, quando corresponde, extrair ou vincular informações desse valor.

O processo pode ser entendido por três elementos:

1. **Alvo da correspondência (matched target):** o valor que será analisado.
2. **Padrão (pattern):** a condição estrutural ou de tipo que o valor precisa satisfazer.
3. **Resultado da correspondência:** as variáveis que ficam disponíveis quando o padrão corresponde.

O material introdutório usa expressões regulares como analogia. Uma expressão regular procura um padrão em uma sequência de caracteres e fornece informações sobre a ocorrência encontrada. No Java, os recursos abordados nesta lição aplicam a ideia a tipos, estruturas de dados e seletores de `switch`.

### 2. Pattern matching com instanceof

Desde Java 16, é possível declarar uma variável diretamente no teste `instanceof`:

```java
public void print(Object value) {
    if (value instanceof String text) {
        System.out.println("String com tamanho " + text.length());
    } else {
        System.out.println("Não é uma String");
    }
}
```

Nesse exemplo:

- Alvo: `value`.
- Padrão: `String text`.
- Resultado: se `value` for compatível com `String`, a variável `text` será vinculada ao mesmo objeto, com tipo estático `String`.

Esse padrão é chamado **type pattern** (padrão de tipo). O tipo testado também pode ser uma interface ou uma classe compatível com o tipo do alvo:

```java
if (value instanceof CharSequence sequence) {
    System.out.println(sequence.length());
}
```

Como `String` implementa `CharSequence`, uma instância de `String` também corresponde a esse padrão.

### 3. Escopo e fluxo de controle da pattern variable

A variável declarada no padrão só pode ser utilizada nos pontos em que o compilador consegue provar que a correspondência ocorreu.

É permitido utilizá-la no lado direito de `&&`, porque essa parte só é avaliada quando a primeira condição é verdadeira:

```java
if (value instanceof String text && !text.isEmpty()) {
    System.out.println(text.length());
}
```

Também é possível utilizar a variável depois de uma verificação negativa que obrigatoriamente encerra o fluxo quando a correspondência falha:

```java
public void print(Object value) {
    if (!(value instanceof String text)) {
        return;
    }

    System.out.println(text.length());
}
```

O compilador sabe que, ao chegar à última linha, o método só pode ter continuado se `value` correspondeu ao padrão.

Por outro lado, este código não permite utilizar `text` depois do `if`:

```java
if (!(value instanceof String text)) {
    System.out.println("Não é uma String");
}

// Não compila: o fluxo pode chegar aqui sem que text tenha sido vinculada.
System.out.println(text.length());
```

A regra depende do fluxo de controle, não apenas da proximidade textual entre a declaração e o uso.

### 4. Padrões incompatíveis

O compilador rejeita alguns testes quando consegue determinar que o tipo do alvo nunca poderá corresponder ao tipo do padrão.

```java
Double pi = Math.PI;

// Não compila: Double é final e não pode ser uma String.
if (pi instanceof String text) {
    System.out.println(text);
}
```

O objetivo é impedir verificações impossíveis. A compatibilidade depende da relação entre os tipos e das possibilidades de conversão de referência permitidas pela linguagem.

### 5. Código mais simples com instanceof

Um uso comum é implementar `equals()`. A forma tradicional verifica o tipo e depois faz cast:

```java
public boolean equals(Object other) {
    if (!(other instanceof Point)) {
        return false;
    }

    Point point = (Point) other;
    return x == point.x && y == point.y;
}
```

Com pattern matching, a verificação e a vinculação podem ocorrer juntas:

```java
public boolean equals(Object other) {
    return other instanceof Point point
            && x == point.x
            && y == point.y;
}
```

O operador `&&` garante que os acessos a `point` só sejam avaliados se o objeto corresponder ao padrão.

### 6. Pattern matching com switch

Pattern matching for switch tornou-se funcionalidade final no Java 21. Antes disso, passou por versões de preview no Java 17, 18, 19 e 20.

Ele permite associar diferentes padrões aos rótulos `case` de uma instrução ou expressão `switch`.

Exemplo sem pattern matching:

```java
Object value = ...;
String formatted;

if (value instanceof Integer number) {
    formatted = String.format("int %d", number);
} else if (value instanceof Long number) {
    formatted = String.format("long %d", number);
} else if (value instanceof Double number) {
    formatted = String.format("double %f", number);
} else {
    formatted = String.format("Object %s", value);
}
```

A mesma decisão pode ser expressa com `switch`:

```java
Object value = ...;

String formatted = switch (value) {
    case Integer number -> String.format("int %d", number);
    case Long number    -> String.format("long %d", number);
    case Double number  -> String.format("double %f", number);
    default             -> String.format("Object %s", value);
};
```

Cada `case` utiliza um padrão de tipo e vincula uma variável para o valor correspondente. Como é uma expressão, o `switch` produz um resultado que pode ser atribuído a uma variável.

**Atenção à complexidade:** o texto original afirma que uma cadeia `if/else` tem necessariamente custo O(n) e que `switch` tem necessariamente custo O(1). Essa afirmação é simplificada e não é uma garantia da linguagem Java. A complexidade e o desempenho dependem dos tipos de seleção, do código gerado e da implementação da JVM. Não escolha `switch` com base nessa afirmação; escolha-o principalmente pela clareza semântica e pela estrutura da decisão.

### 7. Guarded patterns com when

Em um `if`, é possível combinar o padrão com uma condição booleana usando `&&`. Em um rótulo `case`, essa sintaxe não é utilizada. Para adicionar uma condição ao padrão de um `switch`, utiliza-se `when`:

```java
Object value = ...;

String formatted = switch (value) {
    case String text when !text.isEmpty() ->
            String.format("Non-empty string %s", text);
    default ->
            String.format("Object %s", value);
};
```

A expressão `String text when !text.isEmpty()` é um **guarded pattern** (padrão com guarda):

- `String text` verifica o tipo e vincula a variável.
- `when !text.isEmpty()` acrescenta uma condição booleana.
- O corpo do `case` é escolhido quando o padrão e a guarda são satisfeitos.

A guarda pode utilizar a pattern variable declarada no próprio padrão.

### 8. Record patterns

Record patterns tornaram-se funcionais finais no Java 21; estiveram em preview no Java 19 e 20.

Um `record` declara componentes que podem ser acessados por métodos de acesso gerados pelo compilador:

```java
public record Point(int x, int y) {}
```

Um record pattern permite verificar o tipo do objeto e extrair seus componentes em uma única operação:

```java
Object value = ...;

if (value instanceof Point(int x, int y)) {
    System.out.println("x = " + x + ", y = " + y);
}
```

Se `value` for um `Point`, os componentes são obtidos pelos métodos de acesso correspondentes e vinculados às variáveis `x` e `y`.

O padrão segue a estrutura dos componentes declarados no record, isto é, a estrutura do construtor canônico. Um construtor adicional com menos parâmetros não cria uma nova forma de record pattern:

```java
record Point(int x, int y) {
    Point(int x) {
        this(x, 0);
    }
}

// Não compila: o record possui dois componentes.
if (value instanceof Point(int x)) {
    // ...
}
```

### 9. Inferência de tipos e padrões aninhados

É possível utilizar `var` para deixar o compilador inferir o tipo do componente:

```java
record Point(double x, double y) {}

Object value = ...;

if (value instanceof Point(var x, var y)) {
    // x e y são double.
}
```

Também é possível utilizar padrões de tipo mais específicos para os componentes, desde que sejam compatíveis com os tipos declarados no record.

Exemplo com um componente declarado como `Object`:

```java
record Box(Object content) {}

Object value = ...;

switch (value) {
    case Box(String text) ->
            System.out.println("Contém texto: " + text);
    case Box(Integer number) ->
            System.out.println("Contém inteiro: " + number);
    default ->
            System.out.println("Contém outro tipo");
}
```

Se o componente for declarado como `CharSequence`, um padrão `String` é possível, pois `String` implementa essa interface. Um padrão `Integer` não é possível nesse contexto.

Record patterns não realizam boxing ou unboxing para fazer a correspondência entre componentes. Por exemplo, um componente declarado como `Integer` não pode ser desconstruído diretamente com um padrão de tipo primitivo `int`.

Padrões também podem ser aninhados:

```java
record Point(double x, double y) {}
record Circle(Point center, double radius) {}

Object value = ...;

if (value instanceof Circle(Point(var x, var y), var radius)) {
    System.out.println(x + ", " + y + ", raio " + radius);
}
```

O padrão externo reconhece `Circle`; o padrão interno desconstrói seu componente `Point`.

### 10. Evolução e versões

As funcionalidades descritas nesta página não foram finalizadas todas na mesma versão:

| Recurso | Versão final |
| --- | --- |
| Pattern matching para `instanceof` | Java 16 |
| Record | Java 16 |
| Pattern matching para `switch` | Java 21 |
| Record patterns | Java 21 |
| Guardas `when` em pattern matching para `switch` | Java 21 |

A evolução do pattern matching é acompanhada pelo projeto Amber do OpenJDK. Recursos em preview ou em discussão podem mudar e exigem atenção à versão do JDK e às regras de preview aplicáveis. Esta documentação trata dos recursos finais descritos acima, não de propostas futuras.

## 🧠 O que memorizar

- Pattern matching combina verificação de correspondência e vinculação de variáveis.
- Em `instanceof`, o padrão de tipo tem a forma `Tipo variável`.
- A pattern variable só pode ser utilizada quando o fluxo garante que a correspondência ocorreu.
- `&&` permite utilizar a variável no lado direito quando o teste anterior foi verdadeiro.
- Uma verificação negativa seguida de `return` ou `throw` pode tornar a variável disponível depois do `if`.
- Pattern matching para `instanceof` é final desde Java 16.
- Pattern matching para `switch` e record patterns são finais desde Java 21.
- `when` acrescenta uma guarda booleana a um padrão de `case`.
- Record patterns desconstrói os componentes de um record, inclusive com padrões aninhados.
- `var` permite inferir o tipo de um componente em um record pattern.

## 💻 Exemplos de código

Os trechos são independentes e pressupõem Java 21 ou superior quando utilizam `switch` com padrões ou record patterns. Os exemplos com `Point`, `Circle` e `Box` incluem suas declarações de record; se forem transformados em tipos públicos separados, cada tipo público deverá ficar em seu próprio arquivo.

### Exemplo 1 — instanceof com pattern variable

```java
static int lengthOf(Object value) {
    if (value instanceof String text) {
        return text.length();
    }
    return 0;
}
```

### Exemplo 2 — Verificação com guarda no switch

```java
static String describe(Object value) {
    return switch (value) {
        case String text when !text.isBlank() -> "Texto: " + text;
        case String text -> "Texto vazio ou em branco";
        case Integer number -> "Inteiro: " + number;
        default -> "Outro valor";
    };
}
```

### Exemplo 3 — Desconstrução de record

```java
record User(String name, int age) {}

static void printUser(Object value) {
    if (value instanceof User(String name, int age)) {
        System.out.println(name + " — " + age);
    }
}
```

### Exemplo 4 — Record pattern aninhado

```java
record Point(int x, int y) {}
record Rectangle(Point topLeft, Point bottomRight) {}

static void printRectangle(Object value) {
    if (value instanceof Rectangle(
            Point(var x1, var y1),
            Point(var x2, var y2))) {
        System.out.println(x1 + ", " + y1 + " -> " + x2 + ", " + y2);
    }
}
```

## 🔎 Explicação

### Pattern matching substitui instanceof?

Não. Ele estende o uso de `instanceof`. O operador continua verificando compatibilidade de tipo; a novidade é permitir declarar a variável correspondente no próprio padrão, evitando um cast explícito posterior.

### Por que a pattern variable não está sempre disponível?

Porque o compilador precisa garantir que a correspondência aconteceu antes de permitir o acesso. Essa análise é feita considerando o fluxo de controle e os caminhos possíveis de execução.

### Qual é a diferença entre pattern matching em instanceof e em switch?

- `instanceof`: normalmente verifica um padrão em uma condição.
- `switch`: permite selecionar entre vários padrões e produzir um resultado ou executar um bloco correspondente.

### O que a guarda when acrescenta?

Uma condição booleana adicional. O padrão pode corresponder ao tipo, mas o corpo daquele `case` só será selecionado se a guarda também for verdadeira.

### O que significa desconstruir um record?

Significa extrair seus componentes por meio dos acessores gerados para o record e vinculá-los a variáveis, sem precisar chamar manualmente cada acessor.

## ⚠️ Pontos de atenção

- A página de origem foi atualizada em 21 de dezembro de 2022 e descreve o estado da funcionalidade naquele período. As versões finais devem ser consideradas conforme a tabela desta documentação.
- Preview features são recursos experimentais de uma versão específica do JDK. Não devem ser tratados como funcionalidades finais nem presumidos disponíveis sem configuração apropriada.
- O exemplo original `Object o == ...;` contém erro de sintaxe. A atribuição correta é `Object o = ...;`.
- O exemplo original de `switch` usa nomes de variáveis que podem causar conflito de escopo. Os exemplos desta documentação usam nomes distintos para reduzir ambiguidades.
- A afirmação de que `if/else-if` é sempre O(n) e `switch` sempre O(1) não é uma garantia da linguagem Java. Não utilize essa simplificação como regra de análise de complexidade.
- O padrão de tipo precisa ser compatível com o tipo do alvo ou componente; padrões impossíveis são rejeitados pelo compilador.
- Record patterns seguem os componentes do record e não a lista de construtores auxiliares.
- Record patterns não fazem boxing nem unboxing para compatibilizar tipos primitivos e wrappers.
- A correspondência de um record utiliza seus métodos de acesso; implementações personalizadas desses métodos podem executar lógica adicional.
- Os exemplos foram revisados conceitualmente, mas não foram compilados nem executados.

## 📝 Resumo

Pattern matching permite verificar se um valor corresponde a um padrão e vincular variáveis de forma segura. Em `instanceof`, reduz a necessidade de casts explícitos e depende da análise de fluxo para definir o escopo da variável. Em `switch`, permite selecionar entre padrões de tipo e adicionar condições com `when`. Com record patterns, é possível desconstruir componentes de records e combinar padrões aninhados. As funcionalidades finais centrais desta lição estão disponíveis desde Java 16 e Java 21, conforme o recurso.

## 🏋️ Prática

Resolva sem copiar os exemplos:

1. Escreva um método que recebe `Object` e imprime o tamanho quando o valor for uma `String`, utilizando pattern matching para `instanceof`.
2. Explique por que a variável declarada no padrão pode ser utilizada no lado direito de `&&`.
3. Reescreva uma verificação tradicional com `instanceof` e cast utilizando pattern matching.
4. Faça uma verificação negativa com `return` e explique por que a pattern variable fica disponível depois do `if`.
5. Crie uma expressão `switch` que trate `Integer`, `Long`, `Double` e um caso padrão.
6. Acrescente um `case String text when ...` para diferenciar strings em branco de strings com conteúdo.
7. Declare um record `Product(String name, double price)` e desconstrua seus componentes com `instanceof`.
8. Crie um record que contenha outro record e escreva um padrão aninhado para extrair os componentes.
9. Explique por que um padrão `Integer` não é válido para um componente declarado como `CharSequence`.
10. Identifique a versão final de Java de cada recurso estudado: pattern matching para `instanceof`, pattern matching para `switch` e record patterns.

## 🔄 Revisão

1. Quais são os três elementos fundamentais apresentados na ideia de pattern matching?
2. O que é uma pattern variable?
3. Em quais condições o compilador permite utilizar essa variável após um `if`?
4. Qual versão tornou final o pattern matching para `instanceof`?
5. O que o pattern matching para `switch` acrescenta aos rótulos `case`?
6. Para que serve a cláusula `when`?
7. O que um record pattern faz?
8. Por que um record pattern segue os componentes do construtor canônico?
9. Qual é a função de `var` em um record pattern?
10. Por que a afirmação de complexidade O(1) para qualquer `switch` não deve ser tratada como garantia da linguagem?

## ✅ Checklist

- [ ]  Sei explicar alvo, padrão e resultado da correspondência.
- [ ]  Consigo utilizar pattern matching com `instanceof`.
- [ ]  Entendo o escopo da pattern variable e a análise de fluxo.
- [ ]  Sei utilizar `&&` com uma pattern variable.
- [ ]  Consigo reconhecer padrões incompatíveis que geram erro de compilação.
- [ ]  Sei utilizar padrões de tipo em `switch`.
- [ ]  Entendo e consigo escrever uma guarda com `when`.
- [ ]  Consigo desconstruir records com record patterns.
- [ ]  Entendo inferência com `var` e padrões aninhados.
- [ ]  Sei identificar as versões em que os recursos se tornaram finais.
- [ ]  Não confundo recursos finais com recursos preview ou propostas futuras.

**Fonte oficial:** Using Pattern Matching — Dev.java

**Referência complementar:** Project Amber — OpenJDK

**Caminho:** Learn Java → Getting to Know the Language → Generics, Lambda, and Pattern Matching → Using Pattern Matching.

**Última atualização informada pela fonte:** 21 de dezembro de 2022.

**Observação editorial:** conteúdo organizado a partir do material fornecido. Foram corrigidos erros de sintaxe e identificadas afirmações simplificadas ou inconsistências do texto original. As versões finais foram explicitadas para evitar confusão entre recursos finalizados e recursos preview. Explicações, exemplos, prática e revisão são complementos didáticos.

**Validação:** revisão conceitual e organização documental. Não houve compilação nem execução dos exemplos.