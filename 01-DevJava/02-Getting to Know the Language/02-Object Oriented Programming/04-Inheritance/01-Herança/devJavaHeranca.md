## 🎯 Objetivo

Compreender como a herança permite que uma classe Java reutilize campos e métodos de outra classe. Identificar superclasse, subclasse, hierarquia, membros herdados, acesso a membros privados, conversão de tipos de objetos e diferenças entre herança múltipla de estado, implementação e tipo.

## 📚 Conceitos

### 1. O que é herança?

Na linguagem Java, uma classe pode ser derivada de outra classe e herdar campos e métodos dela.

- **Subclasse:** classe derivada de outra classe; também chamada de classe derivada, classe estendida ou classe filha.
- **Superclasse:** classe da qual a subclasse deriva; também chamada de classe base ou classe pai.

Com exceção de `Object`, que não possui superclasse, toda classe Java tem uma única superclasse direta. Isso caracteriza a **herança simples**. Quando nenhuma superclasse é declarada explicitamente, a classe é implicitamente uma subclasse de `Object`.

Uma classe pode derivar de outra classe que, por sua vez, deriva de outra, formando uma cadeia de herança até `Object`. A herança permite reutilizar campos e métodos existentes. Uma subclasse herda os membros da superclasse: campos, métodos e classes aninhadas. **Construtores não são membros e não são herdados**, embora o construtor da superclasse possa ser invocado pela subclasse.

### 2. A classe `Object` e a hierarquia

A classe `Object`, definida no pacote `java.lang`, fornece comportamentos comuns a todas as classes Java, inclusive às classes criadas pelo programador.

- `Object` está no topo da hierarquia e é a classe mais geral.
- Classes mais próximas da base da hierarquia oferecem comportamentos mais especializados.
- Na ausência de outra superclasse explícita, uma classe deriva implicitamente de `Object`.

### 3. Exemplo de herança: `Bicycle` e `MountainBike`

A superclasse `Bicycle` define três campos, um construtor e quatro métodos:

```java
public class Bicycle {
    // A classe Bicycle possui três campos
    public int cadence;
    public int gear;
    public int speed;

    // A classe Bicycle possui um construtor
    public Bicycle(int startCadence, int startSpeed, int startGear) {
        gear = startGear;
        cadence = startCadence;
        speed = startSpeed;
    }

    // A classe Bicycle possui quatro métodos
    public void setCadence(int newValue) {
        cadence = newValue;
    }

    public void setGear(int newValue) {
        gear = newValue;
    }

    public void applyBrake(int decrement) {
        speed -= decrement;
    }

    public void speedUp(int increment) {
        speed += increment;
    }
}
```

A classe `MountainBike` declara `Bicycle` como superclasse por meio da palavra-chave `extends`:

```java
public class MountainBike extends Bicycle {
    // A subclasse MountainBike adiciona um campo
    public int seatHeight;

    // A subclasse MountainBike possui um construtor
    public MountainBike(int startHeight,
                        int startCadence,
                        int startSpeed,
                        int startGear) {
        super(startCadence, startSpeed, startGear);
        seatHeight = startHeight;
    }

    // A subclasse MountainBike adiciona um método
    public void setHeight(int newValue) {
        seatHeight = newValue;
    }
}
```

`MountainBike` herda os campos e métodos de `Bicycle` e acrescenta o campo `seatHeight` e o método `setHeight()`. Desconsiderando o construtor, a subclasse reúne os membros herdados e os que declarou: quatro campos e cinco métodos, sem precisar reimplementar os membros de `Bicycle`.

O uso de `super(...)` no construtor de `MountainBike` invoca o construtor da superclasse, passando os valores necessários para inicializar `cadence`, `speed` e `gear`.

### 4. O que uma subclasse pode fazer?

Uma subclasse herda todos os membros `public` e `protected` da superclasse, independentemente do pacote em que esteja. Se estiver no mesmo pacote da superclasse, também herda os membros com acesso de pacote (*package-private*).

Os membros herdados podem ser utilizados, substituídos, ocultados ou complementados:

1. Usar diretamente os campos herdados.
2. Declarar na subclasse um campo com o mesmo nome de um campo da superclasse, ocultando-o. A documentação não recomenda essa prática.
3. Declarar novos campos que não existem na superclasse.
4. Usar diretamente os métodos herdados.
5. Declarar um método de instância com a mesma assinatura de um método da superclasse, sobrescrevendo-o (*overriding*).
6. Declarar um método estático com a mesma assinatura de um método estático da superclasse, ocultando-o (*hiding*).
7. Declarar novos métodos que não existem na superclasse.
8. Criar um construtor na subclasse que invoque o construtor da superclasse, implicitamente ou com a palavra-chave `super`.

A documentação apresenta os detalhes de sobrescrita e ocultação nas seções seguintes da lição.

### 5. Membros privados da superclasse

Uma subclasse **não herda os membros `private`** da superclasse.

Entretanto, se a superclasse disponibilizar métodos `public` ou `protected` para acessar seus campos privados, a subclasse poderá utilizar esses métodos.

Uma classe aninhada tem acesso a todos os membros privados da classe que a contém, incluindo campos e métodos. Assim, uma classe aninhada `public` ou `protected` herdada por uma subclasse pode ter acesso indireto aos membros privados da superclasse.

### 6. Conversão de objetos (*casting*)

Um objeto é do tipo da classe a partir da qual foi instanciado. Por exemplo:

```java
MountainBike myBike = new MountainBike(
        25, 10, 20, 3
);
```

`myBike` é do tipo `MountainBike`. Como `MountainBike` descende de `Bicycle` e de `Object`, uma instância de `MountainBike` também pode ser utilizada onde um objeto `Bicycle` ou `Object` é esperado.

A relação inversa não é garantida: um `Bicycle` pode ser um `MountainBike`, mas não necessariamente. Da mesma forma, um `Object` pode referenciar um `Bicycle` ou um `MountainBike`, mas não necessariamente.

#### 6.1. Conversão implícita (*upcasting*)

Uma referência de uma classe mais geral pode receber um objeto de uma subclasse:

```java
Object obj = new MountainBike(
        25, 10, 20, 3
);
```

Nesse exemplo, `obj` é declarado como `Object`, mas referencia uma instância de `MountainBike`. A atribuição é uma conversão implícita, permitida pela relação de herança.

#### 6.2. Conversão explícita (*downcasting*)

O caminho inverso não é aceito automaticamente pelo compilador:

```java
MountainBike myBike = obj; // Erro de compilação
```

O compilador conhece o tipo declarado de `obj` (`Object`), mas não pode garantir que o objeto referenciado seja um `MountainBike`. É possível solicitar uma conversão explícita:

```java
MountainBike myBike = (MountainBike) obj;
```

A conversão explícita insere uma verificação em tempo de execução. Se `obj` não referenciar um `MountainBike`, será lançada uma exceção.

#### 6.3. Verificação com `instanceof`

O operador `instanceof` permite verificar se o objeto referenciado é compatível com o tipo antes de realizar a conversão:

```java
if (obj instanceof MountainBike) {
MountainBike myBike = (MountainBike) obj;
}
```

A condição verifica o tipo real do objeto. Se for verdadeira, a conversão apresentada no bloco não provocará uma exceção de incompatibilidade de tipo.

### 7. Herança múltipla de estado, implementação e tipo

A documentação diferencia três conceitos:

#### 7.1. Herança múltipla de estado

Classes podem declarar campos, e os objetos armazenam seu estado nesses campos. Java não permite que uma classe estenda mais de uma classe, evitando ambiguidades da herança múltipla de estado.

Se uma classe pudesse herdar campos de várias superclasses, poderiam existir conflitos sobre qual campo ou inicialização deveria prevalecer quando métodos ou construtores de superclasses diferentes trabalhassem com o mesmo estado.

Interfaces não possuem campos de instância, portanto não introduzem esse problema de herança múltipla de estado.

#### 7.2. Herança múltipla de implementação

É a possibilidade de herdar definições de métodos de mais de uma classe. Esse modelo pode produzir conflitos de nomes e ambiguidades: quando superclasses diferentes oferecem métodos com o mesmo nome, pode não ser evidente qual implementação deve ser utilizada.

A documentação também observa que métodos `default` introduzem uma forma de herança múltipla de implementação por meio de interfaces. Uma classe pode implementar mais de uma interface que contenha métodos `default` com o mesmo nome. O compilador Java aplica regras para determinar qual implementação será utilizada.

#### 7.3. Herança múltipla de tipo

Java suporta herança múltipla de tipos: uma classe pode implementar mais de uma interface.

Um objeto pode ter vários tipos: o tipo de sua própria classe e os tipos de todas as interfaces implementadas por essa classe. Assim, uma variável declarada com o tipo de uma interface pode referenciar objetos instanciados a partir de qualquer classe que implemente essa interface.

A documentação também observa que uma classe pode herdar diferentes implementações de métodos declarados como `default` ou `static` nas interfaces que estende. Nesses casos, o compilador ou o programador precisa resolver qual implementação utilizar, conforme as regras da linguagem.

## 🧠 O que memorizar

- **Subclasse** é a classe derivada; **superclasse** é a classe de origem.
- Java utiliza herança simples entre classes: cada classe tem uma única superclasse direta.
- Toda classe, exceto `Object`, possui uma superclasse; sem declaração explícita, a superclasse é `Object`.
- `Object` está no topo da hierarquia e define comportamentos comuns às classes.
- `extends` declara a relação de herança entre classes.
- Uma subclasse herda campos, métodos e classes aninhadas, mas não herda construtores.
- `super(...)` invoca o construtor da superclasse.
- Membros `public` e `protected` são herdados; membros de acesso de pacote são herdados quando as classes estão no mesmo pacote.
- Membros `private` não são herdados.
- Sobrescrita (*overriding*) aplica-se a métodos de instância; ocultação (*hiding*) pode ocorrer com campos e métodos estáticos.
- O *upcasting* para uma superclasse é implícito; o *downcasting* exige conversão explícita e pode falhar em tempo de execução.
- `instanceof` permite verificar o tipo do objeto antes de uma conversão explícita.
- Java não permite herança múltipla de estado entre classes, mas permite que uma classe implemente múltiplas interfaces e herde múltiplos tipos.

## 💻 Exemplos de código

Os exemplos `Bicycle`, `MountainBike`, conversão de referências e verificação com `instanceof` apresentados nesta documentação foram organizados a partir dos exemplos da página oficial. Os exemplos de código mantêm os conceitos e a estrutura do material fornecido.

**Importante sobre os trechos:** os blocos são exemplos didáticos independentes, não um único arquivo Java pronto para compilar. Quando houver uma classe `public`, salve cada classe pública em seu próprio arquivo com o mesmo nome da classe, por exemplo, `Bicycle.java` e `MountainBike.java`. Trechos que dependem de uma variável criada anteriormente devem ser lidos em sequência, conforme a explicação.

## 🔎 Explicação

A herança estabelece uma relação entre classes. A subclasse aproveita os membros acessíveis da superclasse e pode acrescentar novos campos e métodos ou fornecer comportamentos próprios. Isso favorece a reutilização de código e permite organizar classes em uma hierarquia de especialização.

A herança não significa que todos os elementos da superclasse são copiados ou ficam diretamente acessíveis: construtores não são herdados e membros privados não são herdados. A subclasse pode, porém, invocar um construtor da superclasse e utilizar métodos acessíveis que exponham operações sobre o estado privado.

No *casting*, é essencial distinguir o tipo declarado da referência do tipo real do objeto. Uma referência de tipo mais geral pode apontar para um objeto de uma subclasse. Para recuperar uma referência mais específica, é necessária uma conversão explícita, que deve ser compatível com o objeto em tempo de execução.

Por fim, a restrição de herança simples entre classes não impede que um objeto tenha múltiplos tipos por meio das interfaces implementadas. Essa distinção explica por que Java evita herança múltipla de estado entre classes, mas permite múltiplas interfaces.

## ⚠️ Pontos de atenção

- Não confunda **classe** com **objeto**: herança é uma relação entre classes; *casting* opera sobre referências a objetos.
- Construtores não são herdados. A subclasse precisa invocar um construtor da superclasse, direta ou indiretamente.
- `private` não é herdado; métodos de acesso `public` ou `protected` podem permitir que a subclasse trabalhe indiretamente com campos privados.
- Declarar um campo com o mesmo nome de um campo herdado causa ocultação de campo; a documentação não recomenda essa prática.
- Não confunda sobrescrita de método de instância com ocultação de método estático.
- Uma conversão explícita não transforma o objeto em outro tipo. Ela apenas solicita ao compilador uma referência mais específica e é verificada em tempo de execução.
- Um `Object` não é necessariamente um `MountainBike`; verifique a compatibilidade antes de converter.
- `instanceof` evita a conversão quando a condição é falsa.
- Java não permite estender duas classes, mas permite implementar múltiplas interfaces.
- A herança múltipla de tipo não deve ser confundida com herança múltipla de estado ou de implementação.

## 📝 Resumo

Herança permite que uma subclasse reutilize membros acessíveis de uma superclasse. Em Java, cada classe possui uma única superclasse direta e, na ausência de declaração explícita, deriva de `Object`. Construtores não são herdados, membros privados não são herdados e a subclasse pode invocar o construtor da superclasse com `super`. O *casting* permite utilizar uma referência em outro tipo compatível com a hierarquia, sendo implícito ao subir para um tipo mais geral e explícito ao descer para um tipo mais específico. Java não oferece herança múltipla de estado entre classes, mas permite herança múltipla de tipo por meio da implementação de várias interfaces.

## 🏋️ Prática

As atividades abaixo são **complementos didáticos**, elaborados a partir dos conceitos da página oficial. Não são exercícios originais da Oracle.

1. **Bicycle e MountainBike:** implemente as duas classes. Crie uma instância de `MountainBike` e utilize os campos e métodos herdados de `Bicycle`.
2. **Construtor da superclasse:** remova temporariamente a chamada `super(...)` e observe o erro de compilação. Explique por que a subclasse precisa invocar um construtor compatível da superclasse.
3. **Membros privados:** altere um campo de `Bicycle` para `private`. Tente acessá-lo diretamente em `MountainBike` e depois disponibilize um método de acesso na superclasse.
4. **Sobrescrita:** crie em `MountainBike` um método de instância com a mesma assinatura de um método herdado. Explique qual comportamento é utilizado por uma chamada feita por uma referência à subclasse.
5. **Upcasting:** atribua uma instância de `MountainBike` a uma variável `Bicycle`. Identifique quais operações estão disponíveis pelo tipo declarado da referência.
6. **Downcasting:** converta a referência de volta para `MountainBike`. Teste a conversão com uma referência que aponta para um objeto que não seja `MountainBike` e observe o resultado.
7. **instanceof:** antes de realizar o *downcasting*, utilize `instanceof` para verificar o tipo do objeto.
8. **Interfaces:** crie duas interfaces e uma classe que implemente ambas. Declare referências usando cada tipo de interface e explique por que o objeto pode ser referenciado pelos dois tipos.

## 🔄 Revisão

Responda sem consultar a documentação:

1. Qual é a diferença entre subclasse e superclasse?
2. Por que toda classe Java, com exceção de `Object`, tem uma superclasse?
3. Quais membros são herdados por uma subclasse? E quais não são?
4. Por que construtores não são herdados?
5. Qual é a finalidade de `extends` e `super(...)`?
6. Qual é a diferença entre sobrescrita de método e ocultação de método estático?
7. Por que uma subclasse não pode acessar diretamente os membros privados da superclasse?
8. O que diferencia *upcasting* de *downcasting*?
9. Por que uma conversão explícita pode lançar uma exceção em tempo de execução?
10. Como `instanceof` ajuda a verificar uma conversão?
11. Por que Java não permite que uma classe estenda mais de uma classe?
12. Como Java permite herança múltipla de tipo?
13. Qual é a diferença entre herança múltipla de estado, implementação e tipo?

## ✅ Checklist

- [ ]  Consigo explicar a diferença entre subclasse e superclasse.
- [ ]  Sei explicar a posição de `Object` na hierarquia de classes.
- [ ]  Consigo declarar uma subclasse com `extends`.
- [ ]  Sei utilizar `super(...)` para invocar o construtor da superclasse.
- [ ]  Entendo quais membros são herdados e quais não são.
- [ ]  Sei diferenciar sobrescrita e ocultação.
- [ ]  Consigo explicar por que membros privados não são herdados.
- [ ]  Sei distinguir o tipo declarado da referência e o tipo real do objeto.
- [ ]  Consigo explicar e utilizar *upcasting* e *downcasting*.
- [ ]  Sei utilizar `instanceof` antes de uma conversão explícita.
- [ ]  Entendo por que Java não permite herança múltipla de estado entre classes.
- [ ]  Sei explicar como interfaces permitem herança múltipla de tipo.

## Fonte e referências

- **Fonte oficial:** Inheritance — Dev.java
- **Caminho na documentação oficial:** Learn Java → Getting to Know the Language → Object Oriented Programming → Inheritance → Inheritance.
- **Última atualização informada pela fonte:** 14 de setembro de 2021.

**Observação sobre a organização:** os conceitos e exemplos identificados como conteúdo oficial foram organizados a partir do material fornecido. As atividades práticas, as perguntas de revisão e a estrutura didática de estudo são complementos; não são exercícios originais da Oracle.