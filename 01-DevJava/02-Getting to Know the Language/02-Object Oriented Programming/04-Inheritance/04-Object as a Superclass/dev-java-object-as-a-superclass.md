# Object as a Superclass

## 🎯 Objetivo

Compreender por que a classe `java.lang.Object` ocupa o topo da hierarquia de classes Java e reconhecer os principais métodos de instância herdados por todas as classes. Identificar a finalidade e o comportamento de `toString()`, `equals()`, `hashCode()`, `getClass()`, `clone()` e `finalize()`, incluindo quais métodos podem ser sobrescritos, quais exigem cuidados especiais e quais práticas devem ser evitadas.

## 📚 Conceitos

### 1. A classe Object na hierarquia Java

A classe `Object`, localizada no pacote `java.lang`, está no topo da hierarquia de classes Java.

- Toda classe Java descende direta ou indiretamente de `Object`.
- Quando uma classe não declara explicitamente outra superclasse, ela deriva implicitamente de `Object`.
- Todas as classes herdam os métodos de instância de `Object`.
- Uma classe pode sobrescrever alguns desses métodos para fornecer um comportamento adequado ao seu próprio domínio.

A documentação desta lição aborda seis métodos herdados:

| Método | Finalidade apresentada pela fonte |
| --- | --- |
| `protected Object clone() throws CloneNotSupportedException` | Cria e retorna uma cópia do objeto. |
| `public boolean equals(Object obj)` | Indica se outro objeto é igual a este. |
| `protected void finalize() throws Throwable` | Callback que pode ser chamado pelo coletor de lixo; está obsoleto para remoção. |
| `public final Class getClass()` | Retorna a classe em tempo de execução do objeto. |
| `public int hashCode()` | Retorna um código hash do objeto. |
| `public String toString()` | Retorna uma representação textual do objeto. |

A classe também declara os métodos `notify()`, `notifyAll()` e `wait()`, em cinco formas. Eles participam da sincronização entre threads e são mencionados pela fonte, mas não são desenvolvidos nesta lição.

### 2. O método toString()

O método `toString()` retorna uma representação textual do objeto. Essa representação é útil principalmente para depuração e inspeção.

A implementação herdada de `Object` não conhece o significado dos dados específicos de uma classe. Por isso, a documentação recomenda considerar a sobrescrita de `toString()` para produzir uma descrição útil do objeto.

A representação deve refletir informações relevantes da classe. No exemplo da fonte, um objeto `Book` pode produzir uma saída semelhante a:

```
ISBN: 0201914670; The Swing Tutorial; A Guide to Constructing GUIs, 2nd Edition
```

A representação é apresentada com uma chamada como:

```java
IO.println(firstBook.toString());
```

### 3. O método equals()

O método `equals(Object obj)` compara dois objetos quanto à igualdade.

A implementação original de `Object` utiliza o operador de identidade `==`. Portanto, para objetos, ela verifica se as duas referências apontam exatamente para a mesma instância.

Isso não equivale necessariamente à igualdade de conteúdo. Dois objetos diferentes podem armazenar as mesmas informações e, ainda assim, serem considerados diferentes pela implementação herdada.

Quando a identidade não representa o critério de igualdade adequado à classe, deve-se sobrescrever `equals()` para comparar os dados relevantes.

No exemplo oficial, dois objetos `Book` são considerados iguais quando possuem o mesmo ISBN, mesmo que sejam instâncias distintas.

**Regra obrigatória:** se uma classe sobrescrever `equals()`, também deve sobrescrever `hashCode()`.

### 4. O método hashCode()

O método `hashCode()` retorna um valor inteiro produzido por um algoritmo de hashing.

A regra destacada pela documentação é:

- Se dois objetos são iguais segundo `equals()`, eles devem retornar o mesmo valor de `hashCode()`.
- Se `equals()` for sobrescrito para alterar o critério de igualdade, a implementação herdada de `hashCode()` pode deixar de ser compatível com esse novo critério.
- Portanto, sobrescrever `equals()` exige sobrescrever `hashCode()` de maneira consistente.

A regra não afirma que objetos diferentes sempre terão códigos hash diferentes. O requisito apresentado é que objetos considerados iguais tenham códigos hash iguais.

### 5. O método getClass()

O método `getClass()` retorna um objeto `Class` que representa a classe real do objeto em tempo de execução.

Ele é declarado como `final`, portanto **não pode ser sobrescrito**.

A classe `Class`, também localizada em `java.lang`, disponibiliza informações sobre o tipo representado. A fonte cita, entre outros exemplos:

- `getSimpleName()`: obtém o nome simples da classe.
- `getSuperclass()`: obtém a superclasse.
- `getInterfaces()`: obtém as interfaces implementadas.
- `isAnnotation()`: verifica se o tipo é uma anotação.
- `isInterface()`: verifica se o tipo é uma interface.
- `isEnum()`: verifica se o tipo é uma enumeração.
- `getFields()`: obtém informações sobre campos públicos.
- `getMethods()`: obtém informações sobre métodos públicos.

Exemplo apresentado pela fonte:

```java
void printClassName(Object obj) {
    IO.println("The object's class is " +
        obj.getClass().getSimpleName());
}
```

### 6. O método clone()

O método `clone()` cria uma cópia de um objeto existente. Seu uso está associado à interface marcadora `Cloneable`.

Para que a implementação de `clone()` herdada de `Object` permita a clonagem, a classe do objeto — ou uma de suas superclasses — deve implementar `Cloneable`.

Se o objeto não implementar essa interface, a implementação de `Object.clone()` lança `CloneNotSupportedException`.

Ao sobrescrever o método, a declaração deve ser compatível com uma destas formas:

```java
protected Object clone() throws CloneNotSupportedException
```

ou

```java
public Object clone() throws CloneNotSupportedException
```

A forma mais simples de tornar uma classe compatível com o mecanismo descrito é declarar `implements Cloneable`.

#### 6.1. O que a implementação herdada copia

Quando o objeto implementa `Cloneable`, a implementação de `Object.clone()` cria um objeto da mesma classe do original e inicializa suas variáveis de membro com os mesmos valores das variáveis correspondentes do objeto original.

Isso não garante que objetos referenciados por esses campos também sejam copiados.

#### 6.2. Referências a objetos externos

Considere um objeto que possui um campo apontando para outro objeto, chamado pela fonte de `ObjExternal`.

Se a cópia mantiver a mesma referência para `ObjExternal`, o objeto original e o clone compartilharão esse objeto externo. Uma alteração feita por um deles poderá ser observada pelo outro.

Quando a independência for necessária, a sobrescrita de `clone()` deverá também copiar o objeto externo. Assim, o original e o clone passam a referenciar instâncias independentes.

A documentação chama atenção para os aspectos sutis do método `clone()`; seu comportamento deve ser analisado conforme a estrutura dos objetos envolvidos.

### 7. O método finalize()

O método `finalize()` é um callback que pode ser invocado quando um objeto se torna elegível para coleta de lixo.

A implementação de `Object.finalize()` não faz nada. Historicamente, sobrescrever esse método era utilizado para tentar liberar recursos, mas a execução não é confiável:

- Não existe garantia de quando o método será chamado.
- Não existe garantia de que ele será chamado.
- Portanto, ele não deve ser utilizado como mecanismo confiável de limpeza.

A fonte destaca o risco de depender de `finalize()` para fechar descritores de arquivos: o programa pode esgotar esses recursos antes que o callback seja executado.

**Status de obsolescência informado pela fonte:**

- Desde Java SE 9, `finalize()` está deprecated.
- Desde Java SE 18, está deprecated for removal.
- A sobrescrita é fortemente desencorajada.
- A documentação informa que, em algum momento, o método deixará de ser chamado.

Para limpeza de recursos, a fonte recomenda implementar `AutoCloseable`. O assunto é desenvolvido na seção de Java I/O.

### 8. Métodos de sincronização mencionados pela fonte

A classe `Object` também declara métodos utilizados na sincronização de threads:

```java
public final void notify()
public final void notifyAll()
public final void wait()
public final void wait(long timeout)
public final void wait(long timeout, int nanos)
```

Esses métodos participam da coordenação de atividades entre threads que executam independentemente. A própria fonte informa que o tema será tratado em uma seção posterior; por isso, esta documentação apenas registra sua existência, sem aprofundar seu funcionamento.

## 🧠 O que memorizar

- Toda classe Java descende direta ou indiretamente de `Object`.
- `Object` pertence ao pacote `java.lang` e ocupa o topo da hierarquia.
- Todas as classes herdam seus métodos de instância.
- `toString()` fornece uma representação textual e pode ser sobrescrito para facilitar a depuração.
- A implementação herdada de `equals()` compara identidade de referências, não o conteúdo lógico dos objetos.
- Se `equals()` for sobrescrito, `hashCode()` também deve ser sobrescrito.
- Objetos iguais segundo `equals()` precisam produzir o mesmo `hashCode()`.
- `getClass()` retorna a classe real em tempo de execução e não pode ser sobrescrito porque é `final`.
- `clone()` depende de `Cloneable` para que a implementação herdada permita a clonagem.
- A clonagem padrão copia os valores dos campos; referências a objetos externos podem continuar compartilhadas.
- Uma cópia independente pode exigir a clonagem dos objetos referenciados.
- `finalize()` não é um mecanismo confiável de liberação de recursos e sua sobrescrita é fortemente desencorajada.
- A fonte recomenda `AutoCloseable` para limpeza de recursos.
- `wait()`, `notify()` e `notifyAll()` são mencionados como métodos de sincronização de threads, mas não são estudados nesta lição.

## 💻 Exemplos de código

Os exemplos desta seção foram organizados a partir dos trechos apresentados na documentação oficial. Os exemplos complementares estão identificados separadamente. Cada tipo `public` deve ficar em um arquivo com o mesmo nome da classe.

### Exemplo 1 — Sobrescrever equals() em Book

**Trecho apresentado pela fonte — fragmento da classe `Book`:**

```java
public class Book {
    String ISBN;

    public String getISBN() {
        return ISBN;
    }

    public boolean equals(Object obj) {
        return obj instanceof Book book
            && ISBN.equals(book.getISBN());
    }
}
```

**Atenção:** o fragmento acima não apresenta um construtor, embora o exemplo posterior da fonte crie objetos com `new Book("...")`. Ele deve ser entendido como um trecho da classe, não como a classe completa necessária para executar aquele exemplo.

**Exemplo de uso apresentado pela fonte:**

```java
Book firstBook = new Book("0201914670");
Book secondBook = new Book("0201914670");

if (firstBook.equals(secondBook)) {
    IO.println("objects are equal");
} else {
    IO.println("objects are not equal");
}
```

**Saída:**

```
objects are equal
```

As referências apontam para objetos diferentes, mas o critério implementado em `equals()` considera os objetos iguais porque possuem o mesmo ISBN.

### Exemplo 2 — Implementação didática completa de Book

**Complemento didático:** a classe abaixo reúne o construtor necessário ao exemplo de uso e implementa `equals()` e `hashCode()` de forma consistente. Não é uma transcrição literal de uma implementação completa fornecida pela Oracle.

**Arquivo `Book.java`:**

```java
import java.util.Objects;

public class Book {
    private final String ISBN;

    public Book(String ISBN) {
        this.ISBN = ISBN;
    }

    public String getISBN() {
        return ISBN;
    }

    @Override
    public boolean equals(Object obj) {
        return obj instanceof Book book
            && Objects.equals(ISBN, book.ISBN);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(ISBN);
    }

    @Override
    public String toString() {
        return "ISBN: " + ISBN;
    }
}
```

A implementação utiliza o mesmo dado — ISBN — como critério de igualdade e como base para o código hash. Isso mantém a regra exigida: livros considerados iguais retornam o mesmo código hash.

### Exemplo 3 — Consultar a classe em tempo de execução

**Trecho apresentado pela fonte:**

```java
void printClassName(Object obj) {
    IO.println("The object's class is " +
        obj.getClass().getSimpleName());
}
```

O método recebe uma referência do tipo geral `Object`, mas consulta a classe real do objeto em tempo de execução.

### Exemplo 4 — Declarar uma classe compatível com Cloneable

**Fragmento conceitual baseado na orientação da fonte:**

```java
public class Example implements Cloneable {
    // Estado e comportamento da classe.
}
```

A declaração implementa a interface marcadora `Cloneable`. Isso permite que a implementação herdada de `Object.clone()` reconheça o objeto como compatível com o mecanismo de clonagem.

**Assinatura que pode ser utilizada ao sobrescrever o método:**

```java
@Override
public Object clone() throws CloneNotSupportedException {
    return super.clone();
}
```

**Complemento didático:** esse exemplo demonstra a delegação à implementação herdada. Ele produz a cópia superficial descrita pela fonte; se houver campos que referenciem objetos mutáveis e a independência for necessária, será preciso tratar essas referências separadamente.

### Exemplo 5 — Limpeza de recursos com AutoCloseable

**Complemento didático baseado na recomendação da fonte:** `AutoCloseable` é a alternativa indicada para estruturar a liberação de recursos, em vez de depender de `finalize()`.

```java
public class ResourceExample implements AutoCloseable {

    @Override
    public void close() {
        IO.println("Resource released");
    }
}
```

O exemplo ilustra a implementação de `AutoCloseable`. A fonte desta lição não apresenta esse código; o aprofundamento do tema pertence à seção de Java I/O.

## 🔎 Explicação

A classe `Object` fornece um conjunto de comportamentos comuns que todas as classes Java recebem por herança. Entretanto, a implementação genérica nem sempre representa corretamente o significado de uma classe específica.

`toString()` pode ser adaptado para mostrar informações úteis durante a depuração. `equals()` pode ser adaptado para comparar o conteúdo relevante dos objetos, em vez de verificar apenas se são a mesma instância. Essa mudança exige que `hashCode()` acompanhe o mesmo critério de igualdade.

`getClass()` tem outra finalidade: permite descobrir o tipo real do objeto em tempo de execução. Como é `final`, não pode ser redefinido.

`clone()` exige atenção porque a cópia padrão replica os valores dos campos, mas não necessariamente cria novas instâncias dos objetos referenciados. Por isso, copiar um objeto não significa automaticamente obter uma estrutura totalmente independente.

Por fim, `finalize()` não oferece garantias de execução e não deve controlar a liberação de recursos. A documentação recomenda `AutoCloseable` para esse propósito.

## ⚠️ Pontos de atenção

- Não confunda igualdade de referências (`==`) com igualdade lógica definida por `equals()`.
- Não sobrescreva `equals()` sem sobrescrever também `hashCode()`.
- Não conclua que objetos diferentes precisam ter códigos hash diferentes; a regra obrigatória é que objetos iguais tenham códigos hash iguais.
- Não tente sobrescrever `getClass()`: o método é `final`.
- Não confunda cópia superficial com cópia independente de todos os objetos referenciados.
- Não presuma que implementar `Cloneable` produz automaticamente uma cópia profunda.
- A implementação de `clone()` pode lançar `CloneNotSupportedException` quando o objeto não é compatível com `Cloneable`.
- Não dependa de `finalize()` para fechar arquivos ou liberar recursos.
- A sobrescrita de `finalize()` é fortemente desencorajada e o método está deprecated for removal desde Java SE 18.
- Não misture os métodos de sincronização `wait()`, `notify()` e `notifyAll()` com o escopo principal desta lição: a fonte apenas os apresenta e reserva seu estudo para outra seção.
- O exemplo original de `Book` é um fragmento: o construtor utilizado na instanciação não aparece no trecho da classe.

## 📝 Resumo

`Object` é a superclasse comum de todas as classes Java e fornece métodos herdados que podem ser utilizados ou sobrescritos conforme a necessidade. `toString()` oferece uma representação textual; `equals()` define a igualdade entre objetos; `hashCode()` precisa permanecer consistente com essa igualdade; `getClass()` revela o tipo real em tempo de execução e não pode ser sobrescrito; `clone()` permite criar cópias mediante o mecanismo associado a `Cloneable`, com atenção às referências compartilhadas; e `finalize()` não deve ser utilizado para limpeza de recursos. Para essa finalidade, a fonte recomenda `AutoCloseable`.

## 🏋️ Prática

As atividades abaixo são complementos didáticos elaborados a partir dos conceitos da fonte. Não são exercícios originais da Oracle.

1. **Representação textual:** crie uma classe `Product` com nome e preço. Sobrescreva `toString()` para retornar uma representação legível e imprima um objeto.
2. **Igualdade por identificador:** crie uma classe `User` com um identificador. Sobrescreva `equals()` para comparar esse identificador.
3. **Contrato de hash:** implemente `hashCode()` em `User` utilizando o mesmo identificador usado por `equals()`. Explique por que os dois métodos precisam ser consistentes.
4. **Identidade versus conteúdo:** crie duas instâncias distintas com os mesmos dados. Compare-as com `==` e `equals()`. Explique a diferença observada.
5. **Inspeção de tipo:** receba um objeto por uma variável do tipo `Object` e imprima o resultado de `getClass().getSimpleName()`.
6. **Clonagem:** crie uma classe que implemente `Cloneable`, sobrescreva `clone()` e teste a cópia. Identifique quais campos são valores primitivos e quais armazenam referências.
7. **Referência compartilhada:** inclua um objeto mutável como campo da classe clonável. Faça uma cópia e verifique se uma alteração no objeto referenciado é percebida pelo original e pelo clone.
8. **Recursos:** implemente `AutoCloseable` em uma classe simples e explique por que a liberação de recursos não deve depender de `finalize()`.

## 🔄 Revisão

Responda com suas próprias palavras, sem consultar a documentação:

1. Por que toda classe Java herda métodos de `Object`?
2. Qual é a diferença entre a implementação herdada de `equals()` e uma implementação baseada no conteúdo?
3. Em que situação você deve sobrescrever `toString()`?
4. Qual relação obrigatória existe entre `equals()` e `hashCode()`?
5. Por que dois objetos diferentes podem ter o mesmo código hash?
6. O que `getClass()` informa e por que não pode ser sobrescrito?
7. Qual é o papel da interface `Cloneable` no mecanismo apresentado?
8. O que é uma cópia superficial?
9. Por que um clone pode continuar compartilhando referências com o objeto original?
10. Por que `finalize()` não é confiável para liberar recursos?
11. Qual alternativa a fonte recomenda para estruturar a limpeza de recursos?
12. Quais métodos de sincronização de threads são mencionados, mas não aprofundados nesta lição?

## ✅ Checklist

- [ ]  Consigo explicar por que todas as classes Java descendem de `Object`.
- [ ]  Sei identificar os seis métodos de `Object` abordados nesta lição.
- [ ]  Consigo explicar a finalidade de `toString()`.
- [ ]  Sei diferenciar identidade de referência e igualdade lógica.
- [ ]  Consigo explicar quando sobrescrever `equals()`.
- [ ]  Entendo por que `equals()` e `hashCode()` precisam ser consistentes.
- [ ]  Sei o que `getClass()` retorna e por que não pode ser sobrescrito.
- [ ]  Entendo a relação entre `clone()` e `Cloneable`.
- [ ]  Consigo explicar a diferença entre cópia superficial e cópia independente.
- [ ]  Sei identificar o risco de referências compartilhadas em um clone.
- [ ]  Entendo por que `finalize()` não deve ser utilizado para limpeza de recursos.
- [ ]  Sei que a fonte recomenda `AutoCloseable` para esse propósito.
- [ ]  Reconheço os métodos de sincronização citados e sei que serão estudados em outra seção.

**Fonte oficial:** Object as a Superclass — Dev.java

**Caminho na documentação oficial:** Learn Java → Getting to Know the Language → Object Oriented Programming → Inheritance → Object as a Superclass.

**Última atualização informada pela fonte:** 14 de setembro de 2021.

**Observação:** os conceitos e trechos identificados como conteúdo oficial foram organizados a partir da página fornecida. Os exemplos completos de `Book`, `Cloneable` e `AutoCloseable`, as atividades práticas e as perguntas de revisão são complementos didáticos; não devem ser confundidos com exemplos ou exercícios originais da Oracle.