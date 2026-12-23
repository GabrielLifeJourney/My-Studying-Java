# Annotations

## 🎯 Objetivo

Compreender o papel das annotations na linguagem Java, como declarar e aplicar annotation types, quais annotations predefinidas fazem parte da plataforma, como configurar meta-annotations, como utilizar type annotations e como declarar e recuperar repeating annotations.

## 📚 Conceitos

### 1. O que são annotations?

Annotations são metadados associados a elementos do código Java. Elas são identificadas pelo caractere `@` seguido pelo nome da annotation.

A plataforma utiliza annotations para três finalidades principais:

1. **Informações para o compilador:** detectar erros ou suprimir determinados avisos.
2. **Processamento em tempo de compilação ou implantação:** ferramentas podem analisar annotations e gerar código, arquivos XML e outros artefatos.
3. **Processamento em tempo de execução:** annotations com retenção adequada podem ser examinadas durante a execução, por exemplo, por meio de Reflection.

Uma annotation não altera automaticamente o comportamento do programa. Seu efeito depende do compilador, de ferramentas ou de código que leia e processe esses metadados.

### 2. Formato e aplicação

A forma mais simples não possui elementos:

```java
@Override
void mySuperMethod() {
    // implementação
}
```

Uma annotation pode declarar elementos nomeados:

```java
@Author(
    name = "Benjamin Franklin",
    date = "3/27/2003"
)
class MyClass {
}
```

Quando existe um único elemento chamado `value`, seu nome pode ser omitido:

```java
@SuppressWarnings("unchecked")
void myMethod() {
}
```

Se a annotation não possui elementos, os parênteses podem ser omitidos, como em `@Override`.

É permitido aplicar annotations diferentes à mesma declaração:

```java
@Author(name = "Jane Doe")
@EBook
class MyClass {
}
```

Também é possível repetir annotations do mesmo tipo, desde que o tipo tenha sido declarado como repetível:

```java
@Author(name = "Jane Doe")
@Author(name = "John Smith")
class MyClass {
}
```

Repeating annotations foram introduzidas no Java 8.

### 3. Onde annotations podem ser usadas

Annotations podem ser aplicadas a declarações, como classes, campos, métodos, construtores, parâmetros e outros elementos do programa.

Desde Java 8, também podem ser aplicadas ao uso de tipos. Essa aplicação recebe o nome de **type annotation**.

Exemplos:

**Criação de objeto:**

```java
new @Interned MyObject();
```

**Cast:**

```java
myString = (@NonNull String) str;
```

**Cláusula implements:**

```java
class UnmodifiableList<T> implements
        @Readonly List<@Readonly T> {
}
```

**Declaração de exceção lançada:**

```java
void monitorTemperature() throws
        @Critical TemperatureException {
}
```

Os nomes `Interned`, `NonNull`, `Readonly` e `Critical` são exemplos de annotations customizadas; não são annotations predefinidas da linguagem.

### 4. Declarando um annotation type

Uma annotation customizada é declarada com `@interface`. Seus elementos são declarados com uma sintaxe semelhante à de métodos e podem possuir valores padrão.

```java
@interface ClassPreamble {
    String author();
    String date();
    int currentRevision() default 1;
    String lastModified() default "N/A";
    String lastModifiedBy() default "N/A";
    String[] reviewers();
}
```

Nesse exemplo:

- `author()` e `date()` são elementos obrigatórios, pois não possuem valor padrão.
- `currentRevision()`, `lastModified()` e `lastModifiedBy()` possuem valores padrão.
- `reviewers()` declara um elemento cujo tipo é um array de `String`.

Uso da annotation:

```java
@ClassPreamble(
    author = "John Doe",
    date = "3/17/2002",
    currentRevision = 6,
    lastModified = "4/12/2004",
    lastModifiedBy = "Jane Doe",
    reviewers = {"Alice", "Bob", "Cindy"}
)
public class Generation3List extends Generation2List {
}
```

Se uma annotation possuir elementos obrigatórios, todos devem receber valores ao aplicá-la. Elementos com valores padrão podem ser omitidos.

Para que uma annotation apareça na documentação gerada pelo Javadoc, sua declaração deve utilizar `@Documented`:

```java
import java.lang.annotation.Documented;

@Documented
@interface ClassPreamble {
    String author();
}
```

### 5. Annotations predefinidas da linguagem

O pacote `java.lang` define annotations utilizadas diretamente pela linguagem Java.

#### 5.1 @Deprecated

Indica que o elemento anotado está obsoleto e não deve ser utilizado em código novo. O compilador pode emitir avisos quando o elemento é utilizado.

A documentação do elemento também deve explicar a descontinuação por meio da tag Javadoc `@deprecated`:

```java
/**
 * @deprecated Use anotherMethod() instead.
 */
@Deprecated
static void deprecatedMethod() {
}
```

Desde Java 9, `@Deprecated` possui o elemento `forRemoval`, cujo valor padrão é `false`. Quando definido como `true`, indica que o elemento está previsto para remoção em uma versão futura.

#### 5.2 @Override

Indica que um método pretende sobrescrever um método declarado em uma superclasse.

```java
@Override
int overriddenMethod() {
    return 10;
}
```

A annotation não é obrigatória para sobrescrever um método, mas permite que o compilador detecte erros: se a assinatura não corresponder a um método que possa ser sobrescrito, a compilação falhará.

#### 5.3 @SuppressWarnings

Solicita ao compilador que suprima avisos de determinadas categorias no elemento anotado.

```java
@SuppressWarnings("deprecation")
void useDeprecatedMethod() {
    objectOne.deprecatedMethod();
}
```

Para suprimir mais de uma categoria:

```java
@SuppressWarnings({"unchecked", "deprecation"})
void processLegacyCode() {
}
```

Categorias mencionadas pela documentação:

- `unchecked`: avisos relacionados a operações não verificadas, comuns na interoperabilidade com código legado e generics.
- `deprecation`: uso de elementos obsoletos.
- `removal`: uso de elementos marcados para remoção.
- `preview`: uso de funcionalidades preview.

Suprimir um aviso não corrige o problema que o originou. A annotation deve ser aplicada no menor escopo possível e somente quando a justificativa for conhecida.

#### 5.4 @SafeVarargs

Pode ser aplicada a métodos e construtores com parâmetro varargs para afirmar que a implementação não realiza operações potencialmente inseguras com esse parâmetro. Ela suprime avisos relacionados a possíveis riscos de heap pollution associados ao uso de varargs com tipos não reificáveis.

A annotation é uma afirmação do programador: não torna automaticamente segura uma implementação incorreta. Sua aplicação também está sujeita às restrições da linguagem para os tipos de métodos e construtores permitidos.

#### 5.5 @FunctionalInterface

Indica que a declaração pretende representar uma interface funcional, isto é, uma interface com um único método abstrato (SAM — Single Abstract Method).

```java
@FunctionalInterface
interface Converter<T, R> {
    R convert(T value);
}
```

Se a interface deixar de atender aos requisitos de uma interface funcional, o compilador emitirá um erro.

### 6. Meta-annotations

Meta-annotations são annotations aplicadas à declaração de outros annotation types. As principais estão no pacote `java.lang.annotation`.

#### 6.1 @Retention

Define por quanto tempo a annotation será retida:

| Política | Comportamento |
| --- | --- |
| `RetentionPolicy.SOURCE` | Existe somente no código-fonte e é descartada pelo compilador. |
| `RetentionPolicy.CLASS` | É gravada no arquivo de classe, mas não precisa ficar disponível à JVM em tempo de execução. É o padrão quando `@Retention` não é declarada. |
| `RetentionPolicy.RUNTIME` | É mantida em tempo de execução e pode ser consultada por Reflection. |

Exemplo:

```java
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
@interface Auditable {
}
```

#### 6.2 @Documented

Indica que o uso da annotation deve aparecer na documentação gerada pelo Javadoc. Sem essa meta-annotation, annotations não são incluídas automaticamente na documentação gerada.

#### 6.3 @Target

Restringe os locais em que uma annotation pode ser aplicada.

Valores comuns de `ElementType`:

| ElementType | Local de aplicação |
| --- | --- |
| `ANNOTATION_TYPE` | Declaração de outro annotation type. |
| `CONSTRUCTOR` | Construtores. |
| `FIELD` | Campos. |
| `LOCAL_VARIABLE` | Variáveis locais. |
| `METHOD` | Métodos. |
| `MODULE` | Declarações de módulos. |
| `PACKAGE` | Declarações de pacotes. |
| `PARAMETER` | Parâmetros de métodos ou construtores. |
| `RECORD_COMPONENT` | Componentes de records. |
| `TYPE` | Declarações de classes, interfaces, enums, records e annotation types. |
| `TYPE_PARAMETER` | Parâmetros de tipo. |
| `TYPE_USE` | Usos de tipos. |

Exemplo:

```java
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

@Target({ElementType.METHOD, ElementType.FIELD})
@interface Audited {
}
```

#### 6.4 @Inherited

Permite que uma annotation aplicada a uma classe seja herdada por suas subclasses durante a consulta por Reflection.

Essa herança é limitada a anotações em declarações de classes e à cadeia de superclasses. Não significa herança automática por interfaces implementadas ou por membros.

#### 6.5 @Repeatable

Indica que uma annotation pode ser aplicada várias vezes à mesma declaração ou uso de tipo.

Seu valor identifica o annotation type contêiner que armazenará as ocorrências repetidas.

### 7. Type annotations e pluggable type systems

Type annotations permitem associar metadados a usos de tipos, tornando possível criar verificações mais específicas sobre programas Java.

A partir de Java 8, a linguagem oferece os locais de aplicação necessários, mas não fornece, por si só, um sistema completo de verificação para cada propriedade desejada. Ferramentas externas podem analisar essas annotations durante a compilação.

Exemplo conceitual:

```java
@NonNull String name;
```

A intenção é indicar que `name` não deve receber `null`. Porém, a annotation `@NonNull` não é uma garantia automática do Java SE: é necessário que uma ferramenta ou framework reconheça e verifique essa regra.

Um exemplo citado pela documentação é o **Checker Framework**, que disponibiliza módulos para verificações como nullness, expressões regulares e uso de locks.

O benefício é complementar o sistema de tipos da linguagem com análises especializadas, identificando problemas antes da execução.

### 8. Repeating annotations

Repeating annotations permitem aplicar a mesma annotation mais de uma vez a uma declaração ou uso de tipo. O recurso foi introduzido no Java 8.

Exemplo de uso:

```java
@Schedule(dayOfMonth = "last")
@Schedule(dayOfWeek = "Fri", hour = "23")
public void doPeriodicCleanup() {
}
```

Para declarar esse tipo de annotation, são necessários dois annotation types.

**Etapa 1 — Declarar a annotation repetível:**

```java
import java.lang.annotation.Repeatable;

@Repeatable(Schedules.class)
@interface Schedule {
    String dayOfMonth() default "first";
    String dayOfWeek() default "Mon";
    int hour() default 12;
}
```

O valor de `@Repeatable` identifica a annotation contêiner.

**Etapa 2 — Declarar a annotation contêiner:**

```java
@interface Schedules {
    Schedule[] value();
}
```

O contêiner deve possuir um elemento `value` cujo tipo seja um array da annotation repetível. As regras de compatibilidade de `@Target` e `@Retention` também precisam ser respeitadas.

Se a annotation não for declarada como repetível, aplicá-la mais de uma vez à mesma declaração ou uso de tipo resulta em erro de compilação.

### 9. Recuperando annotations com Reflection

A API Reflection oferece métodos para consultar annotations em elementos que implementam `AnnotatedElement`.

Métodos que retornam uma única annotation, como `getAnnotation(Class)`, continuam retornando uma única ocorrência. Para annotations repetidas, a API oferece métodos como `getAnnotationsByType(Class)`, que considera também o contêiner e retorna as ocorrências do tipo solicitado.

Exemplo:

```java
import java.lang.reflect.Method;

Method method = Example.class.getDeclaredMethod("doPeriodicCleanup");

Schedule[] schedules =
        method.getAnnotationsByType(Schedule.class);
```

O exemplo pressupõe que `Example` declare o método `doPeriodicCleanup` com as annotations `@Schedule` apresentadas anteriormente.

A consulta em tempo de execução depende da política de retenção: para que a annotation esteja disponível via Reflection, deve utilizar `RetentionPolicy.RUNTIME`.

### 10. Considerações de projeto

Ao criar um annotation type, considere:

- **Cardinalidade:** a annotation poderá ser usada zero vezes, uma vez ou várias vezes? Para repetição, utilize `@Repeatable`.
- **Locais permitidos:** restrinja os pontos de aplicação com `@Target` quando necessário.
- **Retenção:** escolha `SOURCE`, `CLASS` ou `RUNTIME` de acordo com quem precisa ler os metadados.
- **Elementos obrigatórios:** defina quais informações precisam ser fornecidas e quais podem ter valores padrão.
- **Compatibilidade do contêiner:** ao utilizar `@Repeatable`, configure corretamente o annotation type contêiner.

Uma annotation bem projetada deve ser previsível para quem a utiliza e oferecer somente a flexibilidade necessária.

## 🧠 O que memorizar

- Annotations são metadados identificados por `@`; seu efeito depende de quem os processa.
- `@interface` declara um annotation type.
- Elementos de annotation se parecem com métodos e podem ter valores padrão.
- Um único elemento chamado `value` pode ser informado sem escrever seu nome.
- `@Deprecated`, `@Override` e `@SuppressWarnings` são annotations predefinidas em `java.lang`.
- `@SafeVarargs` e `@FunctionalInterface` também são annotations predefinidas da linguagem.
- Meta-annotations pertencem ao pacote `java.lang.annotation`.
- `@Retention` define a política de retenção; sem ela, a retenção padrão é `CLASS`.
- `@Target` restringe os locais de aplicação.
- `@Inherited` trata da herança de annotations em declarações de classes, não de interfaces.
- Type annotations podem ser aplicadas a usos de tipos desde Java 8.
- Repeating annotations foram introduzidas no Java 8 e exigem uma annotation contêiner.
- `getAnnotationsByType()` permite recuperar ocorrências repetidas, inclusive por meio do contêiner.
- Para consulta via Reflection em tempo de execução, a annotation precisa de retenção `RUNTIME`.

## 💻 Exemplos de código

Os trechos abaixo são independentes, salvo quando indicado. Não foram compilados nem executados nesta documentação.

### Exemplo 1 — Annotation customizada

```java
@interface Author {
    String name();
    String date() default "Not informed";
}

@Author(name = "Ada Lovelace")
class Algorithm {
}
```

### Exemplo 2 — Restringindo o uso e definindo retenção

```java
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@interface Auditable {
    String action();
}

class AccountService {
    @Auditable(action = "transfer")
    void transfer() {
    }
}
```

### Exemplo 3 — Recuperando uma annotation via Reflection

```java
import java.lang.reflect.Method;

class Example {
    @Auditable(action = "login")
    void login() {
    }

    public static void main(String[] args) throws NoSuchMethodException {
        Method method = Example.class.getDeclaredMethod("login");

        Auditable annotation = method.getAnnotation(Auditable.class);
        System.out.println(annotation.action());
    }
}
```

Este exemplo utiliza a annotation `Auditable` declarada no exemplo anterior; para compilá-los juntos, mantenha as declarações no mesmo contexto de compilação.

### Exemplo 4 — Annotation repetível

```java
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
@Repeatable(Roles.class)
@interface Role {
    String value();
}

@Retention(RetentionPolicy.RUNTIME)
@interface Roles {
    Role[] value();
}

@Role("ADMIN")
@Role("AUDITOR")
class User {
}
```

## 🔎 Explicação

### Annotation é a mesma coisa que comentário?

Não. Um comentário é destinado principalmente a pessoas que leem o código e não possui uma API padrão de consulta. Uma annotation é metadado estruturado que pode ser interpretado por compiladores, ferramentas ou código em tempo de execução.

### Declarar uma annotation faz o Java executar alguma ação?

Não necessariamente. A declaração define o formato do metadado. Para produzir um efeito, algum componente precisa interpretar a annotation e implementar a ação correspondente.

### Qual é a diferença entre @Target e @Retention?

- `@Target` define **onde** a annotation pode ser aplicada.
- `@Retention` define **por quanto tempo** ela será preservada e em qual fase poderá ser consultada.

### Toda annotation pode ser consultada via Reflection?

Não. Para estar disponível em tempo de execução, precisa utilizar `RetentionPolicy.RUNTIME`. Annotations com retenção `SOURCE` ou `CLASS` não ficam disponíveis da mesma maneira durante a execução.

### @Inherited faz uma subclasse herdar annotations de interfaces?

Não. `@Inherited` aplica-se à consulta de annotations em declarações de classes e considera a superclasse. Não estende essa herança às interfaces implementadas.

### O que torna uma annotation repetível?

A declaração com `@Repeatable(Contêiner.class)` e a existência de um annotation type contêiner cujo elemento `value` seja um array do tipo repetível.

## ⚠️ Pontos de atenção

- A documentação original foi atualizada em 14 de setembro de 2021. O conteúdo descreve as funcionalidades e versões indicadas pela fonte.
- Annotations não são executadas automaticamente. O efeito depende do compilador, de ferramentas ou de código que as processe.
- `@NonNull`, `@Readonly`, `@Interned`, `@Critical` e `@Schedule` são exemplos customizados da lição, não tipos predefinidos do Java SE.
- `@SuppressWarnings` apenas suprime avisos; não corrige a causa do aviso.
- `@SafeVarargs` não torna segura uma implementação que manipula varargs de forma insegura.
- `@Inherited` não significa herança por interfaces nem por membros.
- `@Retention(RUNTIME)` é necessária quando a annotation precisa ser consultada via Reflection durante a execução.
- O elemento `value` do contêiner de repeating annotations deve ser um array do tipo repetível; as regras de compatibilidade de retenção e alvo também devem ser atendidas.
- A annotation contêiner pode ser gerada/empregada pelo compilador para representar as ocorrências repetidas; ela também pode ser declarada explicitamente no código.
- Os exemplos foram organizados e revisados conceitualmente. Não houve compilação nem execução.

## 📝 Resumo

Annotations são metadados que podem informar o compilador, orientar ferramentas ou ser consultados em tempo de execução. Podem ser predefinidas ou customizadas, declaradas com `@interface` e configuradas por meta-annotations. `@Target` restringe os locais de aplicação e `@Retention` controla a preservação. Type annotations permitem anotar usos de tipos e apoiar verificações adicionais. Repeating annotations permitem múltiplas ocorrências do mesmo tipo, desde que exista um contêiner apropriado. A API Reflection disponibiliza métodos para recuperar essas informações quando a política de retenção permite.

## 🏋️ Prática

Resolva sem copiar os exemplos da documentação:

1. Declare uma annotation `@Author` com os elementos obrigatórios `name` e `email`, e um elemento opcional `version` com valor padrão.
2. Aplique sua annotation a uma classe e explique quais elementos poderiam ser omitidos.
3. Declare uma annotation `@LogExecution` que só possa ser aplicada a métodos e que esteja disponível em tempo de execução.
4. Explique a diferença entre `@Target` e `@Retention` usando sua annotation.
5. Escreva um método que utilize `@Deprecated` e documente a descontinuação com Javadoc.
6. Explique por que `@SuppressWarnings("unchecked")` não deve ser usado para esconder indiscriminadamente avisos.
7. Crie uma annotation repetível `@Permission` e seu contêiner `@Permissions`.
8. Aplique `@Permission` duas vezes a uma classe e recupere as ocorrências com `getAnnotationsByType()`.
9. Explique o que acontece se uma annotation for consultada via Reflection, mas tiver retenção `CLASS`.
10. Diferencie annotations, comentários e processamento realizado por uma ferramenta externa.

## 🔄 Revisão

1. Quais são as três finalidades principais das annotations apresentadas pela documentação?
2. O que o símbolo `@` indica?
3. Para que serve `@interface`?
4. Quando é permitido omitir o nome do elemento `value`?
5. Qual é a função de `@Override`?
6. Qual é a diferença entre `@Deprecated` e a tag Javadoc `@deprecated`?
7. O que muda entre `RetentionPolicy.SOURCE`, `CLASS` e `RUNTIME`?
8. Qual é a responsabilidade de `@Target`?
9. Qual é o limite da herança definida por `@Inherited`?
10. Quais declarações são necessárias para criar uma repeating annotation?
11. Qual método da Reflection API recupera todas as ocorrências de uma annotation repetível?
12. Por que uma type annotation, isoladamente, não garante que um valor nunca será `null`?

## ✅ Checklist

- [ ]  Sei explicar o que são annotations e quem pode processá-las.
- [ ]  Consigo reconhecer e escrever annotations com e sem elementos.
- [ ]  Sei declarar um annotation type com `@interface`.
- [ ]  Entendo elementos obrigatórios, valores padrão e o elemento especial `value`.
- [ ]  Sei diferenciar `@Deprecated`, `@Override`, `@SuppressWarnings`, `@SafeVarargs` e `@FunctionalInterface`.
- [ ]  Entendo a finalidade de `@Retention`, `@Documented`, `@Target`, `@Inherited` e `@Repeatable`.
- [ ]  Sei diferenciar declaration annotations de type annotations.
- [ ]  Entendo que pluggable type systems dependem de ferramentas que processem as annotations.
- [ ]  Consigo declarar uma repeating annotation e seu contêiner.
- [ ]  Sei recuperar annotations com Reflection e reconheço a importância de `RUNTIME`.
- [ ]  Sei que os exemplos desta página não foram compilados nem executados.

**Fonte oficial:** Annotations — Dev.java

**Caminho:** Learn Java → Getting to Know the Language → Annotations and Exceptions → Annotations.

**Última atualização informada pela fonte:** 14 de setembro de 2021.

**Observação editorial:** conteúdo organizado a partir do material fornecido. As explicações adicionais, exemplos complementares, exercícios e perguntas de revisão foram identificados como apoio didático. Não foram adicionados timestamps, pois a fonte é uma página textual, não uma transcrição de vídeo.

**Validação:** revisão conceitual e documental. Não houve compilação nem execução dos exemplos.