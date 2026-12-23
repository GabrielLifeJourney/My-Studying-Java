# Unchecked Exceptions — The Controversy

## 🎯 Objetivo

Compreender por que Java diferencia checked e unchecked exceptions, qual é a responsabilidade de cada categoria e como escolher o tipo adequado ao projetar métodos e APIs. Identificar também as três vantagens centrais do uso de exceptions: separar o tratamento de erros do fluxo normal, propagar falhas pela pilha de chamadas e agrupar ou diferenciar erros pela hierarquia de classes.

## 📚 Conceitos

### 1. A controvérsia das unchecked exceptions

Java não exige que métodos capturem ou declarem exceptions não verificadas. Nessa categoria estão **RuntimeException** e suas subclasses, além de **Error** e suas subclasses.

Essa liberdade pode levar a dois atalhos inadequados:

1. Projetar código para lançar somente unchecked exceptions, mesmo quando o chamador poderia se recuperar de uma falha.
2. Fazer todas as exceptions próprias herdarem de **RuntimeException** apenas para evitar a obrigação de capturá-las ou declará-las.

Esses atalhos reduzem declarações exigidas pelo compilador, mas podem prejudicar quem utiliza as classes ou bibliotecas, pois escondem condições de falha das quais o chamador poderia precisar se recuperar.

### 2. Por que existem checked exceptions?

Uma exception que um método pode lançar faz parte de sua **interface pública de programação (API)**. Quem chama esse método precisa conhecer as checked exceptions que podem ser propagadas para decidir como reagir.

As exceptions verificadas fazem parte do contrato do método, assim como seus parâmetros e seu tipo de retorno. Por isso, o compilador exige que as checked exceptions não capturadas sejam declaradas em **throws** ou tratadas com **try/catch**.

### 3. Por que unchecked exceptions não precisam ser declaradas?

Unchecked exceptions normalmente representam problemas decorrentes de falhas de programação ou uso incorreto de uma API. A fonte apresenta exemplos como:

- **ArithmeticException**: situações aritméticas inválidas, como divisão por zero.
- **NullPointerException**: tentativa de acessar um objeto por meio de uma referência null.
- **IndexOutOfBoundsException**: tentativa de acessar uma posição fora dos limites de um array ou estrutura indexada.

Essas situações podem surgir em muitos pontos do programa. Exigir que cada método declare todas as unchecked exceptions possíveis tornaria as assinaturas extensas e reduziria a clareza do código.

O compilador, portanto, não exige que sejam capturadas ou declaradas. Isso não impede que um método as declare explicitamente quando houver uma razão documental.

A fonte também menciona como prática comum lançar uma **RuntimeException** quando o usuário chama um método incorretamente. O exemplo apresentado é a verificação de um argumento que chegou como null, podendo resultar em **NullPointerException**.

### 4. Diretriz para escolher entre checked e unchecked

A orientação central da fonte é:

| Situação | Categoria recomendada |
| --- | --- |
| O chamador pode razoavelmente se recuperar da falha | Checked exception |
| O chamador não tem como se recuperar da falha | Unchecked exception |

Essa diretriz relaciona a categoria da exception à possibilidade de recuperação do cliente da API.

**Não escolha RuntimeException apenas para evitar escrever throws ou try/catch.** A decisão deve representar a natureza da falha e a responsabilidade de quem chama o método.

### 5. Vantagem 1 — Separar o tratamento de erros do código normal

Exceptions permitem manter o fluxo principal de uma operação separado do código responsável por detectar, informar e tratar situações excepcionais.

A fonte utiliza como exemplo uma operação **readFile**, que precisa abrir um arquivo, determinar seu tamanho, alocar memória suficiente, ler o arquivo para a memória e fechá-lo.

Cada etapa pode falhar. Sem exceptions, o método pode acumular condições aninhadas, códigos de erro e ramificações para verificar cada resultado. Isso torna o fluxo principal difícil de acompanhar e aumenta a chance de erros, especialmente quando o método for modificado posteriormente.

Com **try/catch**, o fluxo principal fica separado dos tratamentos específicos. O bloco **try** contém a operação normal; os blocos **catch** tratam as falhas relevantes.

Exceptions não eliminam a necessidade de detectar, comunicar ou tratar erros. Elas organizam essas responsabilidades de forma mais clara.

### 6. Vantagem 2 — Propagar erros pela call stack

Uma exception pode subir pela pilha de chamadas até encontrar um método que saiba tratá-la.

A fonte apresenta esta sequência:

**method1 → method2 → method3 → readFile**

Imagine que somente **method1** tenha interesse em decidir o que fazer quando **readFile** falhar.

Com códigos de retorno tradicionais, **method3** e **method2** precisariam verificar o código de erro e devolvê-lo sucessivamente até **method1**, mesmo sem terem interesse em tratar a falha.

Com exceptions, o ambiente de execução procura um handler adequado retrocedendo pela call stack.

Entretanto, existe uma responsabilidade importante: se a exception for checked e não for capturada pelo método intermediário, esse método precisa declará-la em sua cláusula **throws**.

Assim, apenas os métodos que realmente precisam decidir como tratar a falha implementam o handler, enquanto os intermediários preservam o contrato de propagação.

### 7. Vantagem 3 — Agrupar e diferenciar tipos de erro

Como exceptions são objetos organizados em uma hierarquia de classes, é possível capturá-las por seu tipo específico ou por uma superclasse que represente um grupo de falhas.

A fonte utiliza as classes do pacote **java.io**:

- **IOException** representa de forma geral erros de entrada e saída.
- **FileNotFoundException** é um tipo mais específico de falha de I/O, indicando que o arquivo não foi encontrado.
- **EOFException** é outro exemplo de exception pertencente ao grupo de I/O.

#### 7.1 Captura específica

Um handler pode tratar somente um tipo de exception:

```java
catch (FileNotFoundException e) {
    // Tratamento específico para arquivo não encontrado.
}
```

#### 7.2 Captura por uma superclasse

Também é possível capturar um grupo de exceptions usando uma superclasse:

```java
catch (IOException e) {
    // Tratamento geral para falhas de entrada e saída.
}
```

Esse handler pode capturar **FileNotFoundException**, **EOFException** e outras subclasses de **IOException**.

O objeto recebido pelo handler permite consultar detalhes da falha. Por exemplo:

```java
catch (IOException e) {
    e.printStackTrace();
    e.printStackTrace(System.out);
}
```

A primeira chamada envia o stack trace para o fluxo de erro padrão; a segunda permite direcioná-lo para **System.out**.

#### 7.3 Captura genérica com Exception

Também é possível capturar uma grande variedade de exceptions:

```java
catch (Exception e) {
    // Tratamento genérico.
}
```

Como **Exception** está próxima do topo da hierarquia **Throwable**, esse handler pode capturar muitos tipos diferentes de falha.

Um handler genérico pode ser adequado em situações específicas, por exemplo, quando a intenção é apenas registrar uma mensagem e encerrar a aplicação. Porém, na maioria das situações, os handlers devem ser tão específicos quanto possível.

Um handler muito genérico pode capturar exceptions que o programador não previu e para as quais não existe uma estratégia de recuperação adequada. Isso pode esconder defeitos e tornar o código mais propenso a erros.

**Critério:** capture pelo tipo específico quando precisar de um tratamento específico; use uma superclasse quando realmente existir uma estratégia comum para todo o grupo.

### 8. Revisão integrada do mecanismo de exceptions

A fonte encerra a lição retomando os elementos fundamentais:

- **throw** lança um objeto de exception, que deve ser descendente de **Throwable**.
- Um método que propaga uma checked exception não capturada precisa declará-la em **throws**.
- **try** delimita o trecho de código em que uma exception pode ocorrer.
- **catch** define um handler para um tipo de exception.
- **finally** define código de finalização normalmente executado após o bloco **try**, sendo apropriado para limpeza e liberação de recursos.
- Uma instrução **try** precisa ter pelo menos um bloco **catch** ou um bloco **finally** e pode possuir vários blocos **catch**.
- A classe do objeto de exception identifica o tipo de falha; o objeto também pode carregar informações adicionais, como mensagem e causa.
- Exceptions encadeadas permitem que uma exception aponte para a causa que a originou, formando uma cadeia.

## 🧠 O que memorizar

- Checked exceptions representam condições das quais o chamador deve considerar a possibilidade de recuperação.
- Unchecked exceptions incluem **RuntimeException**, **Error** e suas subclasses.
- A categoria de uma exception influencia o contrato público de um método.
- Checked exceptions não capturadas precisam ser capturadas ou declaradas com **throws**.
- O compilador não exige captura ou declaração de unchecked exceptions.
- Não use **RuntimeException** apenas para evitar o requisito de captura ou declaração.
- Diretriz da fonte: se o cliente pode razoavelmente se recuperar, prefira checked; se não pode fazer nada para se recuperar, prefira unchecked.
- Exceptions separam o fluxo normal do tratamento de falhas.
- Exceptions podem propagar erros pela call stack até um handler interessado.
- Métodos intermediários ainda precisam declarar checked exceptions que não capturam.
- A hierarquia de classes permite capturar exceptions específicas ou grupos por meio de superclasses.
- Handlers excessivamente genéricos podem capturar falhas inesperadas.
- O tratamento deve ser específico o suficiente para permitir uma estratégia de recuperação coerente.

## 💻 Exemplos de código

Os exemplos abaixo são trechos independentes para estudo. Os blocos que contêm apenas um handler pressupõem que estejam inseridos em um método ou estrutura **try** apropriada. Quando uma classe for declarada como **public**, ela deverá ficar em um arquivo com o mesmo nome. Os exemplos não foram compilados nem executados nesta documentação.

### Exemplo 1 — Checked exception como parte do contrato

```java
import java.io.IOException;

class FileRepository {

    void load() throws IOException {
        // Operação de leitura que pode falhar.
    }
}

class Application {

    void start() {
        FileRepository repository = new FileRepository();

        try {
            repository.load();
        } catch (IOException e) {
            System.err.println("Não foi possível carregar os dados.");
        }
    }
}
```

O método **load()** declara a checked exception. O chamador decide como tratar a falha.

### Exemplo 2 — Unchecked exception para argumento inválido

```java
class AgeValidator {

    void validate(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("A idade não pode ser negativa.");
        }
    }
}
```

**IllegalArgumentException** é unchecked. O método não precisa declará-la em **throws**.

### Exemplo 3 — Propagação por métodos intermediários

```java
import java.io.IOException;

class FileService {

    void readFile() throws IOException {
        // Operação de leitura que pode lançar IOException.
    }

    void method3() throws IOException {
        readFile();
    }

    void method2() throws IOException {
        method3();
    }

    void method1() {
        try {
            method2();
        } catch (IOException e) {
            System.err.println("A operação de leitura falhou.");
        }
    }
}
```

Os métodos intermediários declaram a checked exception, mas deixam o tratamento para **method1()**, que possui contexto para decidir o que fazer.

### Exemplo 4 — Captura por tipo específico e por superclasse

```java
import java.io.FileNotFoundException;
import java.io.IOException;

class FileHandler {

    void handle(FileNotFoundException e) {
        System.err.println("Arquivo não encontrado.");
    }

    void handleGeneral(IOException e) {
        System.err.println("Falha de entrada ou saída.");
    }
}
```

Os métodos ilustram duas estratégias de tratamento. A escolha depende de o chamador precisar distinguir a falha específica ou aplicar uma ação comum ao grupo.

### Exemplo 5 — Handler genérico

```java
try {
    // Operação que pode lançar uma exception.
} catch (Exception e) {
    System.err.println("Ocorreu uma falha inesperada.");
    e.printStackTrace();
}
```

Esse handler captura muitas subclasses de **Exception**. Não deve ser usado indiscriminadamente como substituto de tratamentos específicos.

## 🔎 Explicação

### Por que checked exceptions fazem parte da API?

Porque o chamador precisa saber quais falhas verificadas podem ser propagadas para decidir se deve tentar novamente, pedir outra entrada, informar o usuário ou executar outra estratégia de recuperação.

### Por que Java não exige declarar todas as unchecked exceptions?

Porque elas podem surgir em muitos pontos do programa e geralmente indicam falhas de programação. Exigir que cada método liste todas elas deixaria as declarações extensas e menos claras.

### Uma unchecked exception nunca deve ser capturada?

Não. O compilador não exige sua captura, mas o programa pode capturá-la quando houver uma estratégia apropriada. A questão é se existe uma recuperação coerente, e não apenas se o compilador permite ignorá-la.

### Por que não transformar todas as exceptions próprias em RuntimeException?

Porque isso pode esconder do chamador condições das quais ele poderia se recuperar. A escolha deve representar o contrato e a natureza da falha, não uma preferência por evitar declarações.

### Como exceptions simplificam o fluxo do programa?

Elas permitem escrever a sequência principal da operação sem misturar cada etapa com verificações e códigos de erro. Os handlers ficam em blocos próprios, separados do fluxo normal.

### Como uma exception chega ao método que pode tratá-la?

O ambiente de execução percorre a call stack em sentido inverso ao das chamadas, procurando um handler compatível. Se uma checked exception atravessar métodos intermediários sem ser capturada, esses métodos precisam declará-la com **throws**.

### Qual é a diferença entre capturar IOException e FileNotFoundException?

**FileNotFoundException** permite tratar especificamente a ausência do arquivo. **IOException** permite tratar de forma comum várias falhas de entrada e saída, inclusive subclasses mais específicas.

### Por que evitar catch (Exception e) em todo lugar?

Porque ele pode capturar falhas inesperadas para as quais o handler não possui uma estratégia correta. Isso pode mascarar defeitos e misturar situações que deveriam receber tratamentos diferentes.

## ⚠️ Pontos de atenção

- A recomendação checked/unchecked apresentada pela fonte é uma diretriz baseada na possibilidade de recuperação do cliente da API.
- Não confunda unchecked com irrelevante: uma unchecked exception ainda representa uma falha que precisa ser compreendida e corrigida.
- O fato de o compilador não exigir a declaração de uma unchecked exception não significa que ela não faça parte do comportamento observável do método.
- Não transforme todas as exceptions próprias em subclasses de **RuntimeException** apenas para reduzir código.
- Uma checked exception declarada em **throws** continua sendo responsabilidade do chamador: ele deve capturá-la ou propagá-la.
- Métodos intermediários não precisam tratar a exception, mas precisam declarar checked exceptions não capturadas.
- Capturar uma superclasse também captura suas subclasses. A ordem dos handlers deve respeitar essa relação: handlers mais específicos devem vir antes dos mais genéricos.
- **catch (Exception e)** não captura objetos derivados diretamente de **Error**, pois **Error** e **Exception** são ramos diferentes de **Throwable**.
- Um handler genérico só é adequado quando existe uma política válida para tratar todas as falhas abrangidas.
- A fonte apresenta **NullPointerException** como exemplo de unchecked exception para argumento null. Em código real, escolha o tipo de exception de acordo com o contrato e a semântica da API.
- O bloco **finally** é destinado à finalização e limpeza; a execução pode ser impedida por encerramento abrupto da JVM ou do processo.
- Os exemplos desta documentação não foram compilados nem executados.

## 📝 Resumo

Java exige que checked exceptions não capturadas sejam declaradas ou tratadas porque elas fazem parte do contrato público do método e podem exigir uma ação do chamador. Unchecked exceptions, como as derivadas de **RuntimeException** e **Error**, não estão sujeitas ao requisito de captura ou declaração, pois geralmente representam falhas de programação ou condições das quais o cliente não consegue se recuperar.

A escolha entre checked e unchecked deve considerar a possibilidade de recuperação. Não se deve escolher unchecked apenas para evitar o trabalho exigido pelo compilador.

Exceptions também oferecem três vantagens: separam o tratamento de falhas do fluxo normal, propagam erros pela call stack até o método interessado e permitem agrupar ou diferenciar falhas por meio da hierarquia de classes. Para manter o código previsível, handlers devem ser específicos o suficiente para aplicar uma estratégia de tratamento adequada.

## 🏋️ Prática

Resolva sem copiar os exemplos da documentação:

1. Explique, com suas palavras, por que uma checked exception faz parte da API pública de um método.
2. Crie um método que possa lançar **IOException** e decida se ele deve capturar ou propagar a falha. Justifique a decisão.
3. Crie um método que receba um índice e lance **IndexOutOfBoundsException** quando o valor estiver fora do intervalo. Explique por que não é necessário declarar essa exception.
4. Apresente um cenário em que o chamador consegue se recuperar de uma falha e outro em que não consegue. Escolha a categoria de exception para cada cenário e justifique.
5. Implemente três métodos encadeados por chamadas. Faça o método mais interno lançar uma checked exception e permita que o método mais externo a trate.
6. Explique por que os métodos intermediários ainda precisam declarar a checked exception.
7. Considere **FileNotFoundException** e **IOException**. Explique o que cada tipo permite capturar.
8. Escreva handlers para uma exception específica e para sua superclasse. Explique a diferença de abrangência.
9. Explique um risco concreto de utilizar **catch (Exception e)** em toda operação.
10. Analise uma classe própria de exception que herda de **RuntimeException**. Quais informações do contrato do método podem deixar de ficar explícitas para quem o utiliza?

## 🔄 Revisão

1. Quais tipos de exceptions são unchecked?
2. Por que transformar todas as exceptions próprias em subclasses de **RuntimeException** é um atalho inadequado?
3. Por que checked exceptions fazem parte da API pública de um método?
4. Quais são exemplos de problemas representados por unchecked exceptions?
5. Por que o compilador não exige declarar unchecked exceptions em todos os métodos?
6. Qual é a diretriz da fonte para escolher entre checked e unchecked?
7. Exceptions eliminam a necessidade de detectar e tratar erros?
8. Como exceptions ajudam a separar o fluxo normal do tratamento de erros?
9. Como uma exception se propaga pela call stack?
10. O que os métodos intermediários precisam fazer com checked exceptions não capturadas?
11. Como a hierarquia de classes permite agrupar exceptions?
12. Qual é a diferença entre capturar **FileNotFoundException** e **IOException**?
13. Qual é o risco de utilizar um handler genérico para **Exception**?
14. Por que handlers específicos normalmente são preferíveis?
15. Quais são os papéis de **try**, **catch** e **finally**?

## ✅ Checklist

- [ ]  Sei explicar a diferença entre checked e unchecked exceptions.
- [ ]  Sei identificar **RuntimeException**, **Error** e suas subclasses como unchecked.
- [ ]  Entendo por que checked exceptions fazem parte do contrato público de um método.
- [ ]  Consigo justificar a escolha de uma categoria com base na possibilidade de recuperação.
- [ ]  Não utilizo **RuntimeException** apenas para evitar a cláusula **throws**.
- [ ]  Entendo como exceptions separam o fluxo normal do tratamento de falhas.
- [ ]  Sei explicar como uma exception percorre a call stack.
- [ ]  Sei por que métodos intermediários precisam declarar checked exceptions não capturadas.
- [ ]  Consigo diferenciar captura específica e captura por superclasse.
- [ ]  Entendo os riscos de handlers excessivamente genéricos.
- [ ]  Sei explicar as funções de **try**, **catch** e **finally**.
- [ ]  Consigo justificar minhas decisões de tratamento de exceptions com exemplos próprios.

**Fonte oficial:** Unchecked Exceptions — The Controversy — Dev.java

**Caminho:** Learn Java → Getting to Know the Language → Annotations and Exceptions → Exceptions → Unchecked Exceptions — The Controversy.

**Lição anterior:** Throwing Exceptions

**Última atualização informada pela fonte:** 14 de setembro de 2021.

**Observação editorial:** o material fornecido contém artefatos de tradução em alguns nomes de classes e palavras-chave. A documentação normaliza os termos técnicos para **Exception**, **RuntimeException**, **Error**, **throw**, **throws**, **try**, **catch** e **finally**, preservando o sentido do conteúdo original. Os exemplos complementares e as atividades são recursos didáticos, não transcrições literais da fonte.

**Validação:** revisão documental e conceitual do material fornecido. Não houve compilação nem execução dos exemplos.
