public class Aula002_DefiningMethods_notion {
    /*
        - **Aula 002 — Defining Methods**

    **🎯 Objetivo**

    Compreender como declarar métodos em Java, identificar os componentes de uma declaração, aplicar convenções de nomenclatura e reconhecer as regras de sobrecarga (*method overloading*).

    **📚 Conceitos**

    ### 1. Declaração de um método

    A fonte apresenta este exemplo de declaração:

    ```java
    public double calculateAnswer(double wingSpan, int numberOfEngines,
                                  double length, double grossTons) {
        // do the calculation here
    }
    ```

    Os elementos mínimos exigidos em uma declaração de método são:

    - Tipo de retorno.
    - Nome do método.
    - Parênteses `()`.
    - Corpo delimitado por chaves `{}`.

    De forma mais completa, a fonte organiza os componentes de uma declaração de método em seis partes:

    1. **Modificadores:** como `public`, `private` e outros.
    2. **Tipo de retorno:** tipo do valor que o método devolve ou `void`, quando não devolve valor.
    3. **Nome do método:** identificador que segue as regras de nomenclatura da linguagem.
    4. **Lista de parâmetros:** parâmetros de entrada, cada um precedido por seu tipo e separados por vírgulas. Sem parâmetros, são utilizados parênteses vazios.
    5. **Lista de exceções:** declara as exceções que poderão ser tratadas em uma parte posterior do estudo.
    6. **Corpo do método:** código entre chaves, incluindo possíveis declarações de variáveis locais.

    ### 2. Assinatura do método (*method signature*)

    A assinatura é formada pelo nome do método e pelos tipos de seus parâmetros.

    No exemplo da fonte, a assinatura é:

    ```java
    calculateAnswer(double, int, double, double)
    ```

    Observe que os nomes dos parâmetros e o tipo de retorno não fazem parte dessa assinatura.

    ### 3. Convenções para nomes de métodos

    Um nome de método pode ser qualquer identificador válido, mas as convenções recomendam:

    - Começar com um verbo em letras minúsculas.
    - Em nomes compostos, escrever a primeira letra das palavras seguintes em maiúscula.
    - Usar nomes que indiquem a ação ou finalidade do método.

    Exemplos apresentados pela fonte:

    ```java
    run
    runFast
    getBackground
    getFinalData
    compareTo
    setX
    isEmpty
    ```

    Normalmente, um método possui um nome único dentro de sua classe. A sobrecarga é uma situação em que métodos podem compartilhar o mesmo nome, desde que suas listas de parâmetros sejam diferentes.

    ### 4. Sobrecarga de métodos (*method overloading*)

    Java permite declarar métodos com o mesmo nome dentro de uma classe quando eles possuem listas de parâmetros diferentes.

    A fonte utiliza uma classe chamada `DataArtist`, que pode desenhar diferentes tipos de dados. Em vez de criar nomes separados, como `drawString()`, `drawInteger()` e `drawFloat()`, a classe pode declarar várias versões de `draw()`:

    ```java
    public class DataArtist {

        public void draw(String s) {
            // draw a string
        }

        public void draw(int i) {
            // draw an integer
        }

        public void draw(double f) {
            // draw a floating-point value
        }

        public void draw(int i, double f) {
            // draw an integer and a floating-point value
        }
    }
    ```

    Esses métodos são diferentes porque recebem parâmetros com tipos ou quantidades diferentes.

    ### 5. Limites da sobrecarga

    Não é permitido declarar dois métodos com o mesmo nome e a mesma quantidade e tipos de parâmetros. O compilador não conseguiria distingui-los pela assinatura.

    O tipo de retorno também não diferencia métodos sobrecarregados. Portanto, não é permitido declarar dois métodos com a mesma assinatura apenas alterando o tipo de retorno.

    A fonte recomenda utilizar sobrecarga com moderação, pois seu uso excessivo pode reduzir a legibilidade do código.

    **🧠 O que memorizar**

    - Uma declaração de método precisa de tipo de retorno, nome, parênteses e corpo.
    - A fonte apresenta seis componentes: modificadores, tipo de retorno, nome, parâmetros, lista de exceções e corpo.
    - `void` indica que o método não retorna um valor.
    - Parâmetros são declarados entre parênteses e possuem tipos.
    - A assinatura é composta pelo nome do método e pelos tipos dos parâmetros.
    - O tipo de retorno não faz parte da assinatura.
    - Nomes de métodos seguem a convenção de começar com um verbo em minúsculas.
    - Em nomes compostos, as palavras seguintes começam convencionalmente com letra maiúscula.
    - Sobrecarga permite métodos com o mesmo nome e listas de parâmetros diferentes.
    - A quantidade e os tipos dos parâmetros diferenciam as sobrecargas.
    - Não é possível diferenciar métodos apenas pelo tipo de retorno.
    - A sobrecarga deve ser utilizada com moderação para preservar a legibilidade.

    **💻 Exemplos de código**

    #### Exemplo original 1 — Declaração de método

    ```java
    public double calculateAnswer(double wingSpan, int numberOfEngines,
                                  double length, double grossTons) {
        // do the calculation here
    }
    ```

    A declaração mostra o modificador `public`, o tipo de retorno `double`, o nome `calculateAnswer`, quatro parâmetros tipados e o corpo do método.

    #### Exemplo original 2 — Sobrecarga com draw()

    ```java
    public class DataArtist {

        public void draw(String s) {
            // draw a string
        }

        public void draw(int i) {
            // draw an integer
        }

        public void draw(double f) {
            // draw a floating-point value
        }

        public void draw(int i, double f) {
            // draw an integer and a floating-point value
        }
    }
    ```

    As quatro declarações compartilham o nome `draw`, mas possuem listas de parâmetros diferentes.

    **🔎 Explicação**

    ### 1. Interpretando a declaração de método

    Considere:

    ```java
    public double calculateAnswer(double wingSpan, int numberOfEngines,
                                  double length, double grossTons) {
        // calculation
    }
    ```

    - `public`: modificador de acesso.
    - `double`: tipo de retorno.
    - `calculateAnswer`: nome do método.
    - `double wingSpan`, `int numberOfEngines`, `double length` e `double grossTons`: parâmetros.
    - `{}`: delimitam o corpo, onde fica a implementação.

    O método declara que retorna um valor do tipo `double`. O exemplo da fonte é estrutural; o comentário não contém uma implementação de cálculo.

    ### 2. Parâmetros e assinatura

    Na assinatura `calculateAnswer(double, int, double, double)`, importam o nome do método e a sequência de tipos dos parâmetros.

    Os nomes `wingSpan`, `numberOfEngines`, `length` e `grossTons` ajudam a compreender o código, mas não integram a assinatura. O tipo de retorno `double` também não integra a assinatura.

    ### 3. Como o compilador distingue sobrecargas

    Na classe `DataArtist`, o nome `draw` se repete, mas as listas de parâmetros não:

    - `draw(String)`: recebe uma string.
    - `draw(int)`: recebe um inteiro.
    - `draw(double)`: recebe um valor do tipo `double`.
    - `draw(int, double)`: recebe dois parâmetros, um `int` e um `double`.

    O compilador utiliza as informações dos parâmetros para distinguir as declarações e resolver as chamadas.

    ### 4. O que não constitui uma sobrecarga válida

    Duas declarações com o mesmo nome e a mesma lista de tipos de parâmetros não se tornam diferentes apenas porque uma retorna `int` e a outra retorna `double`.

    O tipo de retorno, isoladamente, não permite sobrecarregar um método.

    ### 5. Lei de Feynman

    Explique com suas próprias palavras, sem consultar as anotações:

    - Quais elementos são necessários para declarar um método?
    - Qual é a diferença entre tipo de retorno e parâmetro?
    - O que significa declarar um método como `void`?
    - Como se forma a assinatura de um método?
    - Por que os nomes dos parâmetros não fazem parte da assinatura?
    - Como a sobrecarga permite reutilizar o mesmo nome?
    - Por que mudar apenas o tipo de retorno não cria uma sobrecarga válida?
    - Por que sobrecarregar métodos em excesso pode prejudicar a leitura do código?

    **⚠️ Pontos de atenção**

    - Não confunda **parâmetro** (declarado na definição do método) com **argumento** (valor fornecido quando o método é chamado).
    - `void` é um tipo de retorno que indica ausência de valor retornado.
    - A assinatura não inclui o tipo de retorno nem os nomes dos parâmetros.
    - A ordem e os tipos dos parâmetros importam para distinguir as declarações.
    - Alterar somente os nomes dos parâmetros não cria uma sobrecarga.
    - Alterar somente o tipo de retorno não cria uma sobrecarga.
    - A fonte recomenda utilizar sobrecarga com moderação, considerando a legibilidade.

    **📝 Resumo**

    Métodos representam comportamentos definidos por declarações que contêm tipo de retorno, nome, parâmetros e corpo, além de componentes como modificadores e lista de exceções. A assinatura de um método é formada pelo seu nome e pelos tipos de seus parâmetros.

    Java permite sobrecarregar métodos: declarar métodos com o mesmo nome e listas de parâmetros diferentes. A quantidade e os tipos dos parâmetros permitem distingui-los; o tipo de retorno, isoladamente, não. Nomes claros e uso moderado de sobrecarga ajudam a manter o código legível.

    **🏋️ Prática**

    Implemente os exercícios no IntelliJ. Escreva o código sem copiar uma solução pronta e teste cada caso.

    ### Exercício 1 — Método com retorno

    Crie uma classe `Calculator` com um método chamado `sum` que receba dois parâmetros inteiros e retorne a soma deles.

    ### Exercício 2 — Método void

    Na mesma classe, crie um método chamado `showResult` que receba um inteiro e exiba o valor no console. Ele não deve retornar um valor.

    ### Exercício 3 — Identificação dos componentes

    Analise os métodos que você escreveu e identifique modificador, tipo de retorno, nome, parâmetros e corpo.

    ### Exercício 4 — Sobrecarga

    Crie três versões de um método chamado `multiply`:

    - Uma versão que receba dois valores `int`.
    - Uma versão que receba três valores `int`.
    - Uma versão que receba dois valores `double`.

    Teste as três chamadas e explique como o compilador distingue cada declaração.

    ### Exercício 5 — Tentativa inválida

    Em um arquivo separado, experimente declarar dois métodos com o mesmo nome e os mesmos tipos de parâmetros, mas tipos de retorno diferentes. Observe o erro do compilador e explique por que essa declaração não é permitida.

    ### Exercício 6 — Convenções de nomenclatura

    Crie três métodos com nomes claros, iniciados por verbos e seguindo a convenção camelCase. Explique por que escolheu cada nome.

    **🔄 Revisão**

    Responda sem consultar o material:

    1. Quais são os elementos mínimos de uma declaração de método?
    2. Quais são os seis componentes apresentados pela fonte?
    3. O que significa o tipo de retorno `void`?
    4. O que é um parâmetro?
    5. Como é formada a assinatura de um método?
    6. O tipo de retorno faz parte da assinatura?
    7. Qual é a convenção recomendada para nomes de métodos?
    8. O que é sobrecarga de métodos?
    9. Quais características dos parâmetros permitem diferenciar métodos sobrecarregados?
    10. É possível diferenciar dois métodos apenas pelo tipo de retorno?
    11. Por que alterar somente o nome de um parâmetro não cria uma sobrecarga?
    12. Por que a fonte recomenda utilizar sobrecarga com moderação?

    **✅ Checklist**

    - [ ]  Sei identificar os componentes de uma declaração de método.
    - [ ]  Diferencio tipo de retorno e parâmetros.
    - [ ]  Sei quando utilizar `void`.
    - [ ]  Consigo identificar a assinatura de um método.
    - [ ]  Entendo as convenções de nomenclatura.
    - [ ]  Consigo explicar o conceito de sobrecarga.
    - [ ]  Sei diferenciar sobrecargas pela quantidade e pelos tipos dos parâmetros.
    - [ ]  Entendo por que o tipo de retorno não diferencia sobrecargas.
    - [ ]  Implementei e testei os exercícios.
    - [ ]  Consigo explicar os conceitos com minhas próprias palavras.

    ---

    **Fonte oficial:** Oracle — Defining Methods

    **Caminho na documentação oficial:** Learn Java → Getting to Know the Language → Object Oriented Programming → Classes and Objects → Defining Methods.

    **Última atualização informada pela fonte:** 5 de janeiro de 2024.

    **Observação:** os conceitos e exemplos identificados como originais foram organizados a partir do conteúdo fornecido da página oficial. Os exercícios e as perguntas de revisão são atividades didáticas elaboradas para praticar os conceitos; não são apresentados como exemplos originais da Oracle.
     */
}
