# Throwing Exceptions

## 🎯 Objetivo

Compreender quando um método deve capturar uma exception e quando deve propagá-la para uma camada superior; declarar exceptions com **throws**; lançar objetos com **throw**; reconhecer a hierarquia de **Throwable**; encadear exceptions; consultar stack traces; e decidir quando criar classes próprias de exception.

## 📚 Conceitos

### 1. Especificando as exceptions lançadas por um método

Nem todo método deve tratar internamente todas as exceptions que podem ocorrer. Quando o método não tem contexto suficiente para decidir como reagir, pode ser mais adequado permitir que uma camada superior da pilha de chamadas faça o tratamento.

A lição retoma o método **writeList()** da classe didática **ListOfNumbers**. A abertura de um arquivo por **FileWriter** pode lançar **IOException**, enquanto o acesso **list.get(i)** pode lançar **IndexOutOfBoundsException**.

Para informar que um método pode propagar exceptions, utiliza-se a cláusula **throws** na declaração:

```java
public void writeList() throws IOException, IndexOutOfBoundsException {
    // Implementação do método.
}
```

A cláusula fica depois da lista de parâmetros e antes do corpo do método. Os tipos são separados por vírgulas.

**IndexOutOfBoundsException** é unchecked; portanto, não precisa ser declarada. O exemplo pode ser simplificado:

```java
public void writeList() throws IOException {
    // Implementação do método.
}
```

**Regra central:** checked exceptions precisam ser capturadas ou declaradas. Unchecked exceptions não exigem declaração na cláusula **throws**.

### 2. Como lançar exceptions

Uma exception é lançada por meio da instrução **throw**. Ela recebe um único argumento: um objeto cujo tipo herda de **Throwable**.

```java
throw someThrowableObject;
```

O objeto pode ser uma instância de uma classe de exception da plataforma Java ou de uma classe própria.

#### Exemplo: método pop()

A fonte apresenta um método **pop()** de uma estrutura de pilha. Ele verifica se a pilha está vazia; se estiver, cria e lança uma **EmptyStackException**.

```java
public Object pop() {
    Object obj;

    if (size == 0) {
        throw new EmptyStackException();
    }

    obj = objectAt(size - 1);
    setObjectAt(size - 1, null);
    size--;
    return obj;
}
```

**EmptyStackException** pertence a **java.util** e é unchecked. Por isso, a declaração do método não precisa conter **throws EmptyStackException**.

### 3. Hierarquia de Throwable

Todo objeto que pode ser lançado precisa herdar de **java.lang.Throwable**. A classe possui dois descendentes diretos importantes:

- **Error**
- **Exception**

Essa hierarquia permite distinguir problemas de natureza diferente.

#### 3.1 Error

**Error** representa falhas graves relacionadas à JVM ou ao ambiente de execução, como falhas de ligação dinâmica e outras falhas severas.

Programas comuns normalmente não capturam nem lançam objetos **Error**, pois em geral não são problemas dos quais a aplicação consiga se recuperar de maneira apropriada.

#### 3.2 Exception

A maioria das aplicações lança e captura objetos derivados de **Exception**. Essa classe representa problemas que podem ocorrer durante a execução, mas que não correspondem necessariamente a uma falha grave do sistema.

A plataforma fornece várias subclasses. A fonte cita:

- **IllegalAccessException**: sinaliza que determinado acesso a um método não pôde ser realizado.
- **NegativeArraySizeException**: indica uma tentativa de criar um array com tamanho negativo.

Uma subclasse importante é **RuntimeException**, reservada a exceptions que indicam uso incorreto de uma API. Um exemplo é **NullPointerException**, que pode ocorrer quando o código tenta acessar um membro por meio de uma referência null.

A lição seguinte da fonte aborda a controvérsia sobre exceptions não verificadas.

### 4. Exceptions encadeadas (Chained Exceptions)

Uma aplicação pode capturar uma exception e lançar outra em resposta a ela. Nesse caso, a primeira exception é a causa da segunda.

O encadeamento preserva a relação entre o problema original e a exception de nível superior. Isso é útil quando uma camada precisa traduzir uma falha técnica para um tipo de erro mais adequado à sua própria abstração, sem perder a causa original.

A classe **Throwable** oferece os seguintes métodos e construtores relacionados:

| Recurso | Finalidade |
| --- | --- |
| **getCause()** | Retorna a exception que causou a exception atual. |
| **initCause(Throwable)** | Define a causa da exception atual. |
| **Throwable(String, Throwable)** | Constrói uma exception com mensagem e causa. |
| **Throwable(Throwable)** | Constrói uma exception cuja causa é outra exception. |

Exemplo apresentado pela fonte:

```java
try {
    // Operação que pode lançar IOException.
} catch (IOException e) {
    throw new SampleException("Other IOException", e);
}
```

O segundo argumento do construtor associa a **IOException** original à nova **SampleException**. Assim, a exception original continua acessível como causa.

### 5. Acessando informações de Stack Trace

Um stack trace registra o histórico de execução da thread no momento em que a exception ocorreu. Ele apresenta classes e métodos envolvidos na sequência de chamadas.

É uma ferramenta importante para depuração, pois ajuda a localizar o caminho que levou ao erro.

#### 5.1 Obtendo elementos do stack trace

O método **getStackTrace()** retorna um array de **StackTraceElement**. Cada elemento contém informações como nome do arquivo, número da linha e método.

Exemplo baseado na fonte:

```java
catch (Exception cause) {
    StackTraceElement[] elements = cause.getStackTrace();

    Arrays.stream(elements)
          .forEach(element ->
              System.err.printf(
                  "%s:%d>> %s()%n",
                  element.getFileName(),
                  element.getLineNumber(),
                  element.getMethodName()
              )
          );
}
```

O exemplo percorre os elementos e envia para **System.err** o arquivo, a linha e o método associados a cada entrada.

### 6. Logging de stack traces

A fonte apresenta duas abordagens para registrar informações de stack trace.

#### 6.1 Logging com System.err

**System.err** permite escrever mensagens no fluxo de erro padrão. É uma alternativa direta para apresentar informações de diagnóstico, como no exemplo anterior.

#### 6.2 Logging com a API java.util.logging

Em aplicações nas quais o fluxo **System.err** não é adequado, a fonte apresenta a API **java.util.logging** para enviar informações a um arquivo por meio de um **Logger** e de um **FileHandler**.

O exemplo utiliza um **Supplier** para construir a mensagem somente quando o nível de logging permitir que ela seja registrada. Isso evita construir antecipadamente uma string potencialmente custosa quando o logger descartar a mensagem.

Exemplo didático, com a referência à exception corrigida para o parâmetro **e** do bloco **catch**:

```java
catch (IOException e) {
    Handler handler = new FileHandler("log/OutFile.log");
    Logger logger = Logger.getLogger("package.name");
    logger.addHandler(handler);

    StackTraceElement[] elements = e.getStackTrace();

    Arrays.stream(elements)
          .forEach(element ->
              logger.log(
                  Level.WARNING,
                  () -> new MessageFormat("{0}:{1}>> {2}()%n")
                      .format(new Object[] {
                          element.getFileName(),
                          element.getLineNumber(),
                          element.getMethodName()
                      })
              )
          );
}
```

**Observação editorial:** no trecho fornecido pela fonte, o bloco declara **IOException e**, mas depois tenta acessar **cause.getStackTrace()**. Como **cause** não foi declarado nesse trecho, a referência foi ajustada para **e**. A organização de imports, criação de diretórios e ciclo de vida do handler dependem do contexto completo da aplicação e não são demonstrados integralmente nesse fragmento.

### 7. Criando classes próprias de Exception

A plataforma Java já oferece muitas classes de exception. Uma classe própria deve ser considerada quando os tipos existentes não representam adequadamente o problema ou quando os usuários precisam distinguir as falhas específicas de uma biblioteca ou pacote.

A fonte propõe estas perguntas para orientar a decisão:

1. É necessário um tipo de exception que não esteja representado pelas classes existentes?
2. Seria útil permitir que usuários diferenciem essas exceptions das lançadas por outros fornecedores?
3. O código gera mais de uma exception relacionada?
4. Se forem utilizadas exceptions de terceiros, os usuários terão acesso a elas? O pacote precisa ser independente e autocontido?

Se nenhuma dessas necessidades existir, provavelmente uma exception já disponível será suficiente.

#### 7.1 Exemplo: LinkedListException

A fonte considera uma classe de lista encadeada com operações como:

- **objectAt(int n)**: retorna o objeto na posição indicada; lança uma exception quando o índice está fora dos limites.
- **firstObject()**: retorna o primeiro objeto; lança uma exception quando a lista está vazia.
- **indexOf(Object o)**: procura um objeto e retorna sua posição; lança uma exception quando o objeto não está na lista.

Como essas falhas pertencem ao domínio da própria lista encadeada, pode ser útil criar uma família de exceptions que permita capturá-las por meio de um único handler.

#### 7.2 Escolhendo uma superclasse

A fonte analisa as subclasses existentes de **Exception** e conclui que elas podem ser especializadas demais ou não ter relação com **LinkedListException**. Nesse cenário, **Exception** é uma superclasse adequada.

A escolha da superclasse define a categoria da exception e influencia se ela será checked ou unchecked:

- Herança direta ou indireta de **Exception**, sem passar por **RuntimeException**, cria uma checked exception.
- Herança de **RuntimeException** cria uma unchecked exception.

A fonte recomenda acrescentar o sufixo **Exception** aos nomes das classes que herdam de **Exception**, para melhorar a legibilidade.

## 🧠 O que memorizar

- **throws** declara exceptions que um método pode propagar.
- A cláusula **throws** aparece depois dos parâmetros e antes do corpo do método.
- Checked exceptions precisam ser capturadas ou declaradas.
- Unchecked exceptions não precisam ser declaradas.
- **throw** lança um objeto que herda de **Throwable**.
- **Throwable** possui dois descendentes diretos principais: **Error** e **Exception**.
- **Error** representa falhas graves; **Exception** representa problemas que aplicações normalmente podem tratar.
- **RuntimeException** é a base de exceptions não verificadas relacionadas, entre outros casos, ao uso incorreto de APIs.
- Exceptions encadeadas preservam a causa original por meio de **getCause()**, **initCause()** ou construtores apropriados.
- **getStackTrace()** retorna elementos que descrevem o histórico de chamadas.
- **StackTraceElement** fornece informações como arquivo, linha e método.
- Classes próprias de exception são úteis quando os tipos existentes não representam adequadamente o domínio do problema.

## 💻 Exemplos de código

Os exemplos são trechos independentes para estudo. Trechos sem uma classe completa ou com comentários representando partes omitidas não compilam isoladamente. Quando uma classe for declarada como **public**, ela deverá ficar em um arquivo com o mesmo nome. Os exemplos não foram compilados nem executados nesta documentação.

### Exemplo 1 — Declarando uma checked exception com throws

```java
import java.io.IOException;

class FileService {

    static void save() throws IOException {
        // A implementação pode lançar IOException.
    }
}
```

### Exemplo 2 — Lançando uma exception com throw

```java
import java.util.EmptyStackException;

class SimpleStack {

    private int size;

    Object pop() {
        if (size == 0) {
            throw new EmptyStackException();
        }

        return new Object();
    }
}
```

Exemplo simplificado para demonstrar a instrução **throw**. A estrutura de armazenamento da pilha foi omitida.

### Exemplo 3 — Capturando e encadeando uma exception

```java
import java.io.IOException;

class SampleException extends Exception {

    SampleException(String message, Throwable cause) {
        super(message, cause);
    }
}

class Service {

    void execute() throws SampleException {
        try {
            throw new IOException("Falha original.");
        } catch (IOException e) {
            throw new SampleException("Falha ao executar o serviço.", e);
        }
    }
}
```

### Exemplo 4 — Consultando a causa

```java
try {
    // Chamada que pode propagar uma exception encadeada.
} catch (SampleException e) {
    Throwable cause = e.getCause();

    if (cause != null) {
        System.err.println("Causa original: " + cause.getMessage());
    }
}
```

Trecho ilustrativo. Pressupõe que **SampleException** esteja disponível no contexto.

### Exemplo 5 — Consultando o stack trace

```java
try {
    // Operação que pode falhar.
} catch (Exception e) {
    for (StackTraceElement element : e.getStackTrace()) {
        System.err.printf(
            "%s:%d — %s()%n",
            element.getFileName(),
            element.getLineNumber(),
            element.getMethodName()
        );
    }
}
```

### Exemplo 6 — Criando uma exception própria

```java
class LinkedListException extends Exception {

    LinkedListException(String message) {
        super(message);
    }
}
```

A classe herda de **Exception**; portanto, é uma checked exception. O chamador deverá capturá-la ou declará-la.

## 🔎 Explicação

### Qual é a diferença entre throw e throws?

**throw** é uma instrução executada dentro do método para lançar um objeto. **throws** faz parte da declaração do método e informa quais exceptions ele pode propagar.

### Por que declarar uma exception em vez de capturá-la?

Porque o método atual pode não ter informações suficientes para decidir como tratar a falha. A camada superior pode conhecer melhor o contexto e escolher uma resposta apropriada.

### Por que uma unchecked exception não precisa aparecer em throws?

Porque o compilador não exige que exceptions derivadas de **RuntimeException** sejam capturadas ou declaradas. A declaração pode ser escrita, mas não é obrigatória.

### O que pode ser lançado com throw?

Somente um objeto cujo tipo herde de **Throwable**. Não é possível lançar diretamente uma **String**, por exemplo.

### Qual é a diferença entre Error e Exception?

Ambas derivam de **Throwable**, mas representam categorias diferentes. **Error** indica falhas graves do ambiente de execução; **Exception** é a categoria utilizada pela maioria das aplicações para representar problemas tratáveis.

### Qual é a vantagem de encadear exceptions?

O encadeamento permite apresentar uma exception adequada à camada atual sem perder a informação sobre a falha original. A causa pode ser consultada posteriormente.

### Para que serve um stack trace?

Ele mostra a sequência de chamadas que levou ao ponto em que a exception ocorreu. Isso ajuda a localizar a origem e o caminho de execução do problema.

### Quando criar uma exception própria?

Quando a aplicação ou biblioteca precisa representar uma condição específica que não é bem descrita pelas classes existentes, ou quando os usuários precisam distinguir um conjunto de falhas pertencentes àquele domínio.

## ⚠️ Pontos de atenção

- Não confunda **throw** com **throws**: um lança o objeto; o outro declara exceptions que podem ser propagadas.
- Declarar uma exception em **throws** não significa que o método necessariamente a lançará em toda execução.
- Uma checked exception precisa ser capturada ou declarada para que o código compile.
- Uma unchecked exception pode ser declarada, mas isso não é obrigatório.
- O argumento de **throw** deve ser um objeto derivado de **Throwable**.
- Não trate **Error** como se fosse uma exception comum da lógica de negócio.
- Ao encapsular uma exception, preserve a causa original. Criar uma nova exception sem associar a causa pode dificultar o diagnóstico.
- O stack trace descreve a execução da thread; não é apenas uma mensagem de erro.
- No exemplo de logging da fonte, a variável usada para obter o stack trace não corresponde ao nome do parâmetro do **catch**. A documentação ajustou essa referência de **cause** para **e**.
- Criar classes próprias sem uma necessidade concreta aumenta a quantidade de tipos e a complexidade da API.
- Os exemplos desta documentação não foram compilados nem executados.

## 📝 Resumo

Um método pode tratar uma exception localmente ou declarar que ela pode ser propagada usando **throws**. Quando o código precisa lançar uma exception, utiliza a instrução **throw**, cujo argumento deve ser um objeto derivado de **Throwable**.

A hierarquia principal de **Throwable** divide-se em **Error** e **Exception**. A maioria das aplicações trabalha com exceptions; as derivadas de **RuntimeException** são unchecked, enquanto as demais subclasses de **Exception** são checked.

Exceptions encadeadas preservam a causa original de uma falha. Stack traces registram o histórico de chamadas e auxiliam a depuração. Classes próprias de exception devem ser criadas quando representam um problema específico do domínio ou oferecem uma distinção útil aos usuários de um pacote.

## 🏋️ Prática

Resolva sem copiar os exemplos da documentação:

1. Escreva um método que declare **throws IOException**. Explique o que essa declaração informa ao chamador.
2. Modifique o método anterior para capturar a exception internamente. Compare as duas responsabilidades.
3. Crie um método que lance **IllegalArgumentException** quando receber um valor inválido. Justifique por que a declaração **throws** não é obrigatória.
4. Implemente uma estrutura simples de pilha e faça o método de remoção lançar **EmptyStackException** quando estiver vazia.
5. Explique por que uma **String** não pode ser usada diretamente como argumento de **throw**.
6. Desenhe a hierarquia simplificada **Throwable → Error / Exception** e posicione **RuntimeException** nela.
7. Crie uma checked exception própria com construtor que receba mensagem e causa.
8. Capture uma **IOException** e lance sua exception própria preservando a causa. Depois, consulte **getCause()**.
9. Percorra o resultado de **getStackTrace()** e imprima arquivo, linha e método.
10. Analise as operações de uma lista encadeada e proponha quais falhas justificariam uma família de exceptions próprias.

## 🔄 Revisão

1. Em qual situação é melhor propagar uma exception em vez de capturá-la?
2. Onde a cláusula **throws** deve aparecer na declaração de um método?
3. Qual é a diferença entre declarar uma checked exception e uma unchecked exception?
4. Qual é a finalidade da instrução **throw**?
5. Que tipo de objeto pode ser lançado?
6. Quais são os dois descendentes diretos de **Throwable**?
7. Qual é a finalidade geral de **Error**?
8. O que caracteriza a classe **Exception**?
9. O que é uma chained exception?
10. Qual é a função de **getCause()**?
11. Para que serve **initCause()**?
12. O que um stack trace registra?
13. Que informações podem ser obtidas de um **StackTraceElement**?
14. Quando a API **java.util.logging** pode ser útil?
15. Quais perguntas ajudam a decidir se uma classe própria de exception é necessária?
16. Por que **Exception** é uma superclasse adequada para o exemplo **LinkedListException**?

## ✅ Checklist

- [ ]  Sei explicar quando um método deve capturar ou propagar uma exception.
- [ ]  Sei declarar exceptions usando **throws**.
- [ ]  Diferencio checked exceptions de unchecked exceptions.
- [ ]  Sei lançar um objeto de exception usando **throw**.
- [ ]  Entendo que o objeto lançado precisa herdar de **Throwable**.
- [ ]  Sei explicar a divisão entre **Error** e **Exception**.
- [ ]  Reconheço o papel de **RuntimeException**.
- [ ]  Sei explicar o propósito de exceptions encadeadas.
- [ ]  Consigo preservar e consultar a causa original com **getCause()**.
- [ ]  Sei consultar elementos de um stack trace.
- [ ]  Entendo as informações disponíveis em **StackTraceElement**.
- [ ]  Conheço as abordagens de logging apresentadas na lição.
- [ ]  Sei avaliar quando uma classe própria de exception é justificável.
- [ ]  Consigo implementar e explicar um exemplo de **throw** e **throws** sem copiar a solução.

**Fonte oficial:** Throwing Exceptions — Dev.java

**Caminho:** Learn Java → Getting to Know the Language → Annotations and Exceptions → Exceptions → Throwing Exceptions.

**Lição anterior:** Catching and Handling Exceptions

**Próxima lição:** Unchecked Exceptions — The Controversy.

**Última atualização informada pela fonte:** 14 de setembro de 2021.

**Observação editorial:** conteúdo organizado a partir do material fornecido. A estrutura didática, os exemplos complementares e as perguntas de prática e revisão são recursos de estudo; não devem ser interpretados como transcrição literal da fonte. Foi corrigida a referência inconsistente à variável do stack trace no exemplo de logging.

**Validação:** revisão documental e conceitual do material fornecido. Não houve compilação nem execução dos exemplos.