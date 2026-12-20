public class Aula006_MoreonClasses_notion {
    /*
        - **Aula 006 — More on Classes**

    **🎯 Objetivo**

    Aprofundar o funcionamento das classes Java, compreendendo valores de retorno, a referência `this`, controle de acesso, membros de instância e de classe (`static`), constantes e mecanismos de inicialização de campos.

    **📚 Conceitos**

    ### 1. Retornando um valor de um método

    Um método retorna ao código que o chamou quando:

    - Executa todas as instruções do método.
    - Encontra uma instrução `return`.
    - Lança uma exceção.

    O tipo de retorno é declarado na assinatura do método.

    Métodos declarados como `void` não retornam um valor. Podem utilizar `return;` para encerrar a execução antecipadamente:

    ```java
    public void printMessage(boolean show) {
        if (!show) {
            return;
        }

        IO.println("Hello!");
    }
    ```

    Um método cujo tipo de retorno não é `void` precisa retornar um valor compatível com o tipo declarado:

    ```java
    public int getArea() {
        return width * height;
    }
    ```

    Métodos também podem retornar referências para objetos:

    ```java
    public Bicycle seeWhosFastest(
            Bicycle myBike,
            Bicycle yourBike,
            Environment env) {
        Bicycle fastest;
        // cálculo para determinar a bicicleta mais rápida
        return fastest;
    }
    ```

    O exemplo acima é ilustrativo: a variável `fastest` precisa receber um valor antes do retorno para que o código compile.

    ### 2. Retornando uma classe ou interface

    Quando o tipo de retorno é uma classe, o método pode retornar uma instância dessa classe ou de uma de suas subclasses.

    Por exemplo, se `ImaginaryNumber` estende `Number`, um método declarado para retornar `Number` pode retornar um `ImaginaryNumber`. Não pode retornar qualquer `Object`, pois nem todo objeto é um `Number`.

    Ao sobrescrever um método, a implementação da subclasse pode declarar um tipo de retorno mais específico, desde que seja compatível com o tipo original. Isso é chamado **tipo de retorno covariante** (*covariant return type*).

    Tipos de interface também podem ser usados como retorno. Nesse caso, o objeto retornado deve implementar a interface indicada.

    A própria Oracle recomenda retomar este tópico depois de estudar herança e interfaces, caso ainda não esteja claro.

    ### 3. A palavra-chave `this`

    Dentro de um método de instância ou construtor, `this` é uma referência ao objeto atual — aquele cujo método ou construtor está sendo executado.

    É possível utilizá-la para acessar membros do próprio objeto.

    #### 3.1. Diferenciando campos e parâmetros

    Quando um parâmetro possui o mesmo nome de um campo, ele o sombreia dentro daquele escopo. A palavra-chave `this` permite indicar explicitamente o campo do objeto:

    ```java
    public class Point {
        public int x = 0;
        public int y = 0;

        public Point(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }
    ```

    - `x`: parâmetro recebido pelo construtor.
    - `this.x`: campo `x) pertencente ao objeto atual.<br>-` this.y`: campo` y) pertencente ao objeto atual.

    #### 3.2. Chamando outro construtor com `this(...)`

    Um construtor pode chamar outro construtor da mesma classe. Essa chamada explícita evita duplicar a lógica de inicialização:

    ```java
    public class Rectangle {
        private int x, y;
        private int width, height;

        public Rectangle() {
            this(0, 0, 1, 1);
        }

        public Rectangle(int width, int height) {
            this(0, 0, width, height);
        }

        public Rectangle(int x, int y, int width, int height) {
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
        }
    }
    ```

    O construtor sem argumentos cria um retângulo de dimensões 1 × 1 na posição (0, 0). O construtor com dois argumentos define largura e altura, mantendo a posição em (0, 0).

    **Regra de posicionamento:** até o JDK 25, a chamada a outro construtor com `this(...)` precisava ser a primeira instrução do construtor. A partir do JDK 25, é permitido haver um prólogo antes dessa chamada, sujeito a restrições: o código anterior não pode utilizar a instância em construção, exceto para inicializar um campo de instância, nem chamar métodos de instância.

    ### 4. Controlando o acesso aos membros de uma classe

    Modificadores de acesso determinam quais classes podem acessar uma classe, campo ou método.

    No nível de uma classe de topo, os níveis apresentados são:

    - `public`: acessível de qualquer lugar.
    - Sem modificador (`package-private`): acessível somente dentro do mesmo pacote.

    No nível de membros, existem quatro opções:

    | Modificador | Mesma classe | Mesmo pacote | Subclasse em outro pacote | Qualquer classe |
    | --- | --- | --- | --- | --- |
    | `public` | Sim | Sim | Sim | Sim |
    | `protected` | Sim | Sim | Sim | Não |
    | Sem modificador | Sim | Sim | Não | Não |
    | `private` | Sim | Não | Não | Não |

    O modificador `private` restringe o acesso à própria classe. `protected` permite acesso dentro do mesmo pacote e também por subclasses em outros pacotes, conforme as regras de acesso da linguagem.

    **Critério de projeto:** prefira o nível de acesso mais restritivo que atenda à necessidade. Em geral, utilize `private` para campos e evite campos `public`, exceto em situações apropriadas, como constantes. Campos públicos expõem detalhes internos e dificultam mudanças futuras na implementação.

    O sistema de módulos Java pode adicionar outra camada de controle de visibilidade. A Reflection API também possui mecanismos especiais de acesso, sujeitos às regras e restrições aplicáveis.

    ### 5. Entendendo membros de classe e de instância

    A palavra-chave `static` declara um membro pertencente à classe, em vez de pertencer individualmente a cada objeto.

    #### 5.1. Variáveis de instância

    Cada objeto possui sua própria cópia dos campos de instância. Por exemplo, cada bicicleta tem seus próprios valores de cadência, marcha e velocidade.

    #### 5.2. Variáveis de classe (`static`)

    Um campo `static` pertence à classe e é compartilhado por todas as instâncias.

    Exemplo da fonte, com a ideia de contar bicicletas criadas:

    ```java
    public class Bicycle {
        private int cadence;
        private int gear;
        private int speed;

        private int id;
        private static int numberOfBicycles = 0;

        public Bicycle(int startCadence, int startSpeed, int startGear) {
            gear = startGear;
            cadence = startCadence;
            speed = startSpeed;

            id = ++numberOfBicycles;
        }

        public int getID() {
            return id;
        }
    }
    ```

    - `id` é um campo de instância: cada bicicleta possui seu próprio identificador.
    - `numberOfBicycles` é um campo de classe: todas as bicicletas compartilham o mesmo contador.
    - `++numberOfBicycles` incrementa o contador e utiliza o valor incrementado para atribuir o identificador.

    Campos estáticos devem ser acessados preferencialmente pelo nome da classe:

    ```java
    Bicycle.numberOfBicycles
    ```

    Embora seja possível acessar um campo estático por uma referência de objeto, essa prática é desencorajada porque esconde o fato de que o membro pertence à classe.

    #### 5.3. Métodos de classe (`static`)

    Métodos estáticos também pertencem à classe e podem ser chamados sem criar um objeto:

    ```java
    public static int getNumberOfBicycles() {
        return numberOfBicycles;
    }
    ```

    Chamada:

    ```java
    int total = Bicycle.getNumberOfBicycles();
    ```

    Regras de acesso entre membros:

    - Métodos de instância podem acessar diretamente campos e métodos de instância.
    - Métodos de instância podem acessar diretamente campos e métodos estáticos.
    - Métodos estáticos podem acessar diretamente campos e métodos estáticos.
    - Métodos estáticos não podem acessar diretamente membros de instância: precisam de uma referência para um objeto.
    - Métodos estáticos não podem utilizar `this`, pois não existe um objeto atual associado à chamada.

    ### 6. Constantes com `static final`

    A combinação de `static` e `final` é utilizada para declarar constantes de classe.

    ```java
    static final double PI = 3.141592653589793;
    ```

    - `static`: o campo pertence à classe.
    - `final`: o valor não pode ser reatribuído depois de inicializado.
    - Por convenção, nomes de constantes são escritos em letras maiúsculas, separando palavras com sublinhado (`_`).

    Quando uma constante primitiva ou `String` tem valor conhecido em tempo de compilação, ela pode ser uma **constante de tempo de compilação**. O compilador pode substituir seu nome pelo valor no código que a utiliza. Por isso, se esse valor mudar, classes que dependem da constante podem precisar ser recompiladas.

    ### 7. Inicializando campos

    É possível atribuir valores diretamente na declaração:

    ```java
    public class BedAndBreakfast {
        public static int capacity = 10;
        private boolean full = false;
    }
    ```

    Quando a inicialização exige lógica adicional, como tratamento de erros ou preenchimento de arrays, existem mecanismos próprios.

    #### 7.1. Blocos de inicialização estática

    Um bloco estático é um bloco de código precedido por `static`:

    ```java
    static {
        // código de inicialização da classe
    }
    ```

    Uma classe pode ter vários blocos estáticos. Eles são executados na ordem em que aparecem no código-fonte, durante a inicialização da classe.

    Como alternativa, pode-se utilizar um método estático privado para inicializar o campo:

    ```java
    class Whatever {
        public static varType myVar = initializeClassVariable();

        private static varType initializeClassVariable() {
            // lógica de inicialização
        }
    }
    ```

    A vantagem do método é que sua lógica pode ser reutilizada posteriormente.

    #### 7.2. Inicializadores de instância

    Blocos de inicialização de instância são semelhantes aos estáticos, mas não possuem a palavra-chave `static`:

    ```java
    {
        // código de inicialização da instância
    }
    ```

    O compilador insere o conteúdo desses blocos nos construtores da classe. Assim, eles permitem compartilhar lógica de inicialização entre diferentes construtores.

    #### 7.3. Método `final` para inicialização

    Também é possível utilizar um método `final` para inicializar um campo:

    ```java
    class Whatever {
        private varType myVar = initializeInstanceVariable();

        protected final varType initializeInstanceVariable() {
            // lógica de inicialização
        }
    }
    ```

    Um método `final` não pode ser sobrescrito por uma subclasse. A fonte destaca esse cuidado porque chamar métodos não finais durante a inicialização de uma instância pode causar problemas quando uma subclasse altera o comportamento do método.

    ### 8. Síntese: classes e objetos

    Uma classe declara campos, métodos e construtores. Os campos representam estado; os métodos implementam comportamento; os construtores inicializam novas instâncias.

    Membros sem `static` são membros de instância. Cada objeto possui seus próprios campos de instância. Membros `static` pertencem à classe e são compartilhados.

    O operador `new` cria objetos e retorna referências. Essas referências permitem acessar membros de instância e chamar métodos. O coletor de lixo gerencia automaticamente objetos que não possuem mais referências alcançáveis.

    **🧠 O que memorizar**

    - O tipo de retorno de um método deve corresponder ao valor retornado.
    - Métodos `void` não retornam valores; podem usar `return;` para encerrar antecipadamente.
    - Um método pode retornar tipos primitivos, objetos ou referências de interface.
    - `this` referencia o objeto atual e diferencia campos de parâmetros com o mesmo nome.
    - `this(...)` chama outro construtor da mesma classe.
    - Modificadores de acesso controlam a visibilidade de classes e membros.
    - Prefira o acesso mais restritivo adequado; campos normalmente devem ser `private`.
    - `static` indica que o membro pertence à classe.
    - Campos de instância são independentes em cada objeto; campos estáticos são compartilhados.
    - Métodos estáticos não acessam diretamente membros de instância nem utilizam `this`.
    - `final` impede a reatribuição de uma variável após sua inicialização.
    - Blocos estáticos inicializam dados da classe; blocos de instância inicializam cada objeto.

    **💻 Exemplos de código**

    Exemplo didático complementar — observe a diferença entre um campo compartilhado e um campo individual:

    ```java
    class Counter {
        private static int total = 0;
        private int id;

        Counter() {
            id = ++total;
        }

        int getId() {
            return id;
        }

        static int getTotal() {
            return total;
        }
    }
    ```

    Uso:

    ```java
    Counter first = new Counter();
    Counter second = new Counter();

    IO.println(first.getId());       // 1
    IO.println(second.getId());      // 2
    IO.println(Counter.getTotal());  // 2
    ```

    Cada objeto possui seu próprio `id`; o campo `total` é compartilhado pela classe.

    **🔎 Explicação**

    A distinção central desta aula é entre aquilo que pertence a cada objeto e aquilo que pertence à classe inteira.

    Um campo de instância representa um estado individual. Um campo estático representa um estado compartilhado. Por isso, um identificador pode ser individual, enquanto um contador de objetos pode ser estático.

    A referência `this` permite ao objeto referir-se a si mesmo. Ela é especialmente útil quando parâmetros e campos têm o mesmo nome e quando um construtor precisa delegar a inicialização a outro construtor.

    Os modificadores de acesso determinam quais partes do programa podem utilizar os membros de uma classe. Restringir o acesso protege a implementação e reduz dependências externas.

    Por fim, métodos e blocos de inicialização permitem organizar como os valores são produzidos antes de o objeto ou a classe ser utilizado.

    **⚠️ Pontos de atenção**

    - Não confunda `return;` com `return valor;`.
    - Não retorne um tipo incompatível com o tipo declarado no método.
    - Não confunda `this.campo` com o parâmetro de mesmo nome.
    - A chamada `this(...)` é uma chamada a outro construtor, não uma chamada de método comum.
    - Não utilize `this` dentro de métodos estáticos.
    - Não acesse diretamente campos ou métodos de instância a partir de um método estático.
    - Evite acessar membros estáticos por referências de objetos; prefira o nome da classe.
    - `private` não significa que subclasses podem acessar o membro diretamente.
    - `protected` não significa acesso irrestrito a qualquer subclasse em qualquer contexto; as regras de acesso entre pacotes também se aplicam.
    - `final` impede reatribuir a variável, mas, quando ela contém uma referência a objeto, não torna automaticamente o objeto imutável.
    - Blocos estáticos executam durante a inicialização da classe; blocos de instância participam da inicialização de cada objeto.
    - O exemplo da fonte sobre retorno de objetos contém uma variável `fastest` sem inicialização explícita no trecho ilustrativo; uma implementação real precisa atribuir-lhe um objeto antes do `return`.

    **📝 Resumo**

    Métodos podem retornar valores primitivos ou referências. `this` representa o objeto atual e também permite delegar a inicialização a outro construtor. Modificadores de acesso controlam a visibilidade dos membros. A palavra-chave `static` define membros compartilhados pela classe, enquanto membros de instância pertencem a cada objeto. Constantes podem ser declaradas com `static final`, e campos podem ser inicializados por declarações, construtores ou blocos de inicialização.

    **🏋️ Prática**

    Atividades didáticas suplementares — não são exercícios originais da Oracle.

    1. Crie uma classe `Produto` com campos privados `nome` e `preco`. Inicialize-os por um construtor que utilize parâmetros com os mesmos nomes.
    2. Crie um método `getPreco()` que retorne o preço e um método `aplicarDesconto(double percentual)` que altere o preço.
    3. Crie dois construtores e utilize `this(...)` para evitar duplicação da inicialização.
    4. Crie um campo estático que conte quantos produtos foram instanciados e um método estático para consultar o total.
    5. Declare uma constante `static final` para representar uma taxa fixa.
    6. Crie um bloco estático que inicialize um campo da classe e um bloco de instância que inicialize um campo de cada objeto.
    7. Explique por que um método estático não pode acessar diretamente um campo de instância.

    **🔄 Revisão**

    Responda sem consultar o material:

    1. Quando um método retorna ao código que o chamou?
    2. Qual é a diferença entre um método `void` e um método que retorna `int`?
    3. O que é um tipo de retorno covariante?
    4. O que `this` representa dentro de um método de instância?
    5. Por que utilizar `this.x = x` em um construtor?
    6. Para que serve `this(...)`?
    7. Quais são os quatro modificadores de acesso de membros?
    8. Qual é a diferença entre um campo de instância e um campo estático?
    9. Por que um método estático não pode utilizar `this`?
    10. Qual é a função de `final) em uma declaração de constante?<br>11. Qual é a diferença entre bloco de inicialização estática e bloco de inicialização de instância?<br><br><b>Explique com suas próprias palavras:</b> descreva como` this`,` private`,` static`e`final`contribuem para a organização e o controle de uma classe Java.<br><br><b>✅ Checklist</b><br><br>- [ ] Sei identificar o tipo de retorno de um método.<br>- [ ] Diferencio retorno de valor e método`void`.<br>- [ ] Compreendo o conceito de retorno covariante.<br>- [ ] Sei explicar e utilizar` this`.<br>- [ ] Sei utilizar` this(...)`para delegar a outro construtor.<br>- [ ] Diferencio os modificadores de acesso.<br>- [ ] Sei justificar o uso de campos privados.<br>- [ ] Diferencio membros de instância e membros estáticos.<br>- [ ] Sei explicar as restrições de acesso de métodos estáticos.<br>- [ ] Compreendo constantes declaradas com`static final`.
    - [ ]  Diferencio blocos de inicialização estática e de instância.
    - [ ]  Implementei e testei os exercícios.
    - [ ]  Consigo explicar os conceitos com minhas próprias palavras.

    ---

    **Fonte oficial:** Oracle — More on Classes

    **Caminho na documentação oficial:** Learn Java → Getting to Know the Language → Object Oriented Programming → Classes and Objects → More on Classes.

    **Última atualização informada pela fonte:** 5 de janeiro de 2024.

    **Observação:** os conceitos e exemplos identificados como originais foram organizados a partir do conteúdo oficial fornecido. Os exemplos didáticos complementares, exercícios e perguntas de revisão são materiais suplementares, não exemplos ou exercícios originais da Oracle.
     */
}
