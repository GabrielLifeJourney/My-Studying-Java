# Using an Interface as a Type

## 🎯 Objetivo

Compreender que uma interface também é um tipo de referência em Java e pode ser utilizada como tipo de variável, parâmetro e retorno de método. Aplicar o polimorfismo por interface para escrever métodos que operam sobre objetos de classes diferentes, desde que cumpram o mesmo contrato.

## 📚 Conceitos

### 1. Interface como tipo de referência

Ao declarar uma interface, você também define um novo tipo de referência. Uma variável cujo tipo é uma interface pode referenciar qualquer objeto cuja classe implemente essa interface.

Exemplo conceitual:

```java
Relatable item = new RectanglePlus(10, 5);
```

A variável é do tipo `Relatable`, mas o objeto concreto é um `RectanglePlus`. Por meio dessa referência, só podem ser acessados os membros declarados no tipo `Relatable` (e os membros herdados por ele).

### 2. Utilizar a interface em parâmetros e retornos

A fonte apresenta um método que recebe dois objetos como `Object`, converte-os para `Relatable` e compara os objetos:

```java
public Object findLargest(Object object1, Object object2) {
    Relatable obj1 = (Relatable) object1;
    Relatable obj2 = (Relatable) object2;

    if (obj1.isLargerThan(obj2) > 0) {
        return object1;
    } else {
        return object2;
    }
}
```

A conversão permite chamar `isLargerThan()`, pois esse método está declarado na interface. Entretanto, a conversão só é válida se os objetos realmente implementarem `Relatable`.

Uma assinatura que recebe diretamente a interface evita a conversão explícita:

```java
public Relatable findLargest(
        Relatable object1, Relatable object2) {
    if (object1.isLargerThan(object2) > 0) {
        return object1;
    }
    return object2;
}
```

### 3. Comparar sem depender da classe concreta

A fonte também apresenta métodos para encontrar o menor objeto e verificar igualdade. O objetivo é operar sobre o contrato `Relatable`, sem exigir que os objetos pertençam à mesma hierarquia de classes.

```java
public Relatable findSmallest(
        Relatable object1, Relatable object2) {
    if (object1.isLargerThan(object2) < 0) {
        return object1;
    }
    return object2;
}
```

Para igualdade segundo o contrato, a comparação deve envolver os dois objetos:

```java
public boolean isEqual(
        Relatable object1, Relatable object2) {
    return object1.isLargerThan(object2) == 0;
}
```

A página oficial contém um erro no exemplo de `isEqual()`: compara `object1` com ele próprio, em vez de comparar `object1` com `object2`. O código acima corrige essa inconsistência.

### 4. Interface e herança de classe

Uma classe Java pode estender uma única classe, mas implementar múltiplas interfaces. Assim, um objeto pode combinar comportamento herdado de uma superclasse com contratos de interfaces, sem que as interfaces precisem pertencer à mesma hierarquia de classes.

Isso é uma das vantagens frequentemente associadas à implementação de múltiplas interfaces. Não significa que Java possua herança múltipla de classes.

## 🧠 O que memorizar

- Uma interface define um tipo de referência.
- Uma variável de interface pode referenciar um objeto de qualquer classe que implemente essa interface.
- O tipo da referência determina quais membros podem ser acessados diretamente em tempo de compilação.
- Uma interface pode ser utilizada como tipo de parâmetro, retorno e variável.
- Receber diretamente `Relatable` evita conversões explícitas de `Object`.
- Uma conversão de `Object` para uma interface pode falhar em tempo de execução se o objeto não implementar essa interface.
- Métodos que recebem a interface dependem do contrato, não da classe concreta.
- Uma classe pode estender uma superclasse e implementar várias interfaces.
- Implementar a mesma interface não garante, por si só, que duas classes tenham uma implementação de comparação semanticamente compatível.
- O exemplo oficial de `isEqual()` contém um erro: compara o primeiro objeto consigo mesmo.

## 💻 Exemplos de código

Os exemplos abaixo são didáticos e pressupõem a interface `Relatable` da lição anterior.

### Exemplo 1 — Referência do tipo interface

**Arquivo: Relatable.java**

```java
public interface Relatable {
    int isLargerThan(Relatable other);
}
```

**Arquivo: RectanglePlus.java**

```java
public class RectanglePlus implements Relatable {
    private final int width;
    private final int height;

    public RectanglePlus(int width, int height) {
        this.width = width;
        this.height = height;
    }

    private int area() {
        return width * height;
    }

    @Override
    public int isLargerThan(Relatable other) {
        if (!(other instanceof RectanglePlus)) {
            throw new IllegalArgumentException(
                "A comparação exige outro RectanglePlus."
            );
        }

        RectanglePlus rectangle = (RectanglePlus) other;
        return Integer.compare(area(), rectangle.area());
    }
}
```

**Arquivo: Main.java**

```java
public class Main {
    public static void main(String[] args) {
        Relatable first = new RectanglePlus(10, 5);
        Relatable second = new RectanglePlus(4, 4);

        System.out.println(first.isLargerThan(second));
    }
}
```

A variável `first` é declarada como `Relatable`, mas referencia um objeto `RectanglePlus`. A chamada é possível porque `isLargerThan()` faz parte da interface.

### Exemplo 2 — Métodos que recebem a interface

**Trecho para uma classe utilitária, considerando a interface e a implementação anteriores:**

```java
public class RelatableUtils {
    public static Relatable findLargest(
            Relatable first, Relatable second) {
        return first.isLargerThan(second) > 0
            ? first
            : second;
    }

    public static Relatable findSmallest(
            Relatable first, Relatable second) {
        return first.isLargerThan(second) < 0
            ? first
            : second;
    }

    public static boolean isEqual(
            Relatable first, Relatable second) {
        return first.isLargerThan(second) == 0;
    }
}
```

**Arquivo: Main.java — exemplo de utilização**

```java
public class Main {
    public static void main(String[] args) {
        Relatable a = new RectanglePlus(10, 5);
        Relatable b = new RectanglePlus(4, 4);

        Relatable largest = RelatableUtils.findLargest(a, b);
        Relatable smallest = RelatableUtils.findSmallest(a, b);
        boolean equal = RelatableUtils.isEqual(a, b);

        System.out.println(largest);
        System.out.println(smallest);
        System.out.println(equal);
    }
}
```

O exemplo pressupõe que `RectanglePlus` e `RelatableUtils` estejam nos arquivos indicados e no mesmo pacote. Cada classe pública deve ficar em seu próprio arquivo. Para exibir informações úteis em vez da representação padrão do objeto, seria necessário implementar `toString()` em `RectanglePlus`.

## 🔎 Explicação

### Por que declarar uma variável como Relatable?

Porque o código passa a depender do contrato, não de uma implementação específica. Se outra classe implementar corretamente `Relatable`, poderá ser utilizada pelo mesmo método sem que ele precise conhecer o nome dessa classe.

### O que muda ao receber Object ou Relatable?

Com `Object`, o método aceita qualquer referência, mas precisa verificar ou converter o objeto antes de utilizar operações específicas. A conversão pode falhar em tempo de execução.

Com `Relatable`, o compilador exige que o argumento seja compatível com a interface. O método pode chamar diretamente `isLargerThan()`, tornando a intenção mais explícita e eliminando a conversão de `Object`.

### A interface garante que qualquer par de classes possa ser comparado?

Não necessariamente. A interface garante que cada classe forneça o método, mas a implementação pode impor restrições adicionais. No exemplo de `RectanglePlus`, a comparação converte o parâmetro para `RectanglePlus`; portanto, a implementação só aceita com segurança outro objeto dessa classe.

Para comparar classes diferentes de forma consistente, o contrato e suas implementações precisam definir uma semântica comum para a comparação.

### Como isso se relaciona com herança?

Uma classe pode herdar de uma superclasse e implementar uma ou mais interfaces. A superclasse fornece comportamento por herança de classe; as interfaces estabelecem contratos adicionais. A combinação permite que objetos de hierarquias distintas sejam tratados por um tipo de interface compartilhado.

## ⚠️ Pontos de atenção

- Uma variável do tipo interface não pode acessar diretamente métodos exclusivos da classe concreta, mesmo que o objeto real possua esses métodos.
- A atribuição a uma variável de interface só é válida se o objeto for compatível com o tipo da interface.
- Fazer cast de `Object` para `Relatable` sem verificar a compatibilidade pode causar `ClassCastException`.
- Receber `Relatable` diretamente é preferível quando o método realmente exige esse contrato.
- A interface não garante que as implementações sejam semanticamente compatíveis entre si.
- A implementação de `RectanglePlus` apresentada na lição anterior converte `Relatable` para `RectanglePlus`; por isso, não deve ser interpretada como uma comparação genérica entre quaisquer classes.
- A página oficial informa que os objetos comparados devem ser da mesma classe no exemplo de `Relatable`.
- O exemplo oficial de `isEqual()` possui erro lógico: `object1.isLargerThan(object1)` sempre compara o objeto consigo mesmo. O correto, para comparar os argumentos recebidos, é `object1.isLargerThan(object2)`.
- O texto traduzido contém uma referência inconsistente a `Iterable`; o contexto trata da interface `Relatable`.
- Os exemplos desta documentação pressupõem os tipos apresentados na lição anterior; não devem ser tratados como um único arquivo Java.

## 📝 Resumo

Uma interface é um tipo de referência. Por isso, pode ser utilizada para declarar variáveis, receber parâmetros e definir retornos de métodos. Quando o código depende de uma interface como `Relatable`, ele pode trabalhar com objetos de diferentes classes que implementem o contrato, sem depender diretamente de suas classes concretas.

Usar a interface diretamente como tipo de parâmetro também evita casts desnecessários. Entretanto, a interface não garante que implementações distintas sejam semanticamente compatíveis: essa responsabilidade depende do contrato e do comportamento definido por cada classe.

## 🏋️ Prática

As atividades abaixo são complementos didáticos, não exercícios reproduzidos da página oficial.

1. Declare uma variável do tipo `Relatable` e atribua a ela um objeto `RectanglePlus`. Explique por que a atribuição é permitida.
2. Tente chamar um método exclusivo de `RectanglePlus` por meio da referência `Relatable`. Explique o resultado de compilação.
3. Implemente `findLargest()` recebendo dois parâmetros do tipo `Relatable`, sem utilizar casts.
4. Implemente `findSmallest()` e `isEqual()`. Teste os três métodos com objetos de áreas diferentes e iguais.
5. Crie uma segunda classe que implemente `Relatable`. Defina o que significa “maior” para ela.
6. Analise se a implementação atual de `RectanglePlus` consegue comparar objetos da segunda classe. Explique o motivo.
7. Reescreva uma função que recebe `Object` para receber diretamente `Relatable`. Compare as duas assinaturas e justifique qual expressa melhor o contrato exigido.
8. Explique a diferença entre herdar de uma classe e implementar uma interface.

## 🔄 Revisão

Responda sem consultar a documentação:

1. Por que uma interface é considerada um tipo de referência?
2. Que tipo de objeto pode ser atribuído a uma variável `Relatable`?
3. O que determina quais métodos podem ser chamados por meio de uma referência de interface?
4. Qual é a diferença entre receber `Object` e receber `Relatable` como parâmetro?
5. Qual exceção pode ocorrer ao converter um objeto incompatível para `Relatable`?
6. Como uma interface permite que classes de hierarquias diferentes sejam tratadas por um método comum?
7. Implementar a mesma interface garante que duas classes possam ser comparadas entre si? Por quê?
8. Qual erro lógico existe no exemplo oficial de `isEqual()`?
9. Qual é a diferença entre herança de classe e implementação de interface?

## ✅ Checklist

- [ ]  Entendo que uma interface define um tipo de referência.
- [ ]  Sei atribuir a uma variável de interface um objeto de uma classe que a implementa.
- [ ]  Sei explicar por que a referência limita os membros acessíveis em tempo de compilação.
- [ ]  Consigo utilizar uma interface como parâmetro e tipo de retorno.
- [ ]  Sei diferenciar receber `Object` de receber diretamente a interface.
- [ ]  Entendo o risco de converter um objeto incompatível.
- [ ]  Consigo escrever métodos genéricos em relação à interface, sem depender da classe concreta.
- [ ]  Sei explicar por que implementações diferentes ainda podem impor restrições de comparação.
- [ ]  Sei diferenciar herança de classe e implementação de interface.
- [ ]  Identifiquei e corrigi o erro lógico do exemplo oficial de `isEqual()`.

**Fonte oficial:** Using an Interface as a Type — Dev.java

**Caminho:** Learn Java → Getting to Know the Language → Object Oriented Programming → Interfaces → Using an Interface as a Type.

**Última atualização informada pela fonte:** 14 de setembro de 2021.

**Observação:** os exemplos de `RelatableUtils` e de uso com `RectanglePlus` são complementos didáticos. A correção do método `isEqual()` foi destacada porque o exemplo publicado compara o primeiro argumento consigo mesmo. O texto traduzido também contém uma ocorrência inconsistente de `Iterable`, corrigida conceitualmente para `Relatable`.

**Validação:** revisão estrutural e conceitual dos exemplos realizada. Não foi executada compilação nem testes.