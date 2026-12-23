# Interfaces

## 🎯 Objetivo

Compreender o que são interfaces em Java, por que funcionam como contratos entre componentes e como são declaradas. Identificar seus membros permitidos, a extensão de outras interfaces e seu papel na definição de APIs.

## 📚 Conceitos

### 1. Interface como contrato

Uma interface é um tipo de referência que define um contrato: quais operações um tipo disponibiliza, sem exigir que os consumidores conheçam os detalhes da implementação. Não pode ser instanciada diretamente; pode ser implementada por classes ou estendida por outras interfaces.

A fonte ilustra esse conceito com carros controlados por computador. Fabricantes implementam os comandos do veículo, enquanto fabricantes de sistemas de orientação utilizam esses comandos. Ambos dependem de um contrato comum, não dos detalhes internos de cada implementação.

### 2. Interfaces como APIs

Uma API publica as operações que outros componentes podem utilizar. O fornecedor pode manter sua implementação interna protegida e modificá-la, desde que continue respeitando o contrato publicado.

A fonte também destaca que métodos default permitem acrescentar funcionalidade a um tipo sem exigir que todas as classes existentes que implementam a interface sejam modificadas. Métodos private podem fatorar código comum e reduzir duplicação entre métodos default.

### 3. Membros permitidos

Segundo a fonte, uma interface pode conter:

- Constantes.
- Assinaturas de métodos abstratos.
- Métodos default.
- Métodos static públicos ou privados.
- Métodos de instância não abstratos privados.
- Tipos aninhados.

Os corpos de métodos existem apenas para métodos default, private e static.

### 4. Declaração de uma interface

Uma declaração contém modificadores, a palavra-chave interface, o nome, uma lista opcional de interfaces-pai e o corpo.

```java
public interface GroupedInterface extends Interface1, Interface2, Interface3 {
    double E = 2.718282;

    void doSomething(int i, double x);

    int doSomethingElse(String s);
}
```

O exemplo é ilustrativo: as interfaces-pai precisam existir para que o tipo seja compilável. O modificador public permite acesso por classes de qualquer pacote. Sem public, a interface fica acessível apenas dentro do próprio pacote.

### 5. Métodos

Métodos abstratos são declarados sem corpo e terminam com ponto e vírgula.

```java
void doSomething(int i, double x);
```

Métodos abstratos, default e static são implicitamente public, conforme a fonte. Portanto, o modificador public pode ser omitido nesses casos.

### 6. Constantes

Os campos declarados em uma interface são implicitamente public, static e final. Esses modificadores podem ser omitidos.

```java
double E = 2.718282;
```

A declaração equivale, quanto aos modificadores, a:

```java
public static final double E = 2.718282;
```

A constante pertence ao tipo, não a cada instância da classe implementadora.

### 7. Extensão de interfaces

Uma interface pode estender uma ou várias outras interfaces. A lista é separada por vírgulas. Diferentemente das classes, que podem estender apenas uma classe, interfaces podem estender múltiplas interfaces.

## 🧠 O que memorizar

- Interface é um tipo de referência que define um contrato.
- Não pode ser instanciada diretamente.
- Classes implementam interfaces; interfaces podem estender outras interfaces.
- Uma interface pode estender várias interfaces.
- Métodos abstratos não possuem corpo e terminam com ponto e vírgula.
- Métodos abstratos, default e static são implicitamente public.
- Campos declarados em interfaces são implicitamente public static final.
- A implementação pode variar entre classes, desde que respeite o contrato.
- Interfaces são utilizadas para definir APIs e reduzir o acoplamento entre consumidores e implementações.

## 💻 Exemplos de código

Os exemplos a seguir desenvolvem os conceitos apresentados pela fonte. Alguns são simplificações didáticas do cenário original.

### Exemplo 1 — Contrato para veículos

**Arquivo: OperateCar.java**

```java
public interface OperateCar {
    enum Direction {
        LEFT,
        RIGHT
    }

    void start();
    void stop();
    void turn(Direction direction);
}
```

**Arquivo: OperateBMW.java**

```java
public class OperateBMW implements OperateCar {
    @Override
    public void start() {
        System.out.println("BMW iniciada.");
    }

    @Override
    public void stop() {
        System.out.println("BMW parada.");
    }

    @Override
    public void turn(Direction direction) {
        System.out.println("BMW virando para " + direction);
    }
}
```

**Arquivo: Main.java**

```java
public class Main {
    public static void main(String[] args) {
        OperateCar car = new OperateBMW();

        car.start();
        car.turn(OperateCar.Direction.LEFT);
        car.stop();
    }
}
```

A variável utiliza o tipo da interface, mas recebe um objeto da classe concreta. O consumidor trabalha com o contrato sem conhecer os detalhes internos da implementação.

### Exemplo 2 — Constantes e assinaturas

**Arquivo: Geometry.java**

```java
public interface Geometry {
    double PI = 3.14159;

    double calculateArea(double radius);
}
```

**Arquivo: CircleGeometry.java**

```java
public class CircleGeometry implements Geometry {
    @Override
    public double calculateArea(double radius) {
        return PI * radius * radius;
    }
}
```

PI é implicitamente public static final. calculateArea é implicitamente public abstract.

### Exemplo 3 — Uma interface estendendo outras

**Arquivo: Printable.java**

```java
public interface Printable {
    void print();
}
```

**Arquivo: Savable.java**

```java
public interface Savable {
    void save();
}
```

**Arquivo: Document.java**

```java
public interface Document extends Printable, Savable {
    void close();
}
```

Uma classe concreta que implementar Document deverá cumprir os contratos herdados e implementar close().

### Exemplo 4 — Métodos default e static

Complemento didático para demonstrar a sintaxe citada pela fonte.

**Arquivo: Auditable.java**

```java
public interface Auditable {
    default void showStatus() {
        System.out.println("Operação registrada.");
    }

    static void showCategory() {
        System.out.println("Categoria: auditoria.");
    }
}
```

**Arquivo: AuditRecord.java**

```java
public class AuditRecord implements Auditable {
}
```

Uso dentro de um método:

```java
AuditRecord record = new AuditRecord();
record.showStatus();

Auditable.showCategory();
```

O método default é herdado pela classe implementadora. O método static pertence à interface e é chamado pelo nome dela.

**Organização:** cada tipo público deve ficar em seu próprio arquivo com o mesmo nome. O trecho de uso isolado deve ficar dentro de um método, como main(); não é um arquivo Java completo.

## 🔎 Explicação

### Por que uma interface funciona como contrato?

Se sistemas de navegação precisam enviar comandos para veículos de fabricantes diferentes, uma interface comum permite que todos sejam controlados pelas mesmas operações. O sistema consumidor não precisa conhecer como cada fabricante implementou os comandos.

Isso reduz o acoplamento: o consumidor depende do que o componente promete oferecer, não de sua estrutura interna.

### Interface não é implementação

A declaração informa o nome, os parâmetros e o tipo de retorno de uma operação. A classe implementadora fornece o corpo do método e define o comportamento concreto. Duas classes podem implementar a mesma interface de maneiras diferentes, desde que respeitem o contrato.

### Por que uma interface pode estender várias interfaces?

Uma interface pode combinar contratos menores. Por exemplo, Document estende Printable e Savable, reunindo operações de impressão, salvamento e fechamento.

### Qual é a relação com APIs?

Uma interface pode definir o ponto de interação publicado para outros componentes. O fornecedor pode alterar a implementação interna sem obrigar o consumidor a conhecer essas mudanças, desde que o contrato continue sendo respeitado.

## ⚠️ Pontos de atenção

- Não tente instanciar uma interface com new.
- Não coloque corpo em uma declaração de método abstrato.
- Não confunda implementar uma interface com estender uma classe.
- Uma classe concreta precisa fornecer as implementações exigidas pelos métodos abstratos, salvo se herdar implementações válidas ou for declarada abstract.
- Campos de interface não são variáveis de instância: são implicitamente public static final.
- Métodos abstratos, default e static são implicitamente public.
- Métodos static de interface podem ser public ou private, mas não protected; métodos de instância não abstratos são private, não public nem protected, conforme a fonte.
- Uma interface pode estender várias interfaces; isso não significa que uma classe possa estender várias classes.
- O exemplo original OperateCar possui reticências e depende de tipos e declarações omitidos. É um fragmento ilustrativo, não um arquivo completo compilável.

## 📝 Resumo

Interfaces definem contratos que permitem que componentes desenvolvidos separadamente interajam sem depender dos detalhes internos uns dos outros. Uma interface é um tipo de referência que não pode ser instanciado diretamente e pode ser implementada por classes ou estendida por outras interfaces.

Ela pode declarar constantes, métodos abstratos, default, static, métodos private e tipos aninhados. Os campos são implicitamente public static final; métodos abstratos, default e static são implicitamente public. Interfaces podem estender múltiplas interfaces, reunindo diferentes contratos.

## 🏋️ Prática

As atividades abaixo são complementos didáticos, não exercícios reproduzidos da página oficial.

1. Crie uma interface PaymentMethod com os métodos pay(double amount) e refund(double amount).
2. Implemente PaymentMethod em CreditCardPayment e PixPayment, com comportamentos diferentes.
3. Declare uma variável PaymentMethod e atribua a ela objetos das duas classes. Explique por que isso funciona.
4. Crie Printable e Exportable. Depois crie uma terceira interface que estenda ambas.
5. Declare uma constante em uma interface e tente alterar seu valor. Observe e explique o erro de compilação.
6. Declare um método default e um método static. Demonstre como cada um é chamado.
7. Explique como uma interface permite que dois componentes sejam desenvolvidos independentemente.

## 🔄 Revisão

Responda sem consultar a documentação:

1. O que é uma interface em Java?
2. Por que uma interface é considerada um contrato?
3. Uma interface pode ser instanciada diretamente?
4. Qual é a diferença entre declarar uma assinatura e implementar um método?
5. Quais tipos de membros uma interface pode conter?
6. Como declarar uma interface que estende outras interfaces?
7. Quantas interfaces uma interface pode estender?
8. Quais modificadores são implícitos nos campos de uma interface?
9. Quais métodos de uma interface são implicitamente public, segundo a fonte?
10. Qual é o papel dos métodos default em uma API?
11. Como métodos private podem reduzir duplicação dentro de uma interface?
12. Como o uso de uma interface reduz o acoplamento entre consumidor e implementação?

## ✅ Checklist

- [ ]  Consigo explicar uma interface como contrato.
- [ ]  Sei declarar uma interface com a palavra-chave interface.
- [ ]  Sei identificar assinaturas de métodos sem corpo.
- [ ]  Entendo por que uma interface não pode ser instanciada.
- [ ]  Sei diferenciar o contrato da implementação fornecida por uma classe.
- [ ]  Sei explicar o papel de uma interface em uma API.
- [ ]  Sei que campos de interface são implicitamente public static final.
- [ ]  Sei que métodos abstratos, default e static são implicitamente public.
- [ ]  Sei que interfaces podem estender múltiplas interfaces.
- [ ]  Consigo implementar uma interface em uma classe e utilizar a referência pelo tipo da interface.

**Fonte oficial:** Interfaces — Dev.java

**Caminho:** Learn Java → Getting to Know the Language → Object Oriented Programming → Interfaces → Interfaces.

**Última atualização informada pela fonte:** 5 de janeiro de 2024.

**Observação:** os exemplos OperateCar, Geometry, Printable, Savable, Document e Auditable foram organizados ou simplificados para fins didáticos. As atividades e perguntas de revisão também são complementos pedagógicos, não exercícios originais da Oracle.

**Validação:** os exemplos foram estruturados com os tipos públicos separados por arquivo. Não foi realizada compilação nem execução neste registro.