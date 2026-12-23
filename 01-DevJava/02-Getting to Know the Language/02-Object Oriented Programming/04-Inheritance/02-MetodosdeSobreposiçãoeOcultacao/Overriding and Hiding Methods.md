# Overriding and Hiding Methods

## 🎯 Objetivo

Compreender como Java determina qual implementação de um método será utilizada quando uma subclasse redefine um método de instância, quando declara um método estático com a mesma assinatura e quando herda métodos de interfaces. Diferenciar *overriding* (sobrescrita), *hiding* (ocultação) e *overloading* (sobrecarga), além de reconhecer as regras de resolução de métodos *default* e os modificadores permitidos.

## 📚 Conceitos

### 1. Instance Methods — Sobrescrita de métodos de instância

Um método de instância declarado em uma subclasse sobrescreve um método de instância da superclasse quando possui a mesma assinatura — nome, quantidade e tipos dos parâmetros — e um tipo de retorno compatível.

A sobrescrita permite que uma subclasse aproveite um comportamento herdado que já é adequado e o modifique quando necessário.

O método sobrescrito deve manter o tipo de retorno do método original ou retornar um subtipo dele. Quando o retorno é um subtipo, ocorre o chamado **covariant return type** (tipo de retorno covariante).

A anotação `@Override` informa ao compilador que a intenção é sobrescrever um método da superclasse. Se o método não corresponder a um método herdado que possa ser sobrescrito, o compilador gera um erro. A anotação não é obrigatória, mas ajuda a detectar erros de assinatura.

### 2. Static Methods — Ocultação de métodos estáticos

Quando uma subclasse declara um método estático com a mesma assinatura de um método estático da superclasse, o método da subclasse **oculta** (*hides*) o método da superclasse. Isso não é sobrescrita.

A diferença afeta a resolução da chamada:

- **Método de instância sobrescrito:** a implementação executada é a da classe real do objeto.
- **Método estático ocultado:** a implementação chamada depende da classe pela qual o método é referenciado.

No exemplo oficial, `Cat` sobrescreve `testInstanceMethod()` e oculta `testClassMethod()` de `Animal`. Mesmo que uma variável do tipo `Animal` referencie um objeto `Cat`, a chamada ao método de instância executa a versão de `Cat`; a chamada estática qualificada por `Animal` executa a versão de `Animal`.

### 3. Interface Methods — Resolução de métodos herdados de interfaces

Métodos `default` e métodos abstratos de interfaces são herdados como métodos de instância. Quando uma classe herda métodos `default` com a mesma assinatura de diferentes supertipos, o compilador aplica regras para resolver a escolha.

#### 3.1. Métodos de instância têm preferência sobre métodos default

Se uma superclasse fornece um método de instância compatível com um método `default` de uma interface, o método da classe tem preferência.

No exemplo oficial, `Pegasus` estende `Horse` e implementa `Flyer` e `Mythical`. Embora as duas interfaces forneçam um método `identifyMyself()`, o método de instância herdado de `Horse` prevalece. O resultado é `I am a horse.`.

#### 3.2. Métodos já sobrescritos por candidatos mais específicos são ignorados

Quando interfaces compartilham um ancestral, uma implementação herdada que já foi sobrescrita por uma interface mais específica deixa de ser considerada como candidata.

No exemplo oficial:

- `Animal` declara o método `default identifyMyself()`.
- `EggLayer` estende `Animal` e sobrescreve esse método.
- `FireBreather` também estende `Animal`, mas não sobrescreve o método.
- `Dragon` implementa `EggLayer` e `FireBreather`.

A implementação mais específica fornecida por `EggLayer` prevalece, e o resultado é `I am able to lay eggs.`.

#### 3.3. Conflitos entre métodos default exigem sobrescrita explícita

Quando duas interfaces independentes fornecem métodos `default` conflitantes com a mesma assinatura, ou quando um método `default` entra em conflito com um método abstrato, o compilador gera um erro. A classe deve sobrescrever explicitamente o método conflitante.

Dentro dessa sobrescrita, é possível chamar uma implementação específica usando a forma:

```java
InterfaceDireta.super.nomeDoMetodo();
```

O nome antes de `super` deve identificar uma superinterface direta que defina ou herde o método `default` invocado. Essa forma também pode ser utilizada para chamar um método `default` de uma interface mesmo quando não existe conflito entre várias implementações.

#### 3.4. Método de classe pode implementar método abstrato de interface

Um método de instância herdado de uma classe pode satisfazer um método abstrato declarado por uma interface.

No exemplo oficial, `Mustang` estende `Horse` e implementa `Mammal`. O método `identifyMyself()` herdado de `Horse` atende ao contrato abstrato de `Mammal`, sem que `Mustang` precise declarar outra implementação.

**Observação da fonte:** métodos estáticos declarados em interfaces nunca são herdados.

### 4. Modifiers — Modificadores de acesso e natureza do método

O modificador de acesso de um método sobrescrito pode ampliar a visibilidade, mas não pode restringi-la.

Exemplo: um método `protected` da superclasse pode ser sobrescrito como `public` na subclasse, mas não como `private`.

Também não é permitido transformar um método de instância da superclasse em método estático na subclasse, nem transformar um método estático da superclasse em método de instância. Essa alteração gera erro de compilação.

### 5. Summary — Sobrescrita, ocultação e erro de compilação

| Método na superclasse | Método na subclasse | Resultado |
| --- | --- | --- |
| Instância | Instância com assinatura compatível | Sobrescreve (*overrides*) |
| Estático | Instância com mesma assinatura | Erro de compilação |
| Instância | Estático com mesma assinatura | Erro de compilação |
| Estático | Estático com mesma assinatura | Oculta (*hides*) |

Uma subclasse também pode sobrecarregar métodos herdados. A **sobrecarga** (*overloading*) cria métodos distintos, com assinaturas diferentes. Esses métodos não sobrescrevem nem ocultam os métodos de instância da superclasse.

## 🧠 O que memorizar

- Sobrescrita (*overriding*) aplica-se a métodos de instância.
- Para sobrescrever, a subclasse declara um método com a mesma assinatura do método herdado e tipo de retorno igual ou covariante.
- `@Override` sinaliza a intenção de sobrescrever e permite ao compilador detectar incompatibilidades.
- Um método estático com a mesma assinatura de outro método estático da superclasse realiza ocultação (*hiding*), não sobrescrita.
- A chamada de método de instância sobrescrito utiliza a implementação da classe real do objeto.
- A chamada de método estático ocultado depende da classe usada para qualificar a chamada.
- Métodos de instância da classe têm preferência sobre métodos `default` de interfaces.
- Uma implementação de interface mais específica pode prevalecer sobre uma implementação herdada de um ancestral comum.
- Conflitos entre métodos `default` independentes precisam ser resolvidos por uma sobrescrita explícita.
- `InterfaceDireta.super.metodo()` chama uma implementação `default` específica de uma superinterface direta.
- Um método de instância herdado de uma classe pode implementar um método abstrato de interface.
- Métodos estáticos de interfaces não são herdados.
- Um método sobrescrito pode ampliar a visibilidade, mas não reduzi-la.
- Não se pode trocar método de instância por estático, ou vice-versa, ao redefinir a mesma assinatura.
- Sobrecarga (*overloading*) cria outro método; não é sobrescrita nem ocultação.

## 💻 Exemplos de código

Os exemplos abaixo preservam os cenários apresentados pela documentação oficial. Cada bloco é identificado conforme sua dependência. Quando há mais de uma classe ou interface pública, cada tipo público deve ficar em seu próprio arquivo com o mesmo nome do tipo.

### Exemplo 1 — Sobrescrita de método de instância e ocultação de método estático

**Arquivo `Animal.java`:**

```java
public class Animal {
    public static void testClassMethod() {
        IO.println("The static method in Animal");
    }

    public void testInstanceMethod() {
        IO.println("The instance method in Animal");
    }
}
```

**Arquivo `Cat.java`:**

```java
public class Cat extends Animal {
    public static void testClassMethod() {
        IO.println("The static method in Cat");
    }

    @Override
    public void testInstanceMethod() {
        IO.println("The instance method in Cat");
    }

    public static void main(String[] args) {
        Cat myCat = new Cat();
        Animal myAnimal = myCat;

        Animal.testClassMethod();
        myAnimal.testInstanceMethod();
    }
}
```

**Saída:**

```
The static method in Animal
The instance method in Cat
```

A chamada estática foi qualificada por `Animal`, por isso executou o método de `Animal`. A chamada de instância foi feita por uma referência `Animal` que aponta para um objeto `Cat`; por isso executou a implementação sobrescrita em `Cat`.

### Exemplo 2 — Método de classe prevalece sobre métodos default de interfaces

**Arquivo `Horse.java`:**

```java
public class Horse {
    public String identifyMyself() {
        return "I am a horse.";
    }
}
```

**Arquivo `Flyer.java`:**

```java
public interface Flyer {
    default public String identifyMyself() {
        return "I am able to fly.";
    }
}
```

**Arquivo `Mythical.java`:**

```java
public interface Mythical {
    default public String identifyMyself() {
        return "I am a mythical creature.";
    }
}
```

**Arquivo `Pegasus.java`:**

```java
public class Pegasus extends Horse implements Flyer, Mythical {
    public static void main(String... args) {
        Pegasus myApp = new Pegasus();
        IO.println(myApp.identifyMyself());
    }
}
```

**Saída:**

```
I am a horse.
```

O método de instância herdado de `Horse` tem preferência sobre os métodos `default` das interfaces.

### Exemplo 3 — A implementação mais específica da interface prevalece

**Arquivo `Animal.java`:**

```java
public interface Animal {
    default public String identifyMyself() {
        return "I am an animal.";
    }
}
```

**Arquivo `EggLayer.java`:**

```java
public interface EggLayer extends Animal {
    default public String identifyMyself() {
        return "I am able to lay eggs.";
    }
}
```

**Arquivo `FireBreather.java`:**

```java
public interface FireBreather extends Animal {
}
```

**Arquivo `Dragon.java`:**

```java
public class Dragon implements EggLayer, FireBreather {
    public static void main(String... args) {
        Dragon myApp = new Dragon();
        IO.println(myApp.identifyMyself());
    }
}
```

**Saída:**

```
I am able to lay eggs.
```

A implementação declarada em `EggLayer` é mais específica do que a implementação herdada de `Animal`.

### Exemplo 4 — Resolver conflito entre métodos default

**Fragmentos ilustrativos da documentação:** os tipos `EncryptedKey` e os corpos reais dos métodos foram omitidos na fonte fornecida. Portanto, os trechos seguintes não formam, isoladamente, um programa compilável.

**Interface `OperateCar`:**

```java
public interface OperateCar {
    // ...

    default public int startEngine(EncryptedKey key) {
        // Implementation
    }
}
```

**Interface `FlyCar`:**

```java
public interface FlyCar {
    // ...

    default public int startEngine(EncryptedKey key) {
        // Implementation
    }
}
```

**Fragmento da classe `FlyingCar`:**

```java
public class FlyingCar implements OperateCar, FlyCar {
    // ...

    public int startEngine(EncryptedKey key) {
        FlyCar.super.startEngine(key);
        OperateCar.super.startEngine(key);
    }
}
```

A classe precisa sobrescrever `startEngine()` para resolver o conflito. As chamadas qualificadas por `FlyCar.super` e `OperateCar.super` selecionam explicitamente as implementações default. O fragmento original omite o tipo `EncryptedKey`, as implementações e o retorno do método `int`; não deve ser copiado como código pronto para compilação.

### Exemplo 5 — Método herdado de classe implementa método abstrato de interface

**Arquivo `Mammal.java`:**

```java
public interface Mammal {
    String identifyMyself();
}
```

**Arquivo `Horse.java`:**

```java
public class Horse {
    public String identifyMyself() {
        return "I am a horse.";
    }
}
```

**Arquivo `Mustang.java`:**

```java
public class Mustang extends Horse implements Mammal {
    public static void main(String... args) {
        Mustang myApp = new Mustang();
        IO.println(myApp.identifyMyself());
    }
}
```

**Saída:**

```
I am a horse.
```

O método herdado de `Horse` implementa o método abstrato declarado em `Mammal`.

## 🔎 Explicação

A sobrescrita e a ocultação podem parecer semelhantes porque ambas envolvem métodos com o mesmo nome e assinatura em uma superclasse e em uma subclasse. A diferença está na natureza do método.

Um método de instância é resolvido considerando o objeto real. Por isso, uma variável declarada como `Animal` pode referenciar um `Cat` e executar o método sobrescrito em `Cat`. Já métodos estáticos pertencem à classe: a chamada é determinada pela classe usada para qualificá-la, não pelo tipo real de um objeto.

As interfaces acrescentam regras de resolução. Uma implementação de instância herdada de uma classe prevalece sobre métodos `default`. Quando há uma cadeia de interfaces, a implementação mais específica substitui a herdada do ancestral. Se duas interfaces independentes oferecem implementações conflitantes, a classe precisa declarar a própria implementação e pode selecionar explicitamente uma delas com `InterfaceDireta.super.metodo()`.

A regra de visibilidade preserva o contrato de acesso: a subclasse pode disponibilizar o método para mais código, mas não pode restringir o acesso que era permitido pela superclasse. A natureza estática ou de instância também não pode ser alterada durante a redefinição.

## ⚠️ Pontos de atenção

- Não use *overriding* e *hiding* como sinônimos.
- `@Override` deve ser usado para deixar explícita a intenção de sobrescrever; um erro de assinatura será detectado pelo compilador.
- A assinatura considera nome, quantidade e tipos dos parâmetros; o tipo de retorno não integra a assinatura, embora precise ser compatível para a sobrescrita.
- O retorno covariante permite retornar um subtipo do retorno declarado no método sobrescrito.
- Não conclua que um método estático será escolhido pelo tipo real do objeto.
- Métodos `default` de interfaces não prevalecem sobre métodos de instância herdados de classes.
- Em conflitos entre métodos `default` independentes, a classe deve sobrescrever o método.
- O qualificador de `Interface.super` precisa identificar uma superinterface direta que defina ou herde o método default invocado.
- Métodos estáticos de interfaces não são herdados.
- Um método de instância herdado de uma classe pode satisfazer um método abstrato de interface.
- A subclasse pode ampliar a visibilidade do método sobrescrito, mas não reduzi-la.
- Não é permitido mudar método de instância para estático, nem estático para método de instância.
- Sobrecarga cria métodos com assinaturas diferentes; não substitui o método herdado.
- O exemplo de `FlyingCar` é um fragmento incompleto na fonte: não contém a definição de `EncryptedKey`, as implementações dos métodos nem o retorno exigido pelo tipo `int`.

## 📝 Resumo

Métodos de instância com assinatura compatível podem ser sobrescritos por subclasses, permitindo modificar o comportamento herdado. O retorno pode ser igual ou covariante, e `@Override` ajuda o compilador a verificar a intenção. Métodos estáticos com a mesma assinatura são ocultados, e sua chamada depende da classe usada na qualificação. Na herança de interfaces, métodos de instância da classe prevalecem sobre métodos default; implementações mais específicas prevalecem sobre as herdadas de ancestrais; conflitos independentes exigem sobrescrita explícita. A visibilidade pode ser ampliada, mas não reduzida, e a natureza estática ou de instância não pode ser trocada. Sobrecarga é diferente de sobrescrita e ocultação.

## 🏋️ Prática

As atividades abaixo são **complementos didáticos** elaborados a partir dos conceitos da página oficial. Não são exercícios originais da Oracle.

1. **Sobrescrita:** crie uma superclasse com um método de instância e uma subclasse que o sobrescreva. Utilize `@Override` e explique qual versão será executada.
2. **Assinatura:** altere somente o tipo de um parâmetro no método da subclasse. Verifique se ocorreu sobrescrita ou sobrecarga e justifique.
3. **Retorno covariante:** crie uma hierarquia simples de classes e sobrescreva um método retornando um subtipo do tipo declarado na superclasse.
4. **Ocultação:** declare um método estático na superclasse e outro com a mesma assinatura na subclasse. Chame ambos qualificando as classes e compare com uma chamada de instância.
5. **Preferência de classe:** crie uma classe que possua um método de instância e implemente uma interface com um método default de mesma assinatura. Identifique qual implementação é utilizada.
6. **Interface mais específica:** crie uma interface base com método default e uma interface derivada que o sobrescreva. Implemente ambas por meio da interface derivada e explique o resultado.
7. **Conflito default:** implemente duas interfaces independentes com métodos default de mesma assinatura. Resolva o conflito sobrescrevendo o método na classe.
8. **Chamada explícita:** dentro da sobrescrita, invoque a implementação default de uma superinterface direta usando `Interface.super.metodo()`.
9. **Visibilidade:** tente sobrescrever um método `protected` como `private` e depois como `public`. Compare os resultados de compilação.
10. **Método estático e de instância:** tente mudar um método herdado de instância para estático e depois faça o inverso. Registre os erros do compilador.
11. **Implementação de contrato:** crie uma interface com método abstrato e uma classe-base com método de instância compatível. Estenda a classe-base e implemente a interface sem redeclarar o método.

## 🔄 Revisão

Responda sem consultar a documentação:

1. O que caracteriza a sobrescrita de um método de instância?
2. O que é um tipo de retorno covariante?
3. Qual é a finalidade da anotação `@Override`?
4. Qual é a diferença entre sobrescrita e ocultação de método estático?
5. Por que uma referência do tipo da superclasse pode executar o método sobrescrito da subclasse?
6. Como é determinada a versão de um método estático ocultado que será chamada?
7. Qual regra se aplica quando uma classe e uma interface oferecem implementações de instância/default com a mesma assinatura?
8. O que acontece quando uma interface derivada sobrescreve um método default herdado de um ancestral comum?
9. Como o compilador reage a conflitos entre métodos default independentes?
10. Para que serve a sintaxe `InterfaceDireta.super.metodo()`?
11. Um método herdado de uma classe pode implementar um método abstrato de interface? Explique.
12. Métodos estáticos de interfaces são herdados?
13. A subclasse pode reduzir a visibilidade de um método sobrescrito?
14. É permitido transformar um método de instância em estático ao redefini-lo?
15. Qual é a diferença entre sobrecarga e sobrescrita?

## ✅ Checklist

- [ ]  Consigo explicar a diferença entre sobrescrita e ocultação.
- [ ]  Sei identificar a assinatura de um método.
- [ ]  Entendo quando um método de instância é sobrescrito.
- [ ]  Sei explicar o retorno covariante.
- [ ]  Sei utilizar `@Override` e explicar sua finalidade.
- [ ]  Consigo prever qual método de instância será executado.
- [ ]  Consigo prever qual método estático ocultado será chamado.
- [ ]  Entendo a preferência de métodos de instância da classe sobre métodos default.
- [ ]  Sei explicar a resolução por especificidade entre interfaces.
- [ ]  Sei resolver conflitos entre métodos default com uma sobrescrita explícita.
- [ ]  Sei utilizar `InterfaceDireta.super.metodo()` para chamar uma implementação default.
- [ ]  Entendo como um método herdado de classe pode implementar uma interface.
- [ ]  Sei que métodos estáticos de interfaces não são herdados.
- [ ]  Sei que a visibilidade pode ser ampliada, mas não reduzida.
- [ ]  Sei identificar o erro ao trocar método de instância por estático ou vice-versa.
- [ ]  Consigo diferenciar sobrecarga, sobrescrita e ocultação.

## Fonte e referências

- **Fonte oficial:** Overriding and Hiding Methods — Dev.java.
- **Caminho na documentação oficial:** Learn Java → Getting to Know the Language → Object Oriented Programming → Inheritance → Overriding and Hiding Methods.
- **Última atualização informada pela fonte:** 14 de setembro de 2021.

**Observação sobre a organização:** os conceitos, regras e exemplos identificados como conteúdo oficial foram organizados a partir do material fornecido. As atividades práticas e as perguntas de revisão são complementos didáticos; não são exercícios originais da Oracle.