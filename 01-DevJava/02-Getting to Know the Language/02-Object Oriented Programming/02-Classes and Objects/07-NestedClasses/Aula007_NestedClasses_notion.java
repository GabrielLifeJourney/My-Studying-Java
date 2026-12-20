public class Aula007_NestedClasses_notion {
    /*
        - **Aula 007 — Nested Classes**

    **🎯 Objetivo**

    Compreender como declarar classes dentro de outras classes e distinguir classes internas (inner), classes aninhadas estáticas, classes locais e classes anônimas. Identificar como cada tipo acessa os membros da classe envolvente e quando sua utilização favorece organização e encapsulamento.

    **📚 Conceitos**

    ### 1. O que são classes aninhadas

    Uma classe aninhada (*nested class*) é uma classe declarada dentro de outra classe.

    ```java
    class OuterClass {
        class InnerClass {
            // classe interna
        }

        static class StaticNestedClass {
            // classe aninhada estática
        }
    }
    ```

    Existem duas categorias principais:

    - **Não estáticas:** chamadas classes internas (*inner classes*).
    - **Estáticas:** chamadas classes aninhadas estáticas (*static nested classes*).

    Uma classe aninhada é membro da classe que a contém. Por isso, pode receber modificadores de acesso como `private`, `public`, `protected` ou acesso de pacote. A classe externa de nível superior, por sua vez, só pode ser `public` ou ter acesso de pacote.

    ### 2. Por que utilizar classes aninhadas

    A lição apresenta três motivos:

    - **Organização lógica:** agrupar uma classe auxiliar que só é utilizada por uma outra classe.
    - **Encapsulamento:** permitir que a classe aninhada acesse membros privados da classe externa e, ao mesmo tempo, ocultar a classe auxiliar do restante do código.
    - **Legibilidade e manutenção:** manter o código próximo do local em que é utilizado.

    ### 3. Classes internas (inner classes)

    Uma classe interna não estática está associada a uma instância específica da classe externa. Ela tem acesso direto aos membros dessa instância, inclusive campos e métodos privados.

    Para criar um objeto de uma classe interna, primeiro é necessário criar o objeto externo:

    ```java
    OuterClass outerObject = new OuterClass();
    OuterClass.InnerClass innerObject = outerObject.new InnerClass();
    ```

    Observe a expressão `outerObject.new InnerClass()`: a instância externa determina a qual objeto a classe interna está associada.

    A lição também identifica duas formas especiais de classes internas: classes locais e classes anônimas.

    ### 4. Classes aninhadas estáticas

    Uma classe aninhada declarada com `static` está associada à classe externa, e não a uma instância específica dela.

    Ela pode acessar diretamente os membros estáticos da classe externa. Não pode acessar diretamente campos ou métodos de instância da classe externa, pois não possui uma referência automática a um objeto externo.

    ```java
    class OuterClass {
        String outerField = "Outer field";
        static String staticOuterField = "Static outer field";

        static class StaticNestedClass {
            void accessMembers(OuterClass outer) {
                // Não pode acessar outerField diretamente.
                IO.println(outer.outerField);
                IO.println(staticOuterField);
            }
        }
    }
    ```

    Para acessar `outerField`, o método recebe uma referência `OuterClass outer` e utiliza `outer.outerField`.

    A instanciação é semelhante à de uma classe de nível superior. Dentro da classe externa, o exemplo pode usar:

    ```java
    StaticNestedClass staticNestedObject = new StaticNestedClass();
    ```

    Fora dela, utiliza-se o nome qualificado:

    ```java
    OuterClass.StaticNestedClass staticNestedObject =
        new OuterClass.StaticNestedClass();
    ```

    A classe aninhada estática comporta-se, em relação aos membros de instância da classe externa, como uma classe de nível superior: precisa de uma referência de objeto para acessá-los.

    ### 5. Comparação de acesso aos membros externos

    | Tipo de classe | Acesso direto a membros de instância da classe externa |
    | --- | --- |
    | Classe interna não estática | Sim, por estar associada a uma instância externa |
    | Classe aninhada estática | Não; precisa de uma referência ao objeto externo |
    | Classe de nível superior | Não; precisa de uma referência ao objeto externo |

    Classes internas e aninhadas estáticas podem acessar membros privados da classe externa, respeitadas as regras de acesso descritas na lição. A diferença central é a associação automática da classe interna a uma instância externa.

    ### 6. Shadowing (sombreamento)

    Ocorre quando uma declaração em um escopo interno possui o mesmo nome de outra declaração em um escopo externo. A declaração mais interna sombreia a externa: usar apenas o nome identifica a declaração do escopo mais próximo.

    A lição demonstra três variáveis chamadas `x`:

    ```java
    public class ShadowTest {
        public int x = 0;

        class FirstLevel {
            public int x = 1;

            void methodInFirstLevel(int x) {
                IO.println("x = " + x);
                IO.println("this.x = " + this.x);
                IO.println("ShadowTest.this.x = " + ShadowTest.this.x);
            }
        }
    }
    ```

    - `x`: parâmetro do método, que sombreia os demais.
    - `this.x`: campo da classe interna `FirstLevel`.
    - `ShadowTest.this.x`: campo da instância externa `ShadowTest`.

    A sintaxe `NomeDaClasseExterna.this` permite referenciar explicitamente a instância envolvente.

    ### 7. Serialização de classes internas

    A serialização de classes internas — incluindo classes locais e anônimas — é fortemente desaconselhada pela lição.

    O compilador pode gerar estruturas sintéticas que não aparecem diretamente no código-fonte. Essas estruturas podem variar entre implementações de compiladores Java. Como consequência, arquivos `.class` serializados podem apresentar problemas de compatibilidade ao serem desserializados em outra implementação de JRE.

    ### 8. Exemplo de classe interna: EvenIterator

    O exemplo `DataStructure` utiliza uma classe interna privada chamada `EvenIterator` para percorrer um array e retornar os valores que estão em índices pares.

    Pontos importantes do exemplo oficial:

    - `DataStructure` mantém um array privado de inteiros.
    - O construtor preenche o array com valores consecutivos.
    - `printEven()` cria o iterador com `this.new EvenIterator()`.
    - `EvenIterator` implementa uma interface que estende `Iterator<Integer>`.
    - O iterador acessa diretamente o campo de instância `arrayOfInts` da classe externa.
    - O índice avança de dois em dois, produzindo os valores dos índices pares.

    Saída apresentada pela lição:

    ```
    0 2 4 6 8 10 12 14
    ```

    Esse exemplo mostra uma aplicação prática: classes internas podem implementar componentes auxiliares que precisam trabalhar diretamente com o estado do objeto externo.

    ### 9. Classes locais (local classes)

    Uma classe local é declarada dentro de um bloco, normalmente no corpo de um método. Também pode ser declarada em blocos como um `for` ou um `if`.

    Exemplo estrutural:

    ```java
    public static void validatePhoneNumber(String phoneNumber) {
        final int numberLength = 10;

        class PhoneNumber {
            String formattedPhoneNumber;

            PhoneNumber(String value) {
                String digits = value.replaceAll("[^0-9]", "");
                if (digits.length() == numberLength) {
                    formattedPhoneNumber = digits;
                }
            }
        }

        PhoneNumber number = new PhoneNumber(phoneNumber);
    }
    ```

    A classe `PhoneNumber` existe no escopo do método em que foi declarada. O exemplo da fonte utiliza essa classe para validar números telefônicos após remover caracteres que não sejam dígitos.

    **Acesso a variáveis locais e parâmetros:**

    - Uma classe local pode acessar membros da classe envolvente.
    - Também pode acessar variáveis locais e parâmetros do bloco envolvente quando forem `final` ou efetivamente finais (*effectively final*).
    - Uma variável é efetivamente final quando, depois de inicializada, não tem seu valor alterado.
    - Quando a classe local utiliza uma variável local ou parâmetro, ela captura essa variável.

    A partir do Java SE 8, também é permitido acessar parâmetros do método envolvente, desde que sejam finais ou efetivamente finais.

    Se o valor de uma variável capturada for alterado depois da inicialização, ela deixa de ser efetivamente final e o compilador rejeita o acesso pela classe local.

    **Restrições apresentadas pela lição:**

    - Classes locais não podem declarar interfaces dentro do bloco.
    - Não podem declarar inicializadores estáticos nem interfaces membros.
    - Não podem declarar a maioria dos membros estáticos.
    - Podem declarar variáveis constantes estáticas: tipo primitivo ou `String`, declarada `static final` e inicializada com uma expressão constante em tempo de compilação.

    A classe local é não estática. Se declarada em um método estático, só pode referenciar diretamente membros estáticos da classe envolvente.

    ### 10. Classes anônimas (anonymous classes)

    Uma classe anônima é uma classe interna sem nome. Ela permite declarar e instanciar uma classe em uma única expressão. É útil quando a implementação será utilizada apenas uma vez.

    A classe anônima pode implementar uma interface ou estender uma classe:

    ```java
    interface HelloWorld {
        void greet();
    }

    HelloWorld greeting = new HelloWorld() {
        public void greet() {
            IO.println("Hello, world");
        }
    };
    ```

    A expressão contém:

    1. O operador `new`.
    2. O nome da interface a implementar ou da classe a estender.
    3. Parênteses com os argumentos do construtor. Ao implementar uma interface, utiliza-se um par de parênteses vazio, pois a interface não possui construtor.
    4. O corpo da classe, com declarações de membros e métodos.

    Como a declaração anônima é uma expressão, ela precisa fazer parte de uma instrução. Por isso, no exemplo, há ponto e vírgula depois da chave que fecha o corpo.

    **Acesso e restrições:**

    - Classes anônimas acessam membros da classe envolvente.
    - Podem capturar variáveis locais e parâmetros finais ou efetivamente finais.
    - Declarações internas podem sombrear declarações do escopo envolvente.
    - Não podem declarar construtores, inicializadores estáticos ou interfaces membros.
    - Podem declarar campos, métodos adicionais, inicializadores de instância e classes locais.
    - Podem declarar membros estáticos quando forem variáveis constantes, conforme a definição apresentada na lição.

    ### 11. Diferenças entre os tipos

    | Tipo | Onde é declarada | Possui nome? | Associação com instância externa |
    | --- | --- | --- | --- |
    | Inner class | Dentro de outra classe, sem `static` | Sim | Sim |
    | Static nested class | Dentro de outra classe, com `static` | Sim | Não |
    | Local class | Dentro de um bloco | Sim | Depende do contexto envolvente |
    | Anonymous class | Dentro de uma expressão | Não | Depende do contexto envolvente |

    **🧠 O que memorizar**

    - Toda classe declarada dentro de outra classe é uma classe aninhada.
    - Classes aninhadas não estáticas são chamadas inner classes.
    - Uma inner class está associada a uma instância da classe externa e acessa diretamente seus membros.
    - Uma static nested class não possui associação automática com uma instância externa.
    - Uma classe aninhada estática precisa de uma referência de objeto para acessar membros de instância da classe externa.
    - `OuterClass.this` identifica a instância externa em contextos de classes internas.
    - Shadowing ocorre quando uma declaração interna oculta outra declaração de mesmo nome em um escopo externo.
    - Classes locais são declaradas dentro de blocos.
    - Classes locais e anônimas podem capturar variáveis locais e parâmetros finais ou efetivamente finais.
    - Classes anônimas não possuem nome e são declaradas e instanciadas em uma única expressão.
    - Classes anônimas não podem declarar construtores.
    - A fonte desaconselha a serialização de classes internas.

    **💻 Exemplos de código**

    ### Exemplo 1 — Inner class acessando campo externo

    ```java
    class Conta {
        private double saldo = 150.0;

        class Consulta {
            void mostrarSaldo() {
                IO.println(saldo);
            }
        }
    }

    class Main {
        public static void main(String[] args) {
            Conta conta = new Conta();
            Conta.Consulta consulta = conta.new Consulta();
            consulta.mostrarSaldo();
        }
    }
    ```

    Saída:

    ```
    150.0
    ```

    ### Exemplo 2 — Static nested class com referência externa

    ```java
    class Empresa {
        String nome = "Oracle";

        static class Informacao {
            void mostrar(Empresa empresa) {
                IO.println(empresa.nome);
            }
        }
    }

    class Main {
        public static void main(String[] args) {
            Empresa empresa = new Empresa();
            Empresa.Informacao info = new Empresa.Informacao();
            info.mostrar(empresa);
        }
    }
    ```

    Saída:

    ```
    Oracle
    ```

    ### Exemplo 3 — Classe anônima implementando interface

    ```java
    interface Saudacao {
        void falar();
    }

    class Main {
        public static void main(String[] args) {
            Saudacao saudacao = new Saudacao() {
                public void falar() {
                    IO.println("Olá!");
                }
            };

            saudacao.falar();
        }
    }
    ```

    Saída:

    ```
    Olá!
    ```

    **🔎 Explicação**

    A distinção mais importante desta aula é entender a relação entre a classe aninhada e a instância externa:

    - Na inner class, o objeto interno pertence a uma instância externa específica. Por isso, consegue acessar diretamente os campos e métodos dessa instância.
    - Na static nested class, não existe essa associação automática. A classe pode ser instanciada sem criar primeiro um objeto externo, mas precisa receber uma referência para acessar os membros de instância dele.
    - Na classe local, a declaração fica restrita ao bloco em que aparece.
    - Na classe anônima, a implementação é criada no próprio ponto de uso, sem declarar um nome para a classe.

    Essas formas não são intercambiáveis em qualquer situação. A escolha depende do escopo necessário, da relação com o estado do objeto externo e da necessidade de reutilização da implementação.

    **⚠️ Pontos de atenção**

    - Não confunda classe aninhada com classe aninhada estática: a presença de `static` altera a associação com a instância externa.
    - Não tente acessar diretamente um campo de instância externo a partir de uma classe aninhada estática.
    - Para criar uma inner class, utilize uma instância externa: `outerObject.new InnerClass()`.
    - Para acessar o campo externo quando existe sombreamento, use `OuterClass.this.campo`.
    - Uma variável local capturada não pode ser modificada depois de inicializada.
    - Uma classe anônima não possui construtor declarado pelo programador.
    - A serialização de classes internas pode gerar problemas de compatibilidade entre implementações de Java.

    **📝 Resumo**

    Classes aninhadas permitem organizar classes relacionadas dentro de uma classe externa. As inner classes mantêm vínculo com uma instância externa; as static nested classes não mantêm esse vínculo automaticamente. Classes locais limitam a declaração a um bloco, enquanto classes anônimas permitem criar uma implementação sem nome em uma única expressão. O acesso aos membros externos, o sombreamento e a captura de variáveis seguem regras específicas que devem ser compreendidas para evitar erros de compilação e dependências inesperadas.

    **🏋️ Prática**

    Os exercícios abaixo são atividades didáticas suplementares, não exercícios originais da Oracle.

    **Exercício 1 — Inner class**

    Crie uma classe `Livro` com um campo privado `titulo`. Declare dentro dela uma classe `Etiqueta` com um método que imprima o título do livro. Instancie as duas classes e explique por que a criação da etiqueta exige um objeto `Livro`.

    **Exercício 2 — Static nested class**

    Crie uma classe `Configuracao` com um campo estático e um campo de instância. Declare uma classe aninhada estática com um método que imprima o campo estático e receba uma referência de `Configuracao` para imprimir o campo de instância. Explique por que a referência é necessária.

    **Exercício 3 — Shadowing**

    Crie uma classe externa e uma classe interna com campos de mesmo nome. Declare também um parâmetro com esse mesmo nome em um método da classe interna. Imprima os três valores, usando `this` e `NomeDaClasseExterna.this` quando necessário.

    **Exercício 4 — Classe local**

    Declare uma classe local dentro de um método que valide uma informação recebida por parâmetro. Faça a classe utilizar uma variável local efetivamente final. Depois, altere essa variável e observe o erro de compilação; explique a causa.

    **Exercício 5 — Classe anônima**

    Crie uma interface com um método e implemente-a por meio de uma classe anônima. Instancie a implementação e invoque o método. Explique por que a declaração é considerada uma expressão.

    **🔄 Revisão**

    1. Qual é a diferença fundamental entre uma inner class e uma static nested class?
    2. Por que uma inner class precisa de uma instância externa para ser criada?
    3. Como uma static nested class acessa um campo de instância da classe externa?
    4. O que significa shadowing e como `OuterClass.this` resolve a ambiguidade?
    5. Onde uma classe local pode ser declarada?
    6. O que significa uma variável ser efetivamente final?
    7. Qual é a diferença entre uma classe local e uma classe anônima?
    8. Por que uma classe anônima não pode declarar um construtor?
    9. Por que a fonte desaconselha serializar classes internas?

    **✅ Checklist**

    - [ ]  Consigo explicar o que é uma classe aninhada.
    - [ ]  Distingo inner class de static nested class.
    - [ ]  Consigo instanciar uma inner class a partir de um objeto externo.
    - [ ]  Sei acessar membros externos com `OuterClass.this`.
    - [ ]  Consigo explicar e identificar shadowing.
    - [ ]  Entendo o acesso de classes locais a variáveis finais ou efetivamente finais.
    - [ ]  Consigo declarar uma classe local dentro de um método.
    - [ ]  Consigo implementar uma interface com uma classe anônima.
    - [ ]  Sei explicar as restrições de membros das classes locais e anônimas.
    - [ ]  Consigo justificar quando uma classe auxiliar pode ser aninhada.

    **Fonte oficial:** Nested Classes — Dev.java

    **Caminho na documentação oficial:** Learn Java → Getting to Know the Language → Object Oriented Programming → Classes and Objects → Nested Classes.

    **Última atualização informada pela fonte:** 23 de setembro de 2021.

    **Observação:** o conteúdo conceitual e os exemplos identificados como oficiais foram organizados a partir do material fornecido. Os exemplos didáticos complementares, exercícios e perguntas de revisão são materiais suplementares, não exemplos ou exercícios originais da Oracle.
     */
}
