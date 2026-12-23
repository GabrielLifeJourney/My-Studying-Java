# Abstract Methods and Classes

## 🎯 Objetivo

Compreender o papel das classes abstratas e dos métodos abstratos em Java, identificar quando utilizá-los e diferenciá-los de interfaces. Aprender a construir uma hierarquia na qual uma superclasse compartilha estado e comportamento, enquanto as subclasses implementam operações específicas.

## 📚 Conceitos

### 1. Classe abstrata

Uma classe abstrata é declarada com o modificador abstract.

- Não pode ser instanciada diretamente.
- Pode conter campos, métodos concretos (com implementação) e métodos abstratos (sem implementação).
- Pode ser estendida por outras classes.
- Serve como uma base comum para subclasses relacionadas.

```java
public abstract class GraphicObject {
    // campos e métodos concretos
    abstract void draw();
}
```

### 2. Método abstrato

É declarado sem corpo: não possui chaves e termina com ponto e vírgula.

```java
abstract void moveTo(double deltaX, double deltaY);
```

Se uma classe declara pelo menos um método abstrato, ela própria precisa ser declarada como abstract.

### 3. Responsabilidade da subclasse

Quando uma classe concreta estende uma classe abstrata, ela deve implementar todos os métodos abstratos herdados que ainda não tenham implementação. Se não implementar todos, a própria subclasse também deverá ser abstrata.

### 4. Classes abstratas e interfaces

As duas permitem definir contratos e não podem ser instanciadas diretamente. A fonte destaca estas diferenças:

| Classe abstrata | Interface |
| --- | --- |
| Pode declarar campos de instância que não sejam static e final. | Os campos declarados são implicitamente public static final. |
| Pode reunir métodos concretos e abstratos. | Métodos sem default ou static são implicitamente abstratos; métodos default possuem implementação. |
| Pode declarar métodos concretos com diferentes modificadores de acesso, como public, protected e private. | Os métodos declarados pela interface são públicos, conforme as regras da linguagem. |
| Uma classe pode estender apenas uma classe. | Uma classe pode implementar várias interfaces. |

**Quando considerar uma classe abstrata:**

- Quando várias classes intimamente relacionadas precisam compartilhar código.
- Quando as subclasses terão campos ou métodos em comum.
- Quando é necessário controlar o acesso a membros com modificadores como protected ou private.
- Quando a classe-base precisa manter estado de instância mutável ou não estático.

**Quando considerar uma interface:**

- Quando classes sem relação direta devem assumir o mesmo comportamento.
- Quando se deseja definir o comportamento esperado sem determinar quem o implementará.
- Quando é necessário aproveitar a herança múltipla de tipos, implementando várias interfaces.

### 5. Exemplos do JDK citados pela fonte

- AbstractMap é uma classe abstrata do Collections Framework. Subclasses como HashMap, TreeMap e ConcurrentHashMap compartilham implementações de métodos como get(), put(), isEmpty(), containsKey() e containsValue().
- HashMap estende AbstractMap e implementa Serializable, Cloneable e Map<K, V>.
- A interface Map<K, V> possui métodos padrão, como merge() e forEach().

Esses exemplos mostram que classes abstratas e interfaces podem ser utilizadas em conjunto.

### 6. Membros estáticos

Uma classe abstrata pode declarar campos e métodos static. Esses membros podem ser acessados por meio do nome da classe, sem criar uma instância.

Exemplo: AbstractClass.staticMethod().

## 🧠 O que memorizar

- abstract declara uma classe ou método abstrato.
- Uma classe abstrata não pode ser instanciada diretamente.
- Um método abstrato não possui corpo e termina com ponto e vírgula.
- Uma classe com método abstrato precisa ser abstrata.
- Uma subclasse concreta precisa implementar os métodos abstratos herdados.
- Se não implementar todos, a subclasse também precisa ser abstrata.
- Classes abstratas podem combinar estado, métodos concretos e métodos abstratos.
- Uma classe estende apenas uma classe, mas pode implementar várias interfaces.
- Classes abstratas podem ter membros static.

## 💻 Exemplos de código

Os exemplos abaixo organizam o cenário apresentado na fonte. Os corpos representados por reticências foram substituídos por implementações didáticas mínimas para tornar o exemplo executável.

### Exemplo 1 — Declarando uma classe abstrata

**Arquivo: GraphicObject.java**

```java
public abstract class GraphicObject {
    int x;
    int y;

    void moveTo(int newX, int newY) {
        x = newX;
        y = newY;
    }

    abstract void draw();

    abstract void resize();
}
```

A classe reúne posição e comportamento compartilhado. Os métodos draw() e resize() ficam sem implementação porque cada tipo de objeto gráfico deve definir sua própria operação.

### Exemplo 2 — Implementando os métodos abstratos

**Arquivo: Circle.java**

```java
public class Circle extends GraphicObject {
    @Override
    void draw() {
        System.out.println("Desenhando um círculo.");
    }

    @Override
    void resize() {
        System.out.println("Redimensionando um círculo.");
    }
}
```

**Arquivo: Rectangle.java**

```java
public class Rectangle extends GraphicObject {
    @Override
    void draw() {
        System.out.println("Desenhando um retângulo.");
    }

    @Override
    void resize() {
        System.out.println("Redimensionando um retângulo.");
    }
}
```

Cada classe concreta fornece sua implementação para os métodos abstratos.

### Exemplo 3 — Utilizando a hierarquia

**Arquivo: Main.java**

```java
public class Main {
    public static void main(String[] args) {
        GraphicObject circle = new Circle();
        GraphicObject rectangle = new Rectangle();

        circle.moveTo(10, 20);
        circle.draw();
        circle.resize();

        rectangle.moveTo(30, 40);
        rectangle.draw();
        rectangle.resize();
    }
}
```

É possível declarar uma variável cujo tipo é a classe abstrata e atribuir a ela uma instância de uma subclasse concreta. O que não é permitido é criar diretamente new GraphicObject().

### Exemplo 4 — Classe abstrata implementando uma interface

A fonte apresenta uma classe abstrata que implementa uma interface sem fornecer todas as implementações. A subclasse concreta completa o contrato.

**Arquivo: Y.java**

```java
public interface Y {
    void first();
    void second();
}
```

**Arquivo: X.java**

```java
public abstract class X implements Y {
    @Override
    public void first() {
        System.out.println("Implementação de first.");
    }

    // second() permanece sem implementação.
}
```

**Arquivo: XX.java**

```java
public class XX extends X {
    @Override
    public void second() {
        System.out.println("Implementação de second.");
    }
}
```

A classe X precisa ser abstrata porque não implementa completamente Y. A classe XX fornece a implementação restante e pode ser instanciada.

### Exemplo 5 — Membro estático em classe abstrata

**Arquivo: AbstractClass.java**

```java
public abstract class AbstractClass {
    static int total = 0;

    static void showTotal() {
        System.out.println(total);
    }
}
```

Uso em outra classe, dentro de um método:

```java
AbstractClass.total = 5;
AbstractClass.showTotal();
```

Os membros estáticos são acessados pelo nome da classe. Não é necessário instanciar a classe abstrata.

**Organização dos arquivos:** cada classe pública deve ficar em seu próprio arquivo com o mesmo nome da classe. Os exemplos formam um conjunto didático; não coloque todas as declarações públicas em um único arquivo.

## 🔎 Explicação

### Por que não instanciar uma classe abstrata?

Uma classe abstrata pode representar uma ideia geral que não possui uma implementação completa para todos os comportamentos. No exemplo, sabemos que todo objeto gráfico deve desenhar e redimensionar, mas a maneira de executar essas operações depende do tipo concreto.

Por isso, Java impede a instanciação direta de GraphicObject.

### Por que declarar métodos abstratos?

O método abstrato estabelece uma obrigação para as subclasses. A classe-base declara o que deve existir; cada subclasse concreta define como será executado.

### Como decidir entre classe abstrata e interface?

Pense em classe abstrata quando existe uma relação próxima entre as classes e há estado ou implementação que deve ser compartilhado. Pense em interface quando o objetivo principal é estabelecer um comportamento que diferentes classes podem assumir, mesmo sem compartilhar uma classe-base.

Não são alternativas mutuamente exclusivas: uma classe pode estender uma classe abstrata e implementar várias interfaces.

### O que acontece quando uma classe abstrata implementa uma interface?

A classe abstrata pode implementar apenas parte dos métodos exigidos pela interface. As implementações restantes ficam como responsabilidade de uma subclasse concreta. Isso permite dividir a implementação do contrato ao longo da hierarquia.

## ⚠️ Pontos de atenção

- Não confunda declarar uma referência do tipo abstrato com instanciar a classe abstrata. Uma referência GraphicObject pode apontar para um objeto Circle; new GraphicObject() não é permitido.
- Não escreva corpo para um método abstrato. A declaração termina com ponto e vírgula.
- Não declare uma classe concreta que deixe métodos abstratos herdados sem implementação.
- Uma classe abstrata não precisa obrigatoriamente possuir métodos abstratos; ela pode ser declarada abstract mesmo contendo apenas métodos concretos.
- Métodos de interface que não são default nem static são implicitamente abstratos, portanto escrever abstract é desnecessário.
- A herança de classes é simples: uma classe estende somente uma classe. A implementação de interfaces pode ser múltipla.
- Os exemplos com várias classes públicas exigem arquivos separados. Os trechos de uso de membros estáticos devem ser colocados dentro de um método ou de outro contexto válido de código Java.

## 📝 Resumo

Uma classe abstrata funciona como uma base incompleta que não pode ser instanciada diretamente. Ela pode compartilhar campos e métodos concretos e declarar métodos abstratos que obrigam as subclasses concretas a fornecer implementações.

A escolha entre classe abstrata e interface depende da relação entre os tipos e do que se pretende compartilhar: estado e implementação comum favorecem uma classe abstrata; um contrato de comportamento aplicável a tipos distintos favorece uma interface.

Uma classe abstrata também pode implementar parcialmente uma interface, deixando a conclusão do contrato para uma subclasse. Ela ainda pode declarar membros estáticos.

## 🏋️ Prática

As atividades abaixo são complementos didáticos, não exercícios reproduzidos da página oficial.

1. Crie uma classe abstrata Animal com um método abstrato emitirSom() e um método concreto dormir().
2. Crie duas subclasses concretas, Cachorro e Gato, implementando emitirSom() de maneiras diferentes.
3. Crie uma referência do tipo Animal para cada subclasse e invoque os métodos.
4. Tente instanciar diretamente Animal. Registre a mensagem do compilador e explique por que a operação é inválida.
5. Crie uma interface Movimentavel com um método mover(). Faça a classe abstrata Veiculo implementá-la sem fornecer o método. Depois, implemente mover() em uma subclasse concreta.
6. Adicione um campo de instância e um método concreto à classe abstrata. Demonstre que as subclasses compartilham esse estado e comportamento.
7. Explique, usando seu exemplo, por que a classe abstrata e a interface não são necessariamente concorrentes.

## 🔄 Revisão

Responda sem consultar a documentação:

1. O que caracteriza uma classe abstrata?
2. Uma classe abstrata pode existir sem nenhum método abstrato?
3. Como identificar a declaração de um método abstrato?
4. Por que uma classe que declara um método abstrato também precisa ser abstrata?
5. O que uma subclasse concreta precisa fazer ao herdar métodos abstratos?
6. Em que situação uma subclasse também deve ser declarada abstrata?
7. Quais diferenças entre classes abstratas e interfaces são apresentadas pela fonte?
8. Quando a fonte recomenda considerar uma classe abstrata?
9. Quando a fonte recomenda considerar uma interface?
10. Por que uma classe pode estender uma classe abstrata e também implementar várias interfaces?
11. Como uma classe abstrata pode implementar parcialmente uma interface?
12. Uma classe abstrata pode possuir campos e métodos estáticos? Como acessá-los?

## ✅ Checklist

- [ ]  Consigo definir uma classe abstrata e explicar por que ela não pode ser instanciada.
- [ ]  Sei declarar um método abstrato sem corpo.
- [ ]  Entendo por que uma classe com métodos abstratos precisa ser abstrata.
- [ ]  Sei implementar métodos abstratos em uma subclasse concreta.
- [ ]  Sei quando uma subclasse também precisa ser abstrata.
- [ ]  Consigo diferenciar classe abstrata e interface.
- [ ]  Sei justificar a escolha entre classe abstrata e interface com base no cenário.
- [ ]  Entendo que uma classe abstrata pode implementar parcialmente uma interface.
- [ ]  Sei que uma classe abstrata pode declarar membros estáticos.
- [ ]  Consigo construir uma pequena hierarquia de classes abstratas sem copiar uma solução pronta.

**Fonte oficial:** Abstract Methods and Classes — Dev.java

**Caminho na documentação oficial:** Learn Java → Getting to Know the Language → Object-Oriented Programming → Inheritance → Abstract Methods and Classes.

**Última atualização informada pela fonte fornecida:** 14 de setembro de 2021.

**Observação sobre a organização:** o texto recebido contém trechos com formatação perdida na comparação entre classes abstratas e interfaces. A comparação acima foi organizada a partir do conteúdo identificável na fonte oficial. Os exemplos completos, a hierarquia executável, as atividades e as perguntas de revisão são complementos didáticos, não exemplos ou exercícios originais da Oracle.

**Validação:** os exemplos foram estruturados para ilustrar a organização em arquivos separados. Não foi realizada compilação nem execução neste registro.