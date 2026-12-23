public class Aula001_CreatingClasses_notion {
    /*
        - **🎯 Objetivo**

    Compreender como declarar classes em Java, identificar os componentes de uma classe e reconhecer como campos, modificadores de acesso, tipos e convenções de nomenclatura organizam sua estrutura.

    **📚 Conceitos**

    ### 1. Declaração de classes

    Uma classe é declarada utilizando a palavra-chave `class`. O corpo da classe fica entre chaves e reúne os elementos que definem o estado e o comportamento dos objetos criados a partir dela:

    - **Construtores:** inicializam novos objetos.
    - **Campos (fields):** representam o estado da classe e de suas instâncias.
    - **Métodos:** implementam comportamentos.

    Estrutura mínima apresentada pela fonte:

    ```java
    class MyClass {
        // field, constructor, and
        // method declarations
    }
    ```

    Uma declaração também pode informar uma superclasse com `extends`, interfaces com `implements` e modificadores.

    ### 2. Componentes de uma declaração de classe

    A fonte apresenta os componentes nesta ordem:

    1. Modificadores, como `public`, `private` e outros.
    2. Nome da classe, com inicial maiúscula por convenção.
    3. Superclasse, se houver, precedida por `extends`. Uma classe pode estender apenas uma classe-pai.
    4. Interfaces implementadas, se houver, precedidas por `implements`. Uma classe pode implementar mais de uma interface.
    5. Corpo da classe, delimitado por `{}`.

    Exemplo:

    ```java
    class MyClass extends MySuperClass implements YourInterface {
        // field, constructor, and
        // method declarations
    }
    ```

    Nesse exemplo, `MyClass` é uma subclasse de `MySuperClass` e implementa a interface `YourInterface`.

    ### 3. Declaração de variáveis membro

    A fonte distingue três tipos de variáveis:

    | Tipo | Onde é declarada |
    | --- | --- |
    | Campo (*field*) | Diretamente na classe, como variável membro. |
    | Variável local | Dentro de um método ou bloco de código. |
    | Parâmetro | Na declaração de um método. |

    Exemplo de campos da classe `Bicycle`:

    ```java
    public int cadence;
    public int gear;
    public int speed;
    ```

    Uma declaração de campo possui três componentes, nesta ordem:

    1. Zero ou mais modificadores, como `public` ou `private`.
    2. Tipo do campo.
    3. Nome do campo.

    Os campos `cadence`, `gear` e `speed` são do tipo inteiro (`int`).

    ### 4. Controle de acesso aos membros

    A fonte apresenta inicialmente dois modificadores:

    - **`public`:** o campo pode ser acessado por todas as classes que tenham acesso à classe.
    - **`private`:** o campo pode ser acessado somente dentro da própria classe.

    A fonte observa que existem exceções a essas regras, tratadas posteriormente no conteúdo.

    É comum declarar campos como `private` para aplicar o princípio de encapsulamento. Quando isso acontece, outras classes não acessam diretamente esses campos. A classe pode disponibilizar métodos públicos para consultar ou modificar os valores de maneira indireta.

    ### 5. Tipos de variáveis

    Todas as variáveis precisam ter um tipo. A fonte cita:

    - **Tipos primitivos:** por exemplo, `int`, `float` e `boolean`.
    - **Tipos de referência:** por exemplo, strings, arrays e objetos.

    ### 6. Convenções de nomenclatura

    Campos, variáveis locais e parâmetros seguem as regras e convenções de nomenclatura apresentadas na seção *Variables Naming* de Language Basics.

    Para nomes de classes e métodos, a fonte destaca duas convenções:

    - A primeira letra do nome de uma classe deve ser maiúscula.
    - A primeira palavra (ou a única palavra) do nome de um método deve ser um verbo.

    **🧠 O que memorizar**

    - A palavra-chave `class` inicia uma declaração de classe.
    - O corpo da classe fica entre chaves.
    - Construtores inicializam objetos; campos representam estado; métodos implementam comportamento.
    - Uma declaração de classe pode conter modificadores, nome, superclasse, interfaces e corpo.
    - `extends` indica a superclasse; uma classe só pode estender uma classe-pai.
    - `implements` indica interfaces implementadas; uma classe pode implementar várias interfaces.
    - Campos são variáveis membro declaradas na classe.
    - Variáveis locais são declaradas em métodos ou blocos; parâmetros aparecem nas declarações de métodos.
    - Uma declaração de campo contém modificador(es), tipo e nome.
    - `public` e `private` controlam o acesso aos membros.
    - Campos `private` são uma prática comum para favorecer o encapsulamento.
    - Toda variável possui um tipo, que pode ser primitivo ou de referência.
    - Nomes de classes começam convencionalmente com letra maiúscula; nomes de métodos começam convencionalmente com um verbo.

    **💻 Exemplos de código**

    #### Exemplo original 1 — Classe Bicycle

    A fonte utiliza `Bicycle` para demonstrar uma declaração de classe com campos, construtor e métodos:

    ```java
    public class Bicycle {

        // the Bicycle class has
        // three fields
        public int cadence;
        public int gear;
        public int speed;

        // the Bicycle class has
        // one constructor
        public Bicycle(int startCadence, int startSpeed, int startGear) {
            gear = startGear;
            cadence = startCadence;
            speed = startSpeed;
        }

        // the Bicycle class has
        // four methods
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

    #### Exemplo original 2 — Subclasse MountainBike

    A fonte apresenta `MountainBike` como uma subclasse de `Bicycle`. Ela herda os campos e métodos de `Bicycle` e acrescenta o campo `seatHeight` e o método `setHeight()`.

    ```java
    public class MountainBike extends Bicycle {

        // the MountainBike subclass has
        // one field
        public int seatHeight;

        // the MountainBike subclass has
        // one constructor
        public MountainBike(int startHeight, int startCadence,
                            int startSpeed, int startGear) {
            super(startCadence, startSpeed, startGear);
            seatHeight = startHeight;
        }

        // the MountainBike subclass has
        // one method
        public void setHeight(int newValue) {
            seatHeight = newValue;
        }
    }
    ```

    #### Exemplo original 3 — Encapsulamento com campos private

    A fonte modifica a classe `Bicycle`: os campos passam a ser privados e métodos públicos permitem consultar alguns valores e modificar o estado.

    ```java
    public class Bicycle {

        private int cadence;
        private int gear;
        private int speed;

        public Bicycle(int startCadence, int startSpeed, int startGear) {
            gear = startGear;
            cadence = startCadence;
            speed = startSpeed;
        }

        public int getCadence() {
            return cadence;
        }

        public void setCadence(int newValue) {
            cadence = newValue;
        }

        public int getGear() {
            return gear;
        }

        public void setGear(int newValue) {
            gear = newValue;
        }

        public int getSpeed() {
            return speed;
        }

        public void applyBrake(int decrement) {
            speed -= decrement;
        }

        public void speedUp(int increment) {
            speed += increment;
        }
    }
    ```

    **🔎 Explicação**

    ### 1. Como ler uma declaração de classe

    Em `public class Bicycle`, a palavra-chave `public` é o modificador de acesso da classe, `class` declara uma classe e `Bicycle` é seu nome.

    As chaves delimitam o corpo da classe. Dentro dele, a fonte apresenta campos, um construtor e métodos.

    ### 2. Campos, construtor e métodos

    Na classe `Bicycle`:

    - `cadence`, `gear` e `speed` são campos: armazenam informações sobre a bicicleta.
    - `Bicycle(...)` é o construtor: recebe valores iniciais e os atribui aos campos.
    - `setCadence(...)`, `setGear(...)`, `applyBrake(...)` e `speedUp(...)` são métodos: implementam operações sobre o estado da bicicleta.

    ### 3. Relação entre Bicycle e MountainBike

    A declaração `MountainBike extends Bicycle` indica que `MountainBike` é uma subclasse de `Bicycle`.

    A chamada `super(startCadence, startSpeed, startGear)` invoca o construtor da superclasse para inicializar a parte herdada do objeto. Depois, o construtor atribui o valor de `startHeight` ao campo específico `seatHeight`.

    ### 4. Por que tornar os campos private?

    Quando os campos são públicos, outras classes podem acessá-los diretamente. Ao torná-los privados, a classe passa a controlar o acesso direto ao próprio estado.

    Os métodos públicos `getCadence()`, `getGear()` e `getSpeed()` permitem consultar valores. Métodos como `setCadence()` e `setGear()` permitem modificar determinados campos por meio de operações disponibilizadas pela classe.

    ### 5. Lei de Feynman

    Explique sem consultar as anotações:

    - O que existe dentro do corpo de uma classe?
    - Qual é a diferença entre campo, variável local e parâmetro?
    - Quais são os componentes de uma declaração de campo?
    - O que muda quando um campo passa de `public` para `private`?
    - O que `extends` informa na declaração de `MountainBike`?
    - Qual é a função de `super(...)` nesse construtor?
    - Por que métodos públicos podem ser utilizados para acessar indiretamente campos privados?

    **⚠️ Pontos de atenção**

    - Não confunda campo com variável local ou parâmetro: a posição da declaração determina sua categoria.
    - O construtor não é um método comum: no exemplo, ele inicializa os campos quando o objeto é construído.
    - `extends` estabelece a relação de subclasse com uma única superclasse direta.
    - `implements` é usado para declarar interfaces implementadas; não substitui `extends` na herança entre classes.
    - `private` restringe o acesso direto ao campo à própria classe. A fonte observa que há exceções às regras gerais de acesso.
    - A fonte registra a observação de que o modificador `private` só pode ser aplicado a classes aninhadas (*Nested Classes*). Preserve essa observação como apresentada no material original.
    - A convenção de nomes não substitui as regras sintáticas da linguagem.

    **📝 Resumo**

    Uma classe Java organiza os elementos necessários para definir o estado e o comportamento de seus objetos. Seu corpo pode conter campos, construtores e métodos. A declaração pode especificar modificadores, uma superclasse com `extends` e interfaces com `implements`.

    Campos são variáveis membro e possuem modificadores, tipo e nome. Variáveis locais pertencem a métodos ou blocos, enquanto parâmetros aparecem nas declarações de métodos. Os modificadores `public` e `private` controlam o acesso aos membros. Declarar campos como privados e disponibilizar métodos públicos para interagir com eles é uma prática comum de encapsulamento.

    **🏋️ Prática**

    Implemente no IntelliJ, sem copiar uma solução pronta:

    ### Exercício 1 — Declarando uma classe

    Crie uma classe `Bicycle` com três campos: `cadence`, `gear` e `speed`. Escolha os tipos adequados com base no exemplo original.

    ### Exercício 2 — Criando um construtor

    Adicione um construtor que receba os valores iniciais dos três campos e atribua cada parâmetro ao campo correspondente.

    ### Exercício 3 — Criando métodos

    Implemente os métodos `setCadence()`, `setGear()`, `applyBrake()` e `speedUp()`. Teste cada método e observe como os valores dos campos mudam.

    ### Exercício 4 — Criando uma subclasse

    Crie `MountainBike` como subclasse de `Bicycle`. Acrescente `seatHeight`, invoque o construtor da superclasse com `super(...)` e crie `setHeight()`.

    ### Exercício 5 — Controlando acesso

    Altere os campos de `Bicycle` para `private`. Crie métodos públicos para consultar os valores e mantenha métodos para modificar o estado. Teste o acesso a partir de outra classe.

    ### Exercício 6 — Classificando variáveis

    Escreva um método que receba um parâmetro e declare uma variável local. Identifique, no código, quais elementos são campos, parâmetros e variáveis locais.

    **🔄 Revisão**

    Responda sem consultar o material:

    1. Qual palavra-chave declara uma classe em Java?
    2. Quais elementos podem compor o corpo de uma classe?
    3. Em que ordem a fonte apresenta os componentes de uma declaração de classe?
    4. Qual é a função de `extends`?
    5. Quantas classes uma classe Java pode estender diretamente?
    6. Para que serve `implements`?
    7. Qual é a diferença entre campo, variável local e parâmetro?
    8. Quais são os três componentes de uma declaração de campo?
    9. Qual é a diferença de acesso entre `public` e `private`?
    10. Por que é comum declarar campos como privados?
    11. Quais são os dois grupos de tipos de variáveis citados pela fonte?
    12. Quais convenções de nomenclatura a fonte destaca para classes e métodos?
    13. O que `super(...)` faz no construtor de `MountainBike`?

    **✅ Checklist**

    - [ ]  Sei identificar uma declaração de classe.
    - [ ]  Sei localizar o corpo de uma classe.
    - [ ]  Diferencio campos, construtores e métodos.
    - [ ]  Sei identificar os componentes de uma declaração de classe.
    - [ ]  Entendo o papel de `extends` e `implements`.
    - [ ]  Diferencio campos, variáveis locais e parâmetros.
    - [ ]  Sei identificar modificador, tipo e nome em uma declaração de campo.
    - [ ]  Diferencio o acesso de `public` e `private`.
    - [ ]  Entendo por que campos privados favorecem o encapsulamento.
    - [ ]  Diferencio tipos primitivos e tipos de referência.
    - [ ]  Conheço as convenções de nomenclatura citadas pela fonte.
    - [ ]  Implementei e testei os exercícios.
    - [ ]  Consigo explicar os conceitos com minhas próprias palavras.

    ---

    **Fonte oficial:** Oracle — Creating Classes

    **Caminho na documentação oficial:** Learn Java → Getting to Know the Language → Object Oriented Programming → Classes and Objects → Creating Classes.

    **Última atualização informada pela fonte:** 5 de janeiro de 2024.

    **Observação:** os conceitos e exemplos de código foram organizados a partir do conteúdo fornecido da página oficial. Os exercícios e as perguntas de revisão são atividades didáticas elaboradas para praticar os conceitos da fonte e não foram apresentados como exemplos originais da Oracle.
     */
}
