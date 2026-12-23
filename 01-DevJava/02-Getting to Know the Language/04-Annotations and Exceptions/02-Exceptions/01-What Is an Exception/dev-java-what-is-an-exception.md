# What Is an Exception?

## 🎯 Objetivo

Compreender o que é uma exceção em Java, como o mecanismo de exceções interrompe o fluxo normal de execução, como a JVM procura um tratador na pilha de chamadas e quais categorias de exceções existem. Diferenciar exceções verificadas (*checked*) de exceções não verificadas (*unchecked*) e compreender o requisito *Catch or Specify*.

## 📚 Conceitos

### 1. O que é uma exceção?

A palavra *exception* é uma abreviação de *exceptional event* (evento excepcional).

Uma exceção é um evento que ocorre durante a execução de um programa e interrompe o fluxo normal das instruções.

Quando um método encontra uma condição de erro, ele pode criar um objeto de exceção e entregá-lo ao sistema de execução. Esse objeto contém informações sobre o tipo do problema e o estado do programa no momento em que ocorreu.

O processo de criar o objeto e entregá-lo ao sistema de execução é chamado de **lançar uma exceção** (*throwing an exception*).

### 2. Como o sistema procura um tratador

Depois que uma exceção é lançada, o sistema de execução procura um bloco de código capaz de tratá-la. Esse bloco é chamado de **exception handler** (tratador de exceção).

A busca utiliza a **pilha de chamadas** (*call stack*), que representa a sequência de métodos que levou à execução do método onde ocorreu o problema.

O processo ocorre assim:

1. A busca começa no método em que a exceção foi lançada.
2. O sistema verifica se esse método possui um tratador compatível com o tipo da exceção.
3. Se não encontrar, a busca continua pelos métodos anteriores na pilha, na ordem inversa à das chamadas.
4. Quando encontra um tratador compatível, entrega a exceção a ele. Dizemos que o tratador **captura** (*catches*) a exceção.
5. Se nenhum tratador for encontrado após a busca pela pilha, a thread em que ocorreu o problema termina.

Se a thread encerrada for a thread principal, o programa também termina.

Representação da pilha de chamadas

Representação da pilha de chamadas

*Fonte: Dev.java — Call stack.*

Busca por um tratador de exceção

Busca por um tratador de exceção

*Fonte: Dev.java — Searching the call stack for the exception handler.*

### 3. O requisito Catch or Specify

O Java estabelece o requisito **Catch or Specify** para determinadas exceções verificadas.

Isso significa que um trecho de código que pode lançar uma exceção verificada deve cumprir uma destas condições:

- **Catch:** estar dentro de uma instrução `try` que forneça um tratador compatível.
- **Specify:** declarar, na assinatura do método, uma cláusula `throws` que informe a exceção que poderá ser lançada.

Se o código não cumprir esse requisito, ele não compilará.

Nem todas as exceções estão sujeitas a essa exigência. Para entender a diferença, é necessário conhecer as três categorias apresentadas pela documentação.

### 4. As três categorias de exceções

#### 4.1. Checked exceptions — exceções verificadas

São condições excepcionais que uma aplicação bem escrita deve antecipar e das quais normalmente deve tentar se recuperar.

Exemplo da documentação: uma aplicação solicita ao usuário o nome de um arquivo e tenta abri-lo com `FileReader`. Se o arquivo não existir, o construtor pode lançar `FileNotFoundException`.

Uma aplicação pode capturar essa exceção e informar ao usuário que o arquivo não foi encontrado, permitindo que ele forneça outro nome.

Exceções verificadas estão sujeitas ao requisito *Catch or Specify*.

Em termos da hierarquia Java, são exceções derivadas de `Exception`, exceto `RuntimeException` e suas subclasses.

#### 4.2. Errors — erros

Representam condições excepcionais geralmente externas à aplicação, que normalmente não podem ser antecipadas ou recuperadas pelo próprio programa.

Exemplo da documentação: um arquivo foi aberto com sucesso, mas uma falha de hardware ou do sistema impede sua leitura. A operação pode lançar `IOError`.

Um programa pode optar por capturar um erro para informar o usuário, mas em determinadas situações pode ser mais adequado registrar a pilha de execução e encerrar.

Os tipos derivados de `Error` não estão sujeitos ao requisito *Catch or Specify*.

#### 4.3. Runtime exceptions — exceções de tempo de execução

Representam condições excepcionais normalmente internas à aplicação. Frequentemente indicam defeitos de programação, como erros de lógica ou uso incorreto de uma API.

Exemplo da documentação: se um erro de lógica fizer com que `null` seja enviado ao construtor de `FileReader`, poderá ocorrer uma `NullPointerException`.

Embora seja possível capturar essa exceção, em geral a solução adequada é corrigir o defeito que permitiu o valor inválido.

As exceções derivadas de `RuntimeException` não estão sujeitas ao requisito *Catch or Specify*.

#### 4.4. Checked e unchecked

`Error` e `RuntimeException`, incluindo suas subclasses, são coletivamente chamadas de **unchecked exceptions** (exceções não verificadas).

| Categoria | Hierarquia | Catch or Specify? |
| --- | --- | --- |
| Checked exception | Subclasses de `Exception`, exceto `RuntimeException` e suas subclasses | Sim |
| Runtime exception | `RuntimeException` e subclasses | Não |
| Error | `Error` e subclasses | Não |

A classificação não significa que erros e exceções de tempo de execução nunca possam ser capturados. Significa que o compilador não exige que sejam capturados ou declarados com `throws`.

### 5. Evitar o requisito com unchecked exceptions

Alguns programadores consideram o requisito *Catch or Specify* uma limitação e substituem exceções verificadas por exceções não verificadas.

A documentação não recomenda essa prática como regra geral. A escolha entre checked e unchecked deve considerar a natureza da condição excepcional e se a aplicação pode razoavelmente antecipá-la e se recuperar.

A discussão detalhada sobre quando utilizar exceções não verificadas está na lição oficial Unchecked Exceptions — The Controversy.

## 🧠 O que memorizar

- Exceção é um evento que interrompe o fluxo normal de execução.
- Uma exceção é representada por um objeto que contém informações sobre o problema.
- Lançar uma exceção é entregar esse objeto ao sistema de execução.
- Um *exception handler* é o bloco capaz de tratar uma exceção compatível.
- A JVM procura o tratador na pilha de chamadas, começando pelo método onde a exceção ocorreu e seguindo para os métodos chamadores.
- Se nenhum tratador for encontrado, a thread afetada termina.
- *Catch or Specify* exige capturar ou declarar as exceções verificadas.
- Checked exceptions são subclasses de `Exception`, exceto `RuntimeException` e suas subclasses.
- `RuntimeException` e `Error`, com suas subclasses, são unchecked exceptions.
- Unchecked não significa impossível de capturar; significa que o compilador não exige captura ou declaração.
- Exceções de tempo de execução frequentemente indicam defeitos que devem ser corrigidos na origem.

## 💻 Exemplos de código

Os exemplos desta seção são complementos didáticos para ilustrar os conceitos da página. Não são transcrições de exemplos de código da fonte oficial. Cada bloco é um trecho independente, salvo indicação contrária.

### Exemplo 1 — Catch: capturar uma checked exception

**Arquivo: Main.java**

```java
import java.io.FileReader;
import java.io.FileNotFoundException;

public class Main {
    public static void main(String[] args) {
        try {
            FileReader reader = new FileReader("dados.txt");
            System.out.println("Arquivo aberto.");
        } catch (FileNotFoundException exception) {
            System.out.println("Arquivo não encontrado.");
        }
    }
}
```

O bloco `try` contém a operação que pode lançar `FileNotFoundException`. O bloco `catch` fornece um tratador para esse tipo de exceção.

### Exemplo 2 — Specify: declarar uma checked exception

**Arquivo: FileService.java**

```java
import java.io.FileReader;
import java.io.FileNotFoundException;

public class FileService {
    public FileReader openFile(String fileName)
            throws FileNotFoundException {
        return new FileReader(fileName);
    }
}
```

O método declara que pode lançar `FileNotFoundException`. Assim, ele transfere para o código chamador a responsabilidade de capturar ou declarar essa exceção.

### Exemplo 3 — Uma unchecked exception

**Trecho independente:**

```java
String name = null;
System.out.println(name.length());
```

A chamada de `length()` por meio de uma referência `null` provoca `NullPointerException`, uma subclasse de `RuntimeException`. O compilador não exige que esse trecho capture ou declare a exceção.

### Exemplo 4 — Lançamento e propagação entre métodos

**Trecho independente:**

```java
import java.io.FileNotFoundException;

public class ExceptionFlow {
    static void openFile() throws FileNotFoundException {
        throw new FileNotFoundException("Arquivo ausente");
    }

    static void loadData() throws FileNotFoundException {
        openFile();
    }

    public static void main(String[] args) {
        try {
            loadData();
        } catch (FileNotFoundException exception) {
            System.out.println(exception.getMessage());
        }
    }
}
```

A exceção é lançada em `openFile()`. Como esse método não a captura, ela se propaga para `loadData()` e depois para `main()`, onde o bloco `catch` a captura.

## 🔎 Explicação

### Por que existe o mecanismo de exceções?

Ele separa o fluxo normal do programa do tratamento de condições excepcionais. Em vez de cada método precisar resolver diretamente todo erro que encontra, ele pode lançar uma exceção e permitir que um método apropriado na cadeia de chamadas decida como tratar a situação.

### O que é a pilha de chamadas?

É a sequência de chamadas de métodos ativa durante a execução. Quando uma exceção não é tratada no método atual, a busca sobe pela cadeia de chamadas. Esse processo permite que um método chamador trate um problema ocorrido em um método chamado por ele.

### Qual é a diferença entre lançar e capturar?

- **Lançar (`throw`):** sinalizar que ocorreu uma condição excepcional, entregando um objeto de exceção ao sistema de execução.
- **Capturar (`catch`):** fornecer um bloco que recebe e trata uma exceção compatível.

### Por que checked exceptions precisam ser capturadas ou declaradas?

Porque representam condições que o compilador exige que o código considere explicitamente. O programador deve tratar a condição naquele ponto ou informar aos chamadores que ela pode ser propagada.

### RuntimeException e Error não podem ser capturadas?

Podem. A diferença é que o compilador não exige que sejam capturadas ou declaradas. A decisão de capturá-las depende do contexto e da possibilidade de recuperação.

### Toda exceção indica um bug?

Não. Uma checked exception pode representar uma condição externa esperada, como um arquivo inexistente. Uma runtime exception frequentemente indica um erro de programação. Um Error normalmente representa uma condição mais grave, frequentemente fora do controle da aplicação.

## ⚠️ Pontos de atenção

- A fonte usa a expressão “três tipos de exceções” para apresentar checked exceptions, errors e runtime exceptions. Na hierarquia Java, `Error` e `Exception` são ramos distintos que derivam de `Throwable`.
- `FileNotFoundException` é uma checked exception; `NullPointerException` é uma unchecked exception.
- `IOError` deriva de `Error`, não de `Exception`.
- A cláusula `throws` declara possíveis exceções; ela não captura nem trata a exceção.
- Capturar uma exceção não significa necessariamente resolver a causa do problema. Em especial, capturar uma `NullPointerException` não substitui corrigir a lógica que produziu a referência nula.
- A busca pelo tratador ocorre na ordem inversa à sequência em que os métodos foram chamados.
- Se a exceção não for tratada, a thread afetada termina; se for a thread principal, o programa termina.
- O requisito *Catch or Specify* aplica-se às checked exceptions, não a `RuntimeException` ou `Error`.
- O fato de uma exceção ser unchecked não impede que um bloco `try/catch` a trate.
- Os exemplos desta página são trechos didáticos. Quando houver uma classe `public`, salve-a em arquivo próprio com o mesmo nome da classe.

## 📝 Resumo

Uma exceção é um evento que interrompe o fluxo normal de execução. Quando um método lança uma exceção, o sistema de execução procura um tratador compatível na pilha de chamadas. Se encontrar, entrega o objeto ao tratador; caso contrário, encerra a thread em que ocorreu o problema.

O Java distingue checked exceptions, errors e runtime exceptions. Checked exceptions devem ser capturadas ou declaradas com `throws`, conforme o requisito *Catch or Specify*. `Error` e `RuntimeException` são unchecked: podem ser capturadas, mas o compilador não exige isso. Compreender essa distinção é fundamental para decidir como comunicar, propagar e tratar falhas em uma aplicação.

## 🏋️ Prática

As atividades abaixo são complementos didáticos. Implemente e execute os exemplos no IntelliJ, sem copiar uma solução pronta.

1. Crie um método que tente abrir um arquivo com `FileReader`. Primeiro, trate `FileNotFoundException` dentro do método.
2. Altere o método para declarar `throws FileNotFoundException`. Faça o método chamador tratar a exceção.
3. Escreva uma cadeia de três métodos em que o método mais interno lança uma checked exception e o método mais externo a captura.
4. Provoque uma `NullPointerException` de forma controlada e explique por que o compilador não exige `try/catch`.
5. Classifique `FileNotFoundException`, `NullPointerException` e `IOError` como checked ou unchecked. Justifique pela hierarquia de classes.
6. Remova o tratador e a cláusula `throws` de um exemplo que lança uma checked exception. Observe e explique o erro de compilação.
7. Desenhe a sequência de chamadas de um programa com três métodos e indique a ordem em que a JVM procura um tratador.

## 🔄 Revisão

Responda sem consultar a documentação:

1. O que é uma exceção e em que momento ela ocorre?
2. O que significa lançar uma exceção?
3. O que é um *exception handler*?
4. Como a JVM utiliza a pilha de chamadas para encontrar um tratador?
5. O que acontece quando nenhum tratador compatível é encontrado?
6. Explique o requisito *Catch or Specify*.
7. Qual é a diferença entre checked exception e unchecked exception?
8. Por que `FileNotFoundException` é checked e `NullPointerException` é unchecked?
9. `Error` pode ser capturado? O compilador exige isso?
10. Qual é a diferença entre corrigir a causa de uma exceção e simplesmente capturá-la?

## ✅ Checklist

- [ ]  Sei explicar o que é uma exceção.
- [ ]  Entendo o que significa lançar uma exceção.
- [ ]  Sei diferenciar lançamento, propagação e captura.
- [ ]  Consigo explicar o papel da pilha de chamadas.
- [ ]  Sei descrever o que acontece quando nenhum tratador é encontrado.
- [ ]  Entendo o requisito *Catch or Specify*.
- [ ]  Sei quando uma checked exception deve ser capturada ou declarada.
- [ ]  Consigo diferenciar `Exception`, `RuntimeException` e `Error` na hierarquia.
- [ ]  Sei classificar `FileNotFoundException`, `NullPointerException` e `IOError`.
- [ ]  Entendo que unchecked exceptions também podem ser capturadas.
- [ ]  Consigo implementar e explicar exemplos de captura e propagação sem depender de solução pronta.

**Fonte oficial:** What Is an Exception? — Dev.java

**Caminho:** Learn Java → Getting to Know the Language → Annotations and Exceptions → Exceptions → What Is an Exception?

**Última atualização informada pela fonte:** 14 de setembro de 2021.

**Observação:** os exemplos de código são complementos didáticos elaborados para demonstrar *Catch*, *Specify*, exceções não verificadas e propagação entre métodos. As imagens da pilha de chamadas e da busca por tratador foram preservadas a partir dos endereços fornecidos pela fonte.

**Validação:** revisão estrutural e conceitual realizada com base no conteúdo fornecido. Não foi executada compilação nem testes.