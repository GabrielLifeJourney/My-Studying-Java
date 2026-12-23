# Wildcards

## 🎯 Objetivo

Compreender como os curingas (`?`) tornam métodos e referências genéricas mais flexíveis, utilizando limites superiores (`extends`), limites inferiores (`super`) e curingas ilimitados. Entender também a relação entre curingas e subtipagem, a captura de curingas e os critérios para escolher a forma adequada.

## 📚 Conceitos

### 1. Curingas com limite superior — `? extends T`

Um curinga com limite superior representa um tipo desconhecido que é `T` ou algum subtipo de `T`.

A palavra-chave `extends` é utilizada tanto para limites baseados em classes quanto em interfaces, mesmo quando a relação concreta é de implementação.

Exemplo:

```java
public static void process(List<? extends Foo> list) {
    for (Foo element : list) {
        // Pode acessar os métodos disponíveis em Foo.
    }
}
```

O método aceita listas parametrizadas por `Foo` ou por qualquer subtipo de `Foo`. Os elementos podem ser lidos como `Foo`.

Um caso numérico:

```java
public static double sumOfList(List<? extends Number> list) {
    double sum = 0.0;

    for (Number number : list) {
        sum += number.doubleValue();
    }

    return sum;
}
```

Esse método pode receber, por exemplo, `List<Integer>` e `List<Double>`, pois ambos os tipos de elemento são subtipos de `Number`.

```java
List<Integer> integers = Arrays.asList(1, 2, 3);
List<Double> decimals = Arrays.asList(1.2, 2.3, 3.5);

System.out.println(sumOfList(integers)); // 6.0
System.out.println(sumOfList(decimals)); // 7.0
```

O limite superior é especialmente útil quando o método recebe dados para ler e precisa tratá-los como um tipo base.

### 2. Curinga ilimitado — `?`

O curinga ilimitado é representado por `?` sem limite:

```java
List<?> values;
```

Ele representa uma lista cujo tipo de elemento é desconhecido. É útil quando o código:

- Só precisa utilizar operações que não dependem do parâmetro genérico, como `size()` e `clear()`.
- Precisa ler os elementos como `Object`.
- Não precisa inserir valores não nulos de um tipo específico.

Compare:

```java
public static void printList(List<Object> list) {
    for (Object element : list) {
        System.out.println(element);
    }
}
```

Esse método não aceita `List<Integer>` nem `List<String>`, pois tipos genéricos parametrizados são invariantes.

A versão com curinga aceita listas de diferentes tipos:

```java
public static void printList(List<?> list) {
    for (Object element : list) {
        System.out.println(element);
    }
}
```

```java
List<Integer> integers = Arrays.asList(1, 2, 3);
List<String> words = Arrays.asList("um", "dois", "três");

printList(integers);
printList(words);
```

Para qualquer tipo concreto `A`, `List<A>` é subtipo de `List<?>`.

**Diferença essencial:**

- `List<Object>`: lista cujo tipo de elemento é especificamente `Object`; aceita objetos e seus subtipos.
- `List<?>`: lista de tipo de elemento desconhecido; permite leitura como `Object`, mas não permite inserir valores arbitrários.

Em `List<?>`, a inserção de `null` é permitida. Métodos como `size()` e `clear()` também podem ser chamados.

### 3. Curingas com limite inferior — `? super T`

Um curinga com limite inferior representa um tipo desconhecido que é `T` ou algum supertipo de `T`.

Sintaxe:

```java
List<? super Integer> values;
```

Essa referência pode receber listas de `Integer`, `Number` ou `Object`.

Exemplo:

```java
public static void addNumbers(List<? super Integer> list) {
    for (int i = 1; i <= 10; i++) {
        list.add(i);
    }
}
```

O método pode inserir valores `Integer` porque o tipo concreto da lista é garantidamente `Integer` ou um supertipo de `Integer`.

O limite inferior é adequado quando o método fornece ou escreve valores em uma estrutura genérica.

Um curinga pode ter limite superior ou inferior, mas não ambos simultaneamente.

### 4. Curingas e subtipagem

A herança entre classes comuns não torna automaticamente os tipos genéricos correspondentes subtipos.

```java
class A { }
class B extends A { }

B b = new B();
A a = b; // válido
```

Mas a relação não se transfere diretamente para listas:

```java
List<B> listB = new ArrayList<>();
List<A> listA = listB; // erro de compilação
```

Mesmo que `B` seja subtipo de `A`, `List<B>` não é subtipo de `List<A>`.

O tipo comum que pode representar ambas é `List<?>`.

Curingas limitados podem expressar relações compatíveis:

```java
List<Integer> integers = new ArrayList<>();

List<? extends Number> numbers = integers;
```

Como `Integer` estende `Number`, uma lista de inteiros pode ser referenciada por `List<? extends Number>`.

Da mesma forma:

```java
List<Integer> integers = new ArrayList<>();

List<? super Integer> writable = integers;
```

Uma lista de inteiros também pode ser referenciada por `List<? super Integer>`.

Essas referências não significam que seja seguro inserir qualquer subtipo ou supertipo: as operações de escrita continuam limitadas pelo tipo que o compilador consegue garantir.

### 5. Captura de curingas e métodos auxiliares

A captura de curingas ocorre quando o compilador associa um tipo específico, porém desconhecido pelo código-fonte, a um curinga durante a análise de uma expressão.

Considere:

```java
void foo(List<?> list) {
    list.set(0, list.get(0)); // erro de compilação
}
```

Embora a intenção seja devolver à lista o mesmo elemento que foi lido, o compilador não consegue provar que o valor lido e o valor escrito correspondem ao mesmo tipo capturado. O valor de `get()` pode ser tratado como `Object`, enquanto `set()` exige o tipo específico capturado.

Um método auxiliar genérico permite capturar esse tipo:

```java
public class WildcardFixed {

    void foo(List<?> list) {
        fooHelper(list);
    }

    private <T> void fooHelper(List<T> list) {
        list.set(0, list.get(0));
    }
}
```

Na chamada do método auxiliar, a inferência determina `T` como o tipo capturado da lista. Assim, o valor lido e o valor escrito possuem o mesmo tipo.

Por convenção, métodos auxiliares podem receber o nome do método original acrescido de `Helper`.

### 6. Quando a operação é realmente inválida

Nem todo erro envolvendo captura de curinga pode ser resolvido com um método auxiliar.

Considere:

```java
void swapFirst(
    List<? extends Number> first,
    List<? extends Number> second
) {
    Number temp = first.get(0);
    first.set(0, second.get(0)); // não compila
    second.set(0, temp);         // não compila
}
```

As duas listas podem ter tipos concretos diferentes, como `List<Integer>` e `List<Double>`. O fato de ambas estenderem `Number` não significa que aceitem elementos umas das outras.

Copiar um `Integer` para uma lista de `Double`, por exemplo, seria incorreto. O compilador impede essa operação para preservar a segurança de tipos.

Portanto, é necessário distinguir:

- **Limitação de inferência:** a operação é segura, mas o compilador precisa de um método auxiliar para preservar a identidade do tipo capturado.
- **Incompatibilidade real:** a operação não é segura para todos os tipos concretos aceitos pela assinatura; um método auxiliar não corrige o problema.

### 7. Diretrizes para o uso de curingas

A fonte utiliza a distinção entre variáveis de entrada (`in`) e saída (`out`):

- **Entrada (`in`):** fornece dados ao código. Use curinga com limite superior, `? extends T`.
- **Saída (`out`):** recebe dados produzidos pelo código. Use curinga com limite inferior, `? super T`.
- Se o código só precisa acessar operações de `Object` ou operações que não dependem do parâmetro genérico, considere `?`.
- Se a mesma variável precisa ser usada tanto para leitura quanto para escrita de valores do tipo genérico, normalmente não use curinga.

Essas orientações não devem ser aplicadas mecanicamente ao tipo de retorno de métodos. A fonte recomenda evitar curingas como tipo de retorno, pois isso transfere a complexidade do curinga para quem utiliza o método.

### 8. Limite superior não significa somente leitura absoluta

Uma referência `List<? extends NaturalNumber>` permite ler elementos como `NaturalNumber`, mas não permite adicionar arbitrariamente um novo `NaturalNumber`.

Exemplo:

```java
class NaturalNumber {
    private final int value;

    NaturalNumber(int value) {
        this.value = value;
    }
}

class EvenNumber extends NaturalNumber {
    EvenNumber(int value) {
        super(value);
    }
}
```

```java
List<EvenNumber> evenNumbers = new ArrayList<>();
List<? extends NaturalNumber> numbers = evenNumbers;

numbers.add(new NaturalNumber(35)); // erro de compilação
```

Se a inserção fosse permitida, seria possível colocar um `NaturalNumber` comum dentro de uma lista que concretamente aceita apenas `EvenNumber`.

Ainda são possíveis operações como:

- Adicionar `null`.
- Invocar `clear()`.
- Obter um iterador e chamar `remove()`.
- Ler elementos e trabalhar com eles como `NaturalNumber`.

Por isso, a referência com limite superior pode ser tratada informalmente como somente leitura em relação à inserção de novos valores não nulos, mas não é uma estrutura absolutamente imutável.

## 🧠 O que memorizar

- `?` representa um tipo desconhecido.
- `? extends T`: tipo desconhecido que é `T` ou subtipo de `T`; favorece leitura.
- `? super T`: tipo desconhecido que é `T` ou supertipo de `T`; favorece escrita.
- `?` sem limite: útil quando não se depende do tipo genérico concreto.
- `List<Integer>` não é subtipo de `List<Number>`; genéricos são invariantes.
- `List<Integer>` pode ser usado onde se espera `List<? extends Number>`.
- `List<Integer>` também pode ser usado onde se espera `List<? super Integer>`.
- Em `List<?>`, não é possível inserir valores arbitrários; `null` é permitido.
- Captura de curinga pode ser tratada com método auxiliar genérico quando a operação é segura.
- Método auxiliar não corrige uma operação realmente incompatível entre tipos concretos diferentes.
- Regra prática: PECS — *Producer Extends, Consumer Super* — sintetiza a orientação de leitura e escrita.

## 💻 Exemplos de código

Os exemplos são trechos didáticos independentes. Quando utilizam classes auxiliares, imports ou métodos apresentados em outras seções, essas dependências devem ser incluídas no arquivo de teste. Não são um único programa compilável.

### Exemplo 1 — Produtor: leitura com `extends`

```java
public static double sum(List<? extends Number> numbers) {
    double total = 0.0;

    for (Number number : numbers) {
        total += number.doubleValue();
    }

    return total;
}
```

O método recebe listas de diferentes subtipos de `Number` e lê seus elementos como `Number`.

### Exemplo 2 — Consumidor: escrita com `super`

```java
public static void addDefaults(List<? super Integer> destination) {
    destination.add(10);
    destination.add(20);
}
```

O método consegue inserir valores `Integer` em listas de `Integer`, `Number` ou `Object`.

### Exemplo 3 — Curinga ilimitado

```java
public static void display(List<?> values) {
    for (Object value : values) {
        System.out.println(value);
    }
}
```

A função não precisa conhecer o tipo concreto dos elementos.

### Exemplo 4 — Captura com método auxiliar

```java
static void replaceFirstWithItself(List<?> values) {
    replaceHelper(values);
}

private static <T> void replaceHelper(List<T> values) {
    if (!values.isEmpty()) {
        values.set(0, values.get(0));
    }
}
```

O método auxiliar preserva o tipo capturado durante a operação.

### Exemplo 5 — Invariância

```java
List<Integer> integers = new ArrayList<>();

// Não compila:
// List<Number> numbers = integers;

// Compila:
List<? extends Number> numbers = integers;
```

A segunda declaração utiliza um curinga para expressar a relação desejada sem violar a invariância.

## 🔎 Explicação

### Por que `List<Integer>` não pode ser atribuída a `List<Number>`?

Porque, se essa atribuição fosse permitida, o código poderia inserir um `Double` por meio da referência `List<Number>` em uma lista que concretamente só aceita `Integer`. Isso violaria a segurança de tipos.

### Por que `extends` favorece leitura?

Uma lista `List<? extends Number>` pode ser uma lista de `Integer`, `Double` ou outro subtipo de `Number`. O compilador permite ler cada elemento como `Number`, mas não sabe qual subtipo concreto a lista aceita para escrita.

### Por que `super` favorece escrita?

Uma lista `List<? super Integer>` pode armazenar `Integer` ou qualquer subtipo de `Object` que seja supertipo de `Integer`, como `Number` e `Object`. Portanto, inserir um `Integer` é seguro.

### Por que não posso inserir um `Number` em `List<? super Integer>`?

O tipo concreto pode ser `List<Integer>`. Um `Number` genérico poderia ser um `Double`, que não é um `Integer`. O compilador só permite inserir valores garantidamente compatíveis com todos os tipos concretos possíveis.

### O que o método auxiliar resolve na captura?

Ele introduz um parâmetro genérico `T` que representa o tipo capturado uma única vez. Assim, o compilador consegue verificar que o elemento lido e o elemento escrito possuem o mesmo tipo.

### O que significa PECS?

*Producer Extends, Consumer Super*: se a estrutura produz valores para o código ler, prefira `extends`; se consome valores que o código fornece, prefira `super`. Quando a estrutura tem as duas funções, uma declaração sem curinga costuma ser mais adequada.

## ⚠️ Pontos de atenção

- Curingas não tornam os genéricos covariantes ou contravariantes de forma geral; eles criam tipos de referência compatíveis para usos específicos.
- `List<? extends Number>` não significa que a lista contém exatamente `Number`; pode conter qualquer subtipo.
- `List<? super Integer>` não significa que a lista contém exatamente `Integer`; pode ser uma lista de `Number` ou `Object`.
- Em uma referência `List<? extends T>`, a leitura é segura como `T`, mas a escrita de valores não nulos arbitrários não é.
- Em uma referência `List<? super T>`, é seguro inserir `T`, mas a leitura normalmente só pode ser tratada como `Object` sem informação adicional.
- `List<?>` não é sinônimo de `List<Object>`.
- A captura de curinga não é uma conversão de tipo em tempo de execução; é um mecanismo de análise estática do compilador.
- O exemplo de troca entre listas de `Integer` e `Double` é realmente inseguro, não apenas um problema de inferência.
- Uma lista com limite superior não é imutável: operações de remoção e limpeza ainda podem ser permitidas.
- `Arrays.asList()` produz uma lista de tamanho fixo apoiada pelo array; não permite adicionar ou remover elementos estruturais.
- A regra PECS é uma orientação de projeto, não substitui a análise dos tipos e das operações exigidas pelo método.
- A fonte recebida mistura português e inglês e contém corrupção de tradução em nomes de tipos, variáveis e frases. A documentação normaliza esses trechos preservando os conceitos técnicos.
- Não foi executada compilação nem teste dos exemplos desta documentação.

## 📝 Resumo

Curingas permitem expressar flexibilidade em APIs genéricas sem perder segurança de tipos. Use `? extends T` quando os dados são produzidos para leitura como `T`, `? super T` quando a estrutura recebe valores `T`, e `?` quando o tipo concreto não importa. A invariância explica por que `List<Integer>` não é subtipo de `List<Number>`. A captura de curingas, combinada com métodos auxiliares genéricos, resolve operações seguras cuja tipagem não pode ser comprovada diretamente. Operações realmente incompatíveis continuam proibidas pelo compilador.

## 🏋️ Prática

Atividades didáticas complementares baseadas nos conceitos da fonte. Resolva primeiro sem consultar respostas prontas.

1. Crie um método que receba `List<? extends Number>` e calcule a média dos elementos. Teste com listas de `Integer` e `Double`.
2. Crie um método que receba `List<? super Integer>` e insira cinco valores. Teste com listas de `Integer`, `Number` e `Object`.
3. Escreva um método `printAll(List<?> values)` que imprima elementos de listas de três tipos diferentes.
4. Demonstre com código por que `List<Integer>` não pode ser atribuída a `List<Number>`. Depois faça a atribuição usando `List<? extends Number>`.
5. Explique por que não é possível adicionar um `Double` a uma referência `List<? super Integer>`.
6. Reproduza o erro de captura de `List<?>` ao tentar executar `set(0, get(0))). Resolva-o com um método auxiliar genérico.
7. Analise o método de troca entre duas listas `List<? extends Number>`. Explique por que a operação é insegura quando uma lista contém `Integer` e outra contém `Double`.
8. Crie um método que recebe uma lista para leitura e outra para escrita. Escolha os limites dos curingas de acordo com PECS e justifique.
9. Demonstre que `List<?>` permite chamar `size()` e `clear()`, mas não permite adicionar uma String ou Integer arbitrariamente.
10. Explique por que `List<? extends Number>` não é uma lista imutável.

## 🔄 Revisão

Responda sem consultar a documentação:

1. O que representa o caractere curinga `?`?
2. Qual é a diferença entre `? extends Number` e `? super Integer`?
3. Por que `extends` também pode representar limites baseados em interfaces?
4. Por que `List<Integer>` não é subtipo de `List<Number>`?
5. O que é um curinga ilimitado e quando ele é útil?
6. Qual é a diferença entre `List<Object>` e `List<?>`?
7. Quais valores podem ser inseridos em `List<?>`?
8. Por que é seguro inserir `Integer` em `List<? super Integer>`?
9. Por que não é seguro inserir `Number` em `List<? super Integer>`?
10. O que é captura de curinga?
11. Como um método auxiliar genérico pode resolver uma operação segura com `List<?>`?
12. Por que um método auxiliar não resolve a troca entre listas de `Integer` e `Double`?
13. Explique a regra PECS com suas próprias palavras.
14. Por que uma lista com limite superior não é estritamente somente leitura?
15. Quais operações ainda são permitidas em uma referência `List<? extends T>`?

## ✅ Checklist

- [ ]  Sei explicar o que representa o curinga `?`.
- [ ]  Sei declarar e utilizar `? extends T`.
- [ ]  Sei declarar e utilizar `? super T`.
- [ ]  Entendo quando utilizar `List<?>`.
- [ ]  Consigo diferenciar `List<Object>` de `List<?>`.
- [ ]  Entendo a invariância dos tipos genéricos.
- [ ]  Sei explicar como curingas limitados estabelecem relações de subtipagem.
- [ ]  Entendo por que `extends` favorece leitura e `super` favorece escrita.
- [ ]  Consigo identificar quando uma operação de escrita é insegura.
- [ ]  Entendo captura de curinga e o papel do método auxiliar genérico.
- [ ]  Consigo diferenciar limitação de inferência de incompatibilidade real.
- [ ]  Sei aplicar PECS ao projetar métodos genéricos.
- [ ]  Entendo por que `List<? extends T>` não é absolutamente imutável.

**Fonte oficial:** Wildcards — Dev.java

**Caminho na documentação oficial:** Learn Java → Getting to Know the Language → Generics, Lambda, and Pattern Matching → Generics → Wildcards.

**Última atualização informada pela fonte:** 14 de setembro de 2021.

**Observação editorial:** o conteúdo foi normalizado a partir do material fornecido, que mistura português e inglês e contém falhas de tradução automática. Os exemplos e conceitos centrais seguem a fonte oficial. Prática e revisão são complementos didáticos, não exercícios originais da Oracle.

**Validação:** revisão conceitual e organização documental. Não foi executada compilação nem testes.