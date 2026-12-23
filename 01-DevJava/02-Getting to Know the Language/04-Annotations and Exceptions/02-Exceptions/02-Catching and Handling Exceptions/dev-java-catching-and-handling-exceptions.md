# Catching and Handling Exceptions

## 🎯 Objetivo

Aprender a construir mecanismos de tratamento de exceptions em Java usando `try`, `catch` e `finally`; compreender multi-catch; controlar o fechamento de recursos com try-with-resources; interpretar suppressed exceptions; e analisar como o fluxo de execução se comporta quando uma exception ocorre ou quando o bloco termina normalmente.

## 📚 Conceitos

### 1. Contexto: onde as exceptions podem ocorrer

A lição utiliza a classe didática `ListOfNumbers`, que mantém uma lista com os números de 0 a 9 e possui um método `writeList()` para gravar os valores em um arquivo.

O exemplo original contém duas operações relevantes:

- `new FileWriter("OutFile.txt")` pode lançar `IOException`, uma checked exception.
- `list.get(i)` pode lançar `IndexOutOfBoundsException`, uma unchecked exception.

Por isso, o compilador exige que a possível `IOException` seja capturada ou declarada. Ele não exige o mesmo para `IndexOutOfBoundsException`.

O primeiro exemplo da fonte é explicitamente apresentado como código que ainda não compila. Ele é uma demonstração progressiva, não uma implementação completa.

### 2. O bloco try

O bloco `try` envolve instruções que podem lançar exceptions.

Estrutura:

```java
try {
    // Código que pode lançar uma exception.
} catch (ExceptionType exception) {
    // Tratamento.
}
```

É possível colocar cada operação arriscada em seu próprio `try`, com handlers específicos, ou agrupar várias operações em um único `try` e fornecer múltiplos `catch`.

A escolha depende de como as falhas devem ser tratadas e de quais operações pertencem à mesma unidade lógica.

### 3. Os blocos catch

Um ou mais blocos `catch` podem ser associados diretamente a um bloco `try`. Não pode haver código entre o fechamento do `try` e o primeiro `catch`.

Cada `catch` declara o tipo de exception que consegue tratar. O tipo precisa herdar de `Throwable`.

O runtime seleciona o primeiro handler compatível, considerando a ordem dos blocos. A compatibilidade ocorre quando o objeto lançado pode ser atribuído ao tipo declarado no parâmetro do `catch`.

#### 3.1 Ordem dos catch

Quando há relação de herança entre os tipos, o tipo mais específico deve aparecer antes do tipo mais geral.

Exemplo incorreto:

```java
try {
    // Operação de I/O.
} catch (IOException e) {
    // Trata IOException e subclasses.
} catch (FileNotFoundException e) {
    // Erro: nunca será alcançado.
}
```

`FileNotFoundException` é subclasse de `IOException`. Portanto, o primeiro `catch` já captura também qualquer `FileNotFoundException`. O segundo bloco se torna inalcançável e o compilador rejeita o código.

A ordem correta seria capturar primeiro `FileNotFoundException` e depois `IOException), caso seja necessário tratamento diferente.

#### 3.2 O que um catch pode fazer

Um handler pode:

- registrar ou apresentar uma mensagem;
- recuperar a aplicação de uma falha;
- solicitar uma nova decisão ou entrada ao usuário;
- propagar a falha para uma camada superior;
- encadear exceptions, preservando uma causa.

Capturar uma exception não significa necessariamente que o problema foi resolvido. O tratamento precisa fazer sentido para a operação e para a camada responsável.

#### 3.3 Variáveis sem nome em catch

A fonte observa que, a partir do JDK 22, é possível usar uma variável sem nome quando o parâmetro da exception não será utilizado:

```java
try {
    // Operação.
} catch (Exception _) {
    System.out.println("Ocorreu uma falha.");
}
```

O identificador `_` indica que o parâmetro não será referenciado no bloco. Esse recurso é útil apenas quando não precisamos consultar a exception.

### 4. Multi-catch

Desde Java SE 7, um único `catch` pode tratar mais de um tipo de exception. Os tipos são separados pelo operador `|`.

```java
try {
    // Operação que pode falhar de formas diferentes.
} catch (IOException | SQLException e) {
    System.err.println(e.getMessage());
}
```

Multi-catch é adequado quando diferentes tipos de exception exigem o mesmo tratamento. Isso reduz duplicação.

A variável do parâmetro de multi-catch é implicitamente final: não pode receber outro valor dentro do bloco.

Os tipos listados precisam ser disjuntos: nenhum deles pode ser subclasse ou superclasse de outro tipo listado.

Exemplo inválido:

```java
try {
    // Operação de I/O.
} catch (FileNotFoundException | IOException e) {
    // Não compila: FileNotFoundException é subclasse de IOException.
}
```

### 5. O bloco finally

O bloco `finally` é executado quando o fluxo deixa o `try` ou os blocos `catch`, independentemente de uma exception ter sido lançada ou não.

É tradicionalmente utilizado para limpeza: fechar arquivos, liberar recursos e executar operações necessárias antes de sair do método.

```java
try {
    // Operação.
} catch (IOException e) {
    System.err.println(e.getMessage());
} finally {
    // Limpeza.
}
```

A fonte destaca três possíveis saídas do exemplo `writeList()`:

1. A criação do `FileWriter` falha com `IOException`.
2. O acesso `list.get(i)` falha com `IndexOutOfBoundsException`.
3. Todas as operações terminam normalmente.

O `finally` permite executar a rotina de limpeza em todos esses caminhos.

**Limite importante:** se a JVM terminar enquanto o `try` ou o `catch` estiver em execução, o `finally` pode não ser executado. Portanto, “sempre executa” descreve o fluxo normal de saída da construção, não uma garantia contra encerramento abrupto da JVM ou do processo.

### 6. Exceptions lançadas dentro de finally

Um risco ocorre quando uma exception é lançada no `try` e outra exception é lançada durante a execução do `finally`.

Nesse caso, a exception lançada pelo `finally` pode substituir a exception que estava sendo propagada pelo `try`. A primeira exception deixa de ser a exception principal propagada pelo método.

A fonte demonstra isso com duas `RuntimeException`:

- `Exception from try`: lançada no `try`.
- `Exception from finally`: lançada no `finally`.

A exception capturada pelo código chamador é a segunda. A primeira não aparece como causa nem como suppressed exception nesse exemplo.

Esse comportamento é uma razão importante para preferir try-with-resources ao fechar recursos que podem lançar exceptions.

### 7. Try-with-resources

O try-with-resources foi introduzido no Java SE 7. É uma construção de `try` que declara recursos que precisam ser fechados ao final da operação.

Um recurso pode ser utilizado nessa construção se implementar `AutoCloseable`. A interface `Closeable` estende `AutoCloseable`, portanto seus implementadores também podem ser utilizados.

`AutoCloseable` define o método `close()`. A implementação concreta determina como o recurso é liberado.

Estrutura:

```java
try (Resource resource = createResource()) {
    // Utilização do recurso.
}
```

O recurso é fechado automaticamente quando o bloco termina, tanto em saída normal quanto em saída abrupta por exception.

#### 7.1 Recursos declarados no try

Os recursos declarados dentro dos parênteses do try-with-resources são finalizados implicitamente pelo compilador. Também é possível utilizar uma variável já existente, desde que ela seja final ou effectively final, tenha sido inicializada antes do `try` e implemente `AutoCloseable`.

Exemplo de leitura de arquivo:

```java
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

class FileReaderService {

    static String readFirstLineFromFile(Path path) throws IOException {
        try (BufferedReader reader = Files.newBufferedReader(path)) {
            return reader.readLine();
        }
    }
}
```

O `BufferedReader` é fechado automaticamente, inclusive quando `readLine()` lança uma `IOException` ou quando o método retorna.

#### 7.2 Comparação com finally

Antes do Java SE 7, era comum fechar o recurso manualmente em um `finally`:

```java
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

class FileReaderService {

    static String readFirstLineFromFile(Path path) throws IOException {
        BufferedReader reader = Files.newBufferedReader(path);
        try {
            return reader.readLine();
        } finally {
            reader.close();
        }
    }
}
```

Essa abordagem fecha o recurso, mas pode perder uma exception: se `readLine()` lançar uma exception e `close()` lançar outra, a exception do `finally` pode substituir a exception original.

O try-with-resources resolve esse conflito de forma mais segura por meio de suppressed exceptions.

### 8. Suppressed exceptions

Quando uma exception ocorre no corpo do try-with-resources e outra ocorre durante o fechamento do recurso, a exception do corpo permanece como a principal.

A exception lançada durante o fechamento é associada à principal como uma **suppressed exception**.

As exceptions suprimidas podem ser consultadas por:

```java
Throwable[] suppressed = exception.getSuppressed();
```

Isso preserva as duas informações: a falha que ocorreu durante a operação e a falha ocorrida ao fechar o recurso.

A fonte demonstra esse comportamento com uma classe `ThrowingResource` que implementa `AutoCloseable` e lança uma `RuntimeException` em `close()`. O corpo do `try` também lança uma exception. A exception do corpo é propagada e a exception do fechamento aparece em `getSuppressed()`.

### 9. Vários recursos no mesmo try-with-resources

É possível declarar vários recursos, separando as declarações por ponto e vírgula.

```java
try (
    ResourceA first = createFirst();
    ResourceB second = createSecond()
) {
    // Utiliza os dois recursos.
}
```

Os recursos são fechados na ordem inversa à criação:

1. O último recurso declarado é fechado primeiro.
2. O primeiro recurso declarado é fechado por último.

Essa ordem inversa é importante quando um recurso depende de outro para funcionar corretamente.

O try-with-resources também pode ter blocos `catch` e `finally`. Nessa construção, os recursos declarados são fechados antes da execução dos blocos `catch` ou `finally` associados.

### 10. AutoCloseable e Closeable

- `AutoCloseable` é a interface geral para recursos que podem ser fechados.
- `Closeable` estende `AutoCloseable` e é voltada a recursos de I/O.
- O método `close()` de `Closeable` declara `IOException`.
- O método `close()` de `AutoCloseable` declara `Exception`.

Uma implementação concreta pode sobrescrever `close()` para lançar uma exception mais específica, como `IOException`, ou nenhuma exception verificada.

### 11. Análise integrada: ListOfNumbers

No exemplo completo da fonte, o método `writeList()` combina `try`, dois `catch` e `finally`.

- O primeiro `catch` trata `IndexOutOfBoundsException`.
- O segundo `catch` trata `IOException`.
- O `finally` verifica se o `PrintWriter` foi criado e, se existir, fecha o recurso.

**Cenário 1 — IOException ao abrir o arquivo**

O runtime interrompe o `try`, procura um handler e encontra o `catch (IOException e)`. Depois do handler, executa o `finally`. Como o writer não foi criado, a mensagem informa que ele não estava aberto.

**Cenário 2 — execução normal**

Todas as instruções do `try` terminam. O fluxo segue para o `finally`, que fecha o writer. Depois disso, a execução continua após a construção.

A fonte também apresenta exercícios de prática com acesso inválido a arrays, parsing de números, divisão por zero, multi-catch e finally.

## 🧠 O que memorizar

- `try` delimita o código que pode lançar exceptions.
- `catch` define o handler e o tipo de exception que ele pode tratar.
- O primeiro `catch` compatível é selecionado.
- Tipos mais específicos devem aparecer antes de tipos mais gerais.
- Multi-catch utiliza `|` e só aceita tipos disjuntos.
- O parâmetro de multi-catch é implicitamente final.
- `finally` executa na saída normal da construção, com ou sem exception, mas pode não executar se a JVM for encerrada abruptamente.
- Uma exception lançada no `finally` pode substituir a exception que vinha do `try`.
- Try-with-resources fecha automaticamente recursos que implementam `AutoCloseable`.
- `Closeable` estende `AutoCloseable`.
- Recursos são fechados na ordem inversa à declaração.
- Try-with-resources preserva a exception principal e registra falhas de fechamento como suppressed exceptions.
- `Throwable.getSuppressed()` recupera as exceptions suprimidas.
- Os blocos `catch` e `finally` de um try-with-resources são executados depois da tentativa de fechar os recursos.

## 💻 Exemplos de código

Os exemplos abaixo são trechos independentes, organizados para estudo. Quando houver classe `public`, ela deve ficar em um arquivo com o mesmo nome. Os exemplos foram adaptados para utilizar `System.out.println`, evitando depender da API `IO.println` usada em trechos da página original. Não foram compilados nem executados nesta documentação.

### Exemplo 1 — try e catch

```java
class TryCatchExample {

    public static void main(String[] args) {
        int[] numbers = {1, 2, 3};

        try {
            System.out.println(numbers[1]);
            System.out.println(numbers[5]);
            System.out.println("Esta linha não será executada.");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Índice inválido: " + e.getMessage());
        }

        System.out.println("O programa continua após o catch.");
    }
}
```

### Exemplo 2 — catch específico antes do geral

```java
try {
    // Operação que pode lançar FileNotFoundException.
} catch (FileNotFoundException e) {
    System.err.println("Arquivo não encontrado.");
} catch (IOException e) {
    System.err.println("Falha de I/O.");
}
```

Trecho ilustrativo. Pressupõe que os tipos sejam importados de `java.io` quando necessário.

### Exemplo 3 — multi-catch

```java
try {
    int number = Integer.parseInt("abc");
    System.out.println(number);
} catch (NumberFormatException | ArithmeticException e) {
    System.err.println("Falha na operação: " + e.getMessage());
}
```

### Exemplo 4 — finally

```java
try {
    System.out.println("Dentro do try.");
    int result = 10 / 0;
} catch (ArithmeticException e) {
    System.out.println("Divisão inválida.");
} finally {
    System.out.println("Finally executado.");
}
```

### Exemplo 5 — try-with-resources

```java
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

class ReadFileExample {

    public static void main(String[] args) {
        Path path = Path.of("entrada.txt");

        try (BufferedReader reader = Files.newBufferedReader(path)) {
            System.out.println(reader.readLine());
        } catch (IOException e) {
            System.err.println("Não foi possível ler o arquivo: " + e.getMessage());
        }
    }
}
```

### Exemplo 6 — consultando suppressed exceptions

```java
class ThrowingResource implements AutoCloseable {

    @Override
    public void close() {
        throw new RuntimeException("Falha ao fechar o recurso.");
    }
}

class SuppressedExample {

    public static void main(String[] args) {
        try (ThrowingResource resource = new ThrowingResource()) {
            throw new RuntimeException("Falha durante a operação.");
        } catch (RuntimeException e) {
            System.out.println("Principal: " + e.getMessage());

            for (Throwable suppressed : e.getSuppressed()) {
                System.out.println("Suprimida: " + suppressed.getMessage());
            }
        }
    }
}
```

Nesse caso, a exception lançada no corpo do `try` é a principal. A exception lançada por `close()` é recuperada por `getSuppressed()`.

## 🔎 Explicação

### Qual é a diferença entre try e catch?

`try` delimita as instruções que podem falhar. `catch` define o que será executado quando uma exception compatível for lançada dentro do `try`.

### Por que a ordem dos catch importa?

Porque o runtime seleciona o primeiro handler compatível. Se um tipo geral vier antes de um tipo específico, ele poderá capturar também as subclasses, tornando os handlers posteriores inalcançáveis.

### Quando devo usar multi-catch?

Quando tipos diferentes de exception precisam receber exatamente o mesmo tratamento. Se cada tipo exigir uma recuperação diferente, blocos `catch` separados podem expressar melhor a intenção.

### finally é executado mesmo quando não ocorre exception?

Sim. Ele é executado quando o fluxo deixa normalmente a construção `try`/ `catch`. A ressalva é o encerramento abrupto da JVM ou do processo, situação em que sua execução não é garantida.

### Por que lançar uma exception no finally é perigoso?

Porque ela pode substituir a exception que já estava sendo propagada. Isso pode ocultar a causa original do problema.

### O que o try-with-resources resolve?

Automatiza o fechamento de recursos e preserva a exception principal quando também ocorre uma falha durante o fechamento. A falha secundária fica registrada como suppressed exception.

### Qual é a diferença entre AutoCloseable e Closeable?

`AutoCloseable` é a abstração geral. `Closeable` é uma especialização para recursos de I/O e declara `IOException` em seu método `close()`.

### Por que os recursos são fechados em ordem inversa?

Porque recursos criados posteriormente podem depender dos anteriores. Fechar primeiro o recurso mais interno ajuda a preservar a ordem correta de liberação de dependências.

## ⚠️ Pontos de atenção

- Não coloque um `catch` de supertipo antes de um `catch` de subtipo. O código pode deixar de compilar por handler inalcançável.
- Multi-catch não aceita tipos relacionados por herança. `IOException | FileNotFoundException` é inválido.
- O parâmetro de multi-catch não pode ser reatribuído.
- `finally` não deve ser entendido como garantia absoluta contra encerramento abrupto da JVM.
- Evite lançar uma nova exception dentro de `finally` durante a limpeza: ela pode ocultar a falha original.
- Prefira try-with-resources para recursos que implementam `AutoCloseable`, em vez de reproduzir manualmente o fechamento em `finally`.
- O fechamento automático não significa que o recurso nunca possa falhar ao fechar. Essa falha pode ser registrada como suppressed exception.
- Consulte `getSuppressed()` quando precisar diagnosticar falhas secundárias durante a liberação de recursos.
- A ordem de fechamento de múltiplos recursos é inversa à ordem em que foram declarados.
- `catch (Exception e)` é amplo. Capturar indiscriminadamente pode esconder erros que deveriam ser propagados ou corrigidos.
- A fonte utiliza `IO.println` em exemplos modernos; os exemplos desta documentação usam `System.out.println` para manter compatibilidade mais ampla.
- A página original apresenta exemplos progressivos e alguns trechos isolados. Imports e contexto de classe foram adicionados nos exemplos didáticos quando necessários.
- Os exemplos desta documentação não foram compilados nem executados.

## 📝 Resumo

O tratamento de exceptions em Java é construído principalmente com `try`, `catch` e `finally`. O `try` envolve o código que pode falhar; os `catch` tratam tipos específicos, respeitando a ordem de herança; e o `finally` executa a limpeza quando o fluxo deixa a construção.

Multi-catch permite tratar vários tipos disjuntos com um único handler. Para recursos que implementam `AutoCloseable`, try-with-resources automatiza o fechamento e preserva falhas secundárias como suppressed exceptions. Os recursos são fechados na ordem inversa da declaração. Em geral, essa construção é preferível ao fechamento manual em `finally`.

## 🏋️ Prática

Resolva sem copiar os exemplos:

1. Crie um programa com um array de três elementos. Acesse um índice válido e depois um índice inválido. Explique quais linhas são executadas.
2. Crie dois blocos `catch`: um para `FileNotFoundException` e outro para `IOException`. Explique por que essa ordem é necessária.
3. Escreva um exemplo que não compila por colocar `IOException` antes de `FileNotFoundException`. Identifique a relação de herança que causa o problema.
4. Construa um multi-catch para tratar `NumberFormatException` e `ArithmeticException` com a mesma mensagem.
5. Tente montar um multi-catch com `IOException` e `FileNotFoundException`. Explique por que o compilador rejeita a combinação.
6. Crie um programa em que o `finally` seja executado tanto quando ocorre uma exception quanto quando não ocorre.
7. Faça um método que lance uma exception no `try` e outra no `finally`. Identifique qual chega ao chamador e explique o que aconteceu com a primeira.
8. Crie um recurso próprio que implemente `AutoCloseable` e registre quando `close()` for chamado.
9. Utilize try-with-resources para abrir e ler um arquivo. Faça o tratamento adequado de `IOException`.
10. Declare dois recursos em um único try-with-resources e registre a ordem em que são fechados.
11. Crie um recurso cujo `close()` lance uma exception e provoque outra exception no corpo do `try`. Consulte `getSuppressed()` e identifique a exception principal e a suprimida.
12. Explique por que try-with-resources é mais seguro do que fechar o recurso manualmente em `finally`.

## 🔄 Revisão

1. Qual é a finalidade do bloco `try`?
2. O que um bloco `catch` declara?
3. Como o runtime escolhe um handler?
4. Por que os tipos mais específicos devem vir antes dos mais gerais?
5. O que é multi-catch e qual operador o separa?
6. Por que os tipos de um multi-catch precisam ser disjuntos?
7. O parâmetro de multi-catch pode ser reatribuído?
8. Qual é a finalidade do bloco `finally`?
9. Em qual situação o `finally` pode não executar?
10. O que ocorre se uma exception for lançada no `finally` enquanto outra já está sendo propagada?
11. O que é try-with-resources?
12. Qual interface um recurso precisa implementar para ser utilizado nessa construção?
13. Qual é a relação entre `AutoCloseable` e `Closeable`?
14. Em qual ordem vários recursos são fechados?
15. O que é uma suppressed exception?
16. Como recuperar as exceptions suprimidas?
17. Em que momento os blocos `catch` e `finally` de um try-with-resources são executados?
18. Por que try-with-resources é preferível ao fechamento manual em `finally`?

## ✅ Checklist

- [ ]  Sei delimitar código com `try`.
- [ ]  Sei associar um ou mais handlers `catch`.
- [ ]  Entendo como o runtime seleciona o primeiro handler compatível.
- [ ]  Sei ordenar handlers específicos antes dos gerais.
- [ ]  Entendo e consigo utilizar multi-catch.
- [ ]  Sei por que os tipos de multi-catch precisam ser disjuntos.
- [ ]  Sei explicar a finalidade e os limites de `finally`.
- [ ]  Entendo o risco de lançar exceptions durante a limpeza em `finally`.
- [ ]  Sei explicar o funcionamento de try-with-resources.
- [ ]  Sei identificar recursos que implementam `AutoCloseable`.
- [ ]  Entendo a relação entre `AutoCloseable` e `Closeable`.
- [ ]  Sei explicar a ordem inversa de fechamento dos recursos.
- [ ]  Sei identificar e consultar suppressed exceptions.
- [ ]  Consigo escolher entre `finally` e try-with-resources de forma fundamentada.
- [ ]  Consigo implementar e explicar um exemplo de tratamento de exceptions sem copiar a solução.

**Fonte oficial:** Catching and Handling Exceptions — Dev.java

**Caminho:** Learn Java → Getting to Know the Language → Annotations and Exceptions → Exceptions → Catching and Handling Exceptions.

**Lição anterior:** What Is an Exception?

**Próxima lição:** Throwing Exceptions

**Última atualização informada pela fonte:** 14 de setembro de 2021.

**Observação editorial:** conteúdo organizado a partir do material fornecido. A estrutura didática, os exemplos adaptados, as explicações, as atividades e as perguntas de revisão são complementos para estudo e não foram apresentados como transcrição literal da fonte.

**Validação:** revisão conceitual e documental. Não houve compilação nem execução dos exemplos.