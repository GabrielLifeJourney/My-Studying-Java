# Polymorphism

## 🎯 Objetivo

Compreender o polimorfismo em Java e explicar como a JVM seleciona, em tempo de execução, a implementação de um método de instância sobrescrito conforme o objeto real referenciado. Diferenciar o tipo declarado da variável do tipo real do objeto, reconhecer a invocação de método virtual e compreender os usos de ocultação de campos, da palavra-chave `super`, do encadeamento de construtores e dos modificadores `final` em métodos e classes.

## 📚 Conceitos

### 1. Polimorfismo

Polimorfismo é a capacidade de objetos de subclasses apresentarem comportamentos específicos e, ao mesmo tempo, compartilharem funcionalidades definidas em uma classe mais geral.

A fonte demonstra esse princípio por meio de uma hierarquia de bicicletas:

- `Bicycle`: classe-base que mantém os dados comuns da bicicleta.
- `MountainBike`: subclasse que acrescenta o tipo de suspensão.
- `RoadBike`: subclasse que acrescenta a largura dos pneus.

A classe `Bicycle` recebe um método `printDescription()`, responsável por apresentar os dados comuns de uma instância:

```java
public void printDescription() {
    IO.println("\nBike is in gear " + this.gear
        + " with a cadence of " + this.cadence
        + " and travelling at a speed of " + this.speed + ".");
}
```

As subclasses sobrescrevem esse método para complementar a descrição com informações próprias.

### 2. Sobrescrita e comportamento polimórfico

A classe `MountainBike` adiciona o campo `suspension`, que representa o tipo de suspensão:

- `Front`: amortecedor dianteiro.
- `Dual`: amortecedores dianteiro e traseiro.

**Exemplo apresentado pela fonte — classe `MountainBike`:**

```java
public class MountainBike extends Bicycle {
    private String suspension;

    public MountainBike(
            int startCadence,
            int startSpeed,
            int startGear,
            String suspensionType) {
        super(startCadence, startSpeed, startGear);
        this.setSuspension(suspensionType);
    }

    public String getSuspension() {
        return this.suspension;
    }

    public void setSuspension(String suspensionType) {
        this.suspension = suspensionType;
    }

    @Override
    public void printDescription() {
        super.printDescription();
        IO.println("The MountainBike has a "
            + getSuspension() + " suspension.");
    }
}
```

O método `printDescription()` sobrescrito chama primeiro a implementação da superclasse com `super.printDescription()` e depois acrescenta a informação específica da suspensão.

A classe `RoadBike` acrescenta o campo `tireWidth`, que representa a largura do pneu em milímetros.

**Exemplo apresentado pela fonte — classe `RoadBike`:**

```java
public class RoadBike extends Bicycle {
    // Largura do pneu em milímetros (mm).
    private int tireWidth;

    public RoadBike(
            int startCadence,
            int startSpeed,
            int startGear,
            int newTireWidth) {
        super(startCadence, startSpeed, startGear);
        this.setTireWidth(newTireWidth);
    }

    public int getTireWidth() {
        return this.tireWidth;
    }

    public void setTireWidth(int newTireWidth) {
        this.tireWidth = newTireWidth;
    }

    @Override
    public void printDescription() {
        super.printDescription();
        IO.println("The RoadBike has "
            + getTireWidth() + " MM tires.");
    }
}
```

As duas subclasses sobrescrevem o mesmo método, mas cada uma acrescenta uma informação diferente.

### 3. Tipo da variável e tipo real do objeto

A fonte apresenta um programa de teste que declara três variáveis do tipo `Bicycle`, mas atribui a elas objetos de classes diferentes:

```java
public class TestBikes {
    public static void main(String[] args) {
        Bicycle bike01;
        Bicycle bike02;
        Bicycle bike03;

        bike01 = new Bicycle(20, 10, 1);
        bike02 = new MountainBike(20, 10, 5, "Dual");
        bike03 = new RoadBike(40, 20, 8, 23);

        bike01.printDescription();
        bike02.printDescription();
        bike03.printDescription();
    }
}
```

O tipo declarado das três referências é `Bicycle`. Entretanto, os objetos efetivamente criados são, respectivamente, `Bicycle`, `MountainBike` e `RoadBike`.

A JVM chama a implementação de `printDescription()` correspondente à classe real do objeto referenciado. Ela não escolhe a implementação apenas pelo tipo declarado da variável.

Esse comportamento é chamado de **invocação de método virtual** e demonstra o polimorfismo em Java.

**Saída apresentada pela fonte:**

```
Bike is in gear 1 with a cadence of 20 and travelling at a speed of 10.

Bike is in gear 5 with a cadence of 20 and travelling at a speed of 10.
The MountainBike has a Dual suspension.

Bike is in gear 8 with a cadence of 40 and travelling at a speed of 20.
The RoadBike has 23 MM tires.
```

### 4. Ocultação de campos (Hiding Fields)

Um campo declarado em uma subclasse com o mesmo nome de um campo da superclasse oculta o campo da superclasse. Isso pode ocorrer mesmo quando os tipos dos campos são diferentes.

Dentro da subclasse, o campo herdado ocultado não pode ser acessado pelo seu nome simples. Para referenciá-lo, utiliza-se `super.nomeDoCampo`.

A documentação não recomenda ocultar campos, pois essa prática dificulta a leitura e a compreensão do código.

**Exemplo didático complementar — fragmento de ocultação de campo:**

```java
class Parent {
    protected int value = 10;
}

class Child extends Parent {
    private String value = "texto";

    public void printValues() {
        IO.println(this.value);
        IO.println(super.value);
    }
}
```

O exemplo é um fragmento com duas classes no mesmo arquivo. Em um projeto real, organize os tipos conforme as regras de arquivos e pacotes adotadas. O campo `this.value` representa o campo declarado em `Child`; `super.value` acessa o campo herdado de `Parent`.

### 5. Palavra-chave super: acessar membros da superclasse

Quando um método sobrescreve um método da superclasse, a palavra-chave `super` permite chamar a implementação sobrescrita.

A palavra-chave também permite acessar um campo da superclasse que tenha sido ocultado por um campo de mesmo nome na subclasse. A ocultação de campos, entretanto, continua sendo uma prática desaconselhada.

**Exemplo apresentado pela fonte — classe `Superclass`:**

```java
public class Superclass {
    public void printMethod() {
        IO.println("Printed in Superclass.");
    }
}
```

**Exemplo apresentado pela fonte — classe `Subclass`:**

```java
public class Subclass extends Superclass {
    // Sobrescreve printMethod() de Superclass.
    @Override
    public void printMethod() {
        super.printMethod();
        IO.println("Printed in Subclass");
    }

    public static void main(String[] args) {
        Subclass s = new Subclass();
        s.printMethod();
    }
}
```

Dentro de `Subclass`, a chamada simples `printMethod()` corresponde ao método declarado na própria subclasse. Para executar também a implementação herdada, a classe utiliza `super.printMethod()`.

**Saída apresentada pela fonte:**

```
Printed in Superclass.
Printed in Subclass
```

### 6. Construtores de subclasses e super

A palavra-chave `super` também pode invocar um construtor da superclasse.

No exemplo da fonte, o construtor de `MountainBike` recebe os valores necessários para inicializar a parte herdada de `Bicycle` e depois inicializa o campo próprio `seatHeight`:

```java
public MountainBike(
        int startHeight,
        int startCadence,
        int startSpeed,
        int startGear) {
    super(startCadence, startSpeed, startGear);
    seatHeight = startHeight;
}
```

A chamada a um construtor da superclasse pode assumir duas formas:

```java
super();
```

ou

```java
super(parameterList);
```

- `super()`: invoca o construtor sem argumentos da superclasse.
- `super(parameterList)`: invoca um construtor da superclasse cuja lista de parâmetros corresponde aos argumentos fornecidos.

Se um construtor não invocar explicitamente um construtor da superclasse, o compilador insere implicitamente uma chamada ao construtor sem argumentos. Se a superclasse não possuir um construtor sem argumentos acessível, ocorrerá um erro de compilação. A classe `Object` possui esse construtor.

A execução dos construtores forma uma cadeia que segue a hierarquia até chegar a `Object`. Esse processo é chamado de **encadeamento de construtores (constructor chaining)**.

**Observação temporal apresentada pela fonte:** até Java 24, a invocação explícita do construtor da superclasse precisava ser a primeira instrução do construtor da subclasse. A partir de Java 25, a fonte informa que é possível executar determinadas instruções antes dessa invocação. Isso não significa que qualquer instrução possa ser colocada livremente antes de `super(...)`; devem ser respeitadas as regras da linguagem para corpos flexíveis de construtores.

### 7. Classes e métodos final

A palavra-chave `final` pode ser aplicada a métodos para impedir que subclasses os sobrescrevam.

Um método `final` possui uma implementação que não pode ser redefinida por uma subclasse. A documentação cita que a própria classe `Object` declara vários métodos como `final`.

Pode ser apropriado declarar um método como `final` quando sua implementação não deve ser alterada e sua estabilidade é importante para manter o estado consistente do objeto.

**Exemplo apresentado pela fonte — método final em `ChessAlgorithm`:**

```java
class ChessAlgorithm {
    enum ChessPlayer {
        WHITE, BLACK
    }

    final ChessPlayer getFirstPlayer() {
        return ChessPlayer.WHITE;
    }
}
```

A fonte também recomenda que métodos chamados por construtores geralmente sejam declarados `final`. Se o construtor chamar um método que possa ser sobrescrito, uma subclasse poderá redefinir esse método e produzir resultados inesperados durante a construção do objeto.

Uma classe inteira também pode ser declarada como `final`. Nesse caso, nenhuma outra classe poderá estendê-la.

A documentação utiliza `String` como exemplo de classe final, associando essa característica à criação de classes imutáveis.

**Exemplo didático complementar — classe final:**

```java
public final class ImmutableCode {
    private final String value;

    public ImmutableCode(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
```

O exemplo é uma classe independente. Salve-a em `ImmutableCode.java`. A declaração `final` impede que outra classe estenda `ImmutableCode`; o campo `final` impede que a referência armazenada em `value` seja reatribuída após sua inicialização.

## 🧠 O que memorizar

- Polimorfismo permite que subclasses forneçam comportamentos específicos, mantendo funcionalidades comuns herdadas da superclasse.
- Uma subclasse pode sobrescrever um método de instância da superclasse.
- O método sobrescrito pode complementar o comportamento herdado chamando `super.nomeDoMetodo()`.
- O tipo declarado de uma variável de referência não determina sozinho qual implementação sobrescrita será executada.
- A JVM seleciona o método de instância conforme a classe real do objeto em tempo de execução. Esse comportamento é a invocação de método virtual.
- `MountainBike` e `RoadBike` sobrescrevem `printDescription()` para apresentar dados específicos.
- Um campo com o mesmo nome de um campo da superclasse oculta esse campo.
- `super.nomeDoCampo` permite acessar o campo ocultado da superclasse.
- A documentação desaconselha a ocultação de campos.
- `super()` chama o construtor sem argumentos da superclasse.
- `super(argumentos)` chama um construtor compatível da superclasse.
- Sem uma chamada explícita, o compilador tenta inserir a chamada ao construtor sem argumentos da superclasse.
- Se não existir um construtor sem argumentos compatível, a compilação falha.
- O encadeamento de construtores percorre a hierarquia até `Object`.
- Desde Java 25, determinadas instruções podem aparecer antes da invocação explícita do construtor da superclasse, respeitando as regras da linguagem.
- Um método `final` não pode ser sobrescrito.
- Uma classe `final` não pode ser estendida.
- Métodos chamados durante a construção de objetos geralmente devem ser `final` para evitar redefinições inesperadas em subclasses.

## 💻 Exemplos de código

Os exemplos oficiais desta lição foram organizados em blocos separados para facilitar o estudo. Os blocos de `MountainBike` e `RoadBike` pressupõem a classe-base `Bicycle` apresentada na lição anterior, com os campos `cadence`, `gear` e `speed`, seu construtor e o método `printDescription()`.

### Exemplo 1 — Classe-base Bicycle

**Complemento de organização:** a fonte desta lição apresenta a adição de `printDescription()` à classe `Bicycle`; a classe completa abaixo reúne esse método com os campos e o construtor usados no exemplo anterior.

**Arquivo `Bicycle.java`:**

```java
public class Bicycle {
    public int cadence;
    public int gear;
    public int speed;

    public Bicycle(int startCadence, int startSpeed, int startGear) {
        this.gear = startGear;
        this.cadence = startCadence;
        this.speed = startSpeed;
    }

    public void printDescription() {
        IO.println("\nBike is in gear " + this.gear
            + " with a cadence of " + this.cadence
            + " and travelling at a speed of " + this.speed + ".");
    }
}
```

### Exemplo 2 — Subclasses MountainBike e RoadBike

Use os dois códigos apresentados nos conceitos, salvando cada classe pública em seu próprio arquivo:

- `MountainBike.java`
- `RoadBike.java`

### Exemplo 3 — Testar a invocação de método virtual

**Arquivo `TestBikes.java`:**

```java
public class TestBikes {
    public static void main(String[] args) {
        Bicycle bike01 = new Bicycle(20, 10, 1);
        Bicycle bike02 = new MountainBike(20, 10, 5, "Dual");
        Bicycle bike03 = new RoadBike(40, 20, 8, 23);

        bike01.printDescription();
        bike02.printDescription();
        bike03.printDescription();
    }
}
```

As quatro classes públicas do exemplo — `Bicycle`, `MountainBike`, `RoadBike` e `TestBikes` — devem ficar em arquivos separados com os respectivos nomes. O conjunto pressupõe um ambiente Java que disponibilize `IO.println`, conforme o código da fonte. Caso o ambiente utilizado não disponibilize essa classe, substitua as chamadas por `System.out.println`.

### Exemplo 4 — Chamar o método da superclasse

Os exemplos `Superclass.java` e `Subclass.java` apresentados na seção anterior demonstram a chamada à implementação herdada por meio de `super.printMethod()`. Salve cada classe pública em seu próprio arquivo.

### Exemplo 5 — Construtor da subclasse

O fragmento de construtor de `MountainBike` apresentado na seção de construtores pressupõe uma classe que possua o campo `seatHeight` e uma superclasse com construtor compatível. Ele é um fragmento de implementação, não uma classe completa isolada.

### Exemplo 6 — Método e classe final

O exemplo `ChessAlgorithm` demonstra um método que não pode ser sobrescrito. O exemplo `ImmutableCode` demonstra uma classe que não pode ser estendida. Salve a classe pública `ImmutableCode` em `ImmutableCode.java`.

## 🔎 Explicação

O polimorfismo fica evidente quando uma referência de tipo geral aponta para objetos de subclasses diferentes. No exemplo das bicicletas, todas as variáveis são declaradas como `Bicycle`, mas cada objeto mantém sua identidade concreta: um é `Bicycle`, outro é `MountainBike` e o terceiro é `RoadBike`.

Quando o programa executa `bike02.printDescription()`, a JVM verifica o objeto real referenciado e executa a implementação sobrescrita em `MountainBike`. A chamada continua sendo feita por uma referência do tipo `Bicycle`, mas o comportamento executado corresponde à classe do objeto. Assim, o código que utiliza a referência não precisa conhecer previamente todas as subclasses para chamar o método comum.

A palavra-chave `super` resolve outra necessidade: acessar explicitamente a implementação ou o membro pertencente à superclasse. Na sobrescrita de métodos, ela permite reaproveitar o comportamento original antes de acrescentar o comportamento específico da subclasse. Em construtores, permite inicializar corretamente a parte herdada do objeto.

A ocultação de campos é diferente da sobrescrita de métodos. Ela cria dois campos distintos na hierarquia com o mesmo nome e torna a leitura do código mais difícil. Por esse motivo, a fonte recomenda evitá-la.

Por fim, `final` estabelece limites à extensão de comportamento: aplicado a um método, impede sua sobrescrita; aplicado a uma classe, impede a criação de subclasses. Isso é útil quando a implementação ou a própria hierarquia precisa permanecer controlada.

## ⚠️ Pontos de atenção

- **Tipo declarado não é tipo real:** uma variável `Bicycle` pode referenciar um objeto `MountainBike` ou `RoadBike`.
- **Polimorfismo demonstrado nesta lição:** a seleção dinâmica apresentada refere-se à sobrescrita de métodos de instância.
- **Não confunda sobrescrita com ocultação de campos:** a fonte trata a ocultação de campos separadamente e não a apresenta como mecanismo polimórfico.
- **Não confunda `this` com `super`:** `this` referencia o objeto atual; `super` qualifica o acesso ao membro da superclasse.
- **Não remova a chamada ao construtor da superclasse sem verificar os construtores disponíveis:** se não houver construtor sem argumentos compatível, o código não compilará.
- **Encadeamento:** a construção de uma instância envolve a execução encadeada dos construtores da hierarquia.
- **Java 25:** a possibilidade de executar instruções antes da chamada explícita a `super(...)` não elimina as restrições da linguagem para essa região do construtor.
- **Ocultação de campos:** embora `super.campo` permita acessar o campo herdado, a documentação recomenda evitar campos com nomes repetidos na hierarquia.
- **Métodos `final`:** não podem ser sobrescritos por subclasses.
- **Classes `final`:** não podem ser estendidas.
- **Compatibilidade do exemplo:** `IO.println` deve estar disponível no ambiente Java usado. Se não estiver, utilize `System.out.println` para a saída.
- Os exemplos foram organizados a partir da transcrição fornecida. Não foi executada compilação nesta etapa.

## 📝 Resumo

Polimorfismo permite que referências de uma superclasse apontem para objetos de subclasses e que a JVM execute a implementação sobrescrita correspondente ao tipo real do objeto. No exemplo, `Bicycle`, `MountainBike` e `RoadBike` compartilham `printDescription()`, mas as subclasses acrescentam informações específicas. A palavra-chave `super` permite chamar métodos, acessar campos ocultados e invocar construtores da superclasse. Construtores são encadeados ao longo da hierarquia. A palavra-chave `final` impede a sobrescrita de métodos ou a extensão de classes, conforme o local em que é aplicada.

## 🏋️ Prática

As atividades abaixo são **complementos didáticos**, elaborados a partir dos conceitos desta lição. Não são exercícios originais da Oracle.

1. **Três tipos de bicicleta:** implemente `Bicycle`, `MountainBike` e `RoadBike`. Crie uma instância de cada classe e invoque `printDescription()`.
2. **Referência geral:** declare três variáveis do tipo `Bicycle` e atribua a elas instâncias das três classes. Antes de executar, escreva qual implementação de `printDescription()` espera que seja chamada em cada caso e justifique.
3. **Novo subtipo:** crie uma classe `ElectricBike` que estenda `Bicycle`, acrescente um campo próprio e sobrescreva `printDescription()`. Utilize uma referência do tipo `Bicycle` para chamar o método.
4. **Reutilização com super:** remova temporariamente `super.printDescription()` da subclasse. Compare as saídas e explique qual parte do comportamento herdado deixou de ser executada.
5. **Ocultação de campos:** crie uma superclasse e uma subclasse com campos de mesmo nome. Acesse os dois campos dentro da subclasse usando `this` e `super`. Explique por que a documentação desaconselha essa estrutura.
6. **Construtores:** crie uma superclasse sem construtor sem argumentos e uma subclasse. Investigue o erro que aparece quando a subclasse não invoca explicitamente um construtor compatível.
7. **Encadeamento:** acrescente uma terceira classe à hierarquia e registre a ordem em que os construtores são executados.
8. **Método final:** declare um método `final` na superclasse e tente sobrescrevê-lo na subclasse. Observe o erro de compilação.
9. **Classe final:** declare uma classe como `final` e tente estendê-la. Explique a mensagem do compilador.

## 🔄 Revisão

Responda sem consultar a documentação:

1. O que significa polimorfismo no exemplo das bicicletas?
2. Por que uma variável declarada como `Bicycle` consegue referenciar um objeto `MountainBike`?
3. Ao chamar `printDescription()` por uma referência `Bicycle`, como a JVM determina a implementação executada?
4. O que é invocação de método virtual?
5. Qual é a finalidade de chamar `super.printDescription()` dentro do método sobrescrito?
6. O que acontece quando uma subclasse declara um campo com o mesmo nome de um campo da superclasse?
7. Como acessar o campo da superclasse que foi ocultado?
8. Qual é a diferença entre `super()` e `super(argumentos)`?
9. O que acontece quando o construtor da subclasse não chama explicitamente um construtor da superclasse?
10. O que é encadeamento de construtores?
11. Qual é a restrição geral para a posição da chamada explícita a `super(...)` e qual mudança a fonte destaca a partir do Java 25?
12. O que significa declarar um método como `final`?
13. O que significa declarar uma classe como `final`?
14. Por que métodos chamados durante a construção de um objeto geralmente devem ser `final`?

## ✅ Checklist

- [ ]  Consigo explicar polimorfismo com minhas próprias palavras.
- [ ]  Sei diferenciar o tipo declarado da referência e o tipo real do objeto.
- [ ]  Consigo explicar como a JVM escolhe a implementação de um método sobrescrito.
- [ ]  Sei identificar uma invocação de método virtual.
- [ ]  Consigo sobrescrever um método em uma subclasse.
- [ ]  Sei chamar a implementação da superclasse usando `super.nomeDoMetodo()`.
- [ ]  Entendo o que significa ocultar um campo e por que essa prática é desaconselhada.
- [ ]  Sei acessar um campo da superclasse usando `super.nomeDoCampo`.
- [ ]  Sei utilizar `super()` e `super(argumentos)` em construtores.
- [ ]  Entendo o encadeamento de construtores.
- [ ]  Conheço a observação sobre corpos flexíveis de construtores a partir do Java 25.
- [ ]  Sei explicar o efeito de `final` em métodos.
- [ ]  Sei explicar o efeito de `final` em classes.

## Fonte e referências

- **Fonte oficial:** Polymorphism — Dev.java.
- **Caminho na documentação oficial:** Learn Java → Getting to Know the Language → Object Oriented Programming → Inheritance → Polymorphism.
- **Última atualização informada pela fonte:** 14 de setembro de 2021.

**Observação sobre a organização:** os conceitos e exemplos identificados como conteúdo oficial foram organizados a partir da página e da transcrição fornecida. A classe completa `Bicycle`, o exemplo de ocultação de campos, a classe `ImmutableCode`, as atividades práticas e as perguntas de revisão são complementos didáticos. A observação sobre Java 25 foi preservada conforme a fonte fornecida.