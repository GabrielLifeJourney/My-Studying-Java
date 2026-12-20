public class Aula007_Enums_notion {
    /*
        - **Aula 008 — Enums**

    **🎯 Objetivo**

    Compreender o que são enums em Java, como declarar um conjunto fechado de constantes e como utilizar seus valores em comparações, estruturas `switch`, métodos e campos. Identificar recursos especiais de enums, incluindo `values()`, `valueOf()`, `name()`, `ordinal()`, implementação de métodos abstratos e uso como singleton.

    **📚 Conceitos**

    ### 1. O que são enums?

    Um enum é um tipo especial de classe cujas instâncias possíveis são conhecidas pelo compilador. É utilizado para representar um conjunto fixo e limitado de valores.

    A declaração utiliza a palavra-chave `enum`, e suas constantes são separadas por vírgulas:

    ```java
    public enum DayOfWeek {
        MONDAY, TUESDAY, WEDNESDAY,
        THURSDAY, FRIDAY, SATURDAY, SUNDAY
    }
    ```

    Não é possível criar novas instâncias desse enum fora das constantes declaradas nele. Todo enum estende implicitamente `java.lang.Enum` e não pode ter subclasses nomeadas.

    ### 2. Acessando, avaliando e comparando enums

    As constantes podem ser utilizadas diretamente pelo nome do enum:

    ```java
    DayOfWeek weekStart = DayOfWeek.MONDAY;

    if (weekStart == DayOfWeek.MONDAY) {
        IO.println("The week starts on Monday.");
    }
    ```

    O operador `==` pode ser utilizado para verificar se duas referências representam a mesma constante enum.

    Enums também podem ser utilizados em instruções `switch`:

    ```java
    DayOfWeek someDay = DayOfWeek.FRIDAY;

    switch (someDay) {
        case MONDAY ->
            IO.println("The week just started.");
        case TUESDAY, WEDNESDAY, THURSDAY ->
            IO.println("We are somewhere in the middle of the week.");
        case FRIDAY ->
            IO.println("The weekend is near.");
        case SATURDAY, SUNDAY ->
            IO.println("Weekend");
        default ->
            throw new AssertionError("Should not happen");
    }
    ```

    **Exaustividade em switch expressions**

    Uma expressão `switch` pode ser verificada pelo compilador para garantir que todos os valores possíveis do enum foram tratados. Se uma constante possível ficar de fora, o compilador informa o erro.

    ```java
    DayOfWeek someDay = DayOfWeek.FRIDAY;

    String text = switch (someDay) {
        case MONDAY -> "The week just started.";
        case TUESDAY, WEDNESDAY, THURSDAY ->
            "We are somewhere in the middle of the week.";
        case FRIDAY -> "The weekend is near.";
        case SATURDAY, SUNDAY -> "Weekend";
    };

    IO.println(text);
    ```

    Esse recurso é chamado de **exaustividade** (*exhaustiveness*). A fonte também relaciona o conceito a classes seladas e pattern matching, por meio do JEP 409.

    ### 3. Adicionando membros aos enums

    Assim como classes, enums podem possuir campos, construtores e métodos. Para declarar esses membros depois das constantes, é necessário colocar um ponto e vírgula após a lista de constantes.

    Argumentos podem ser passados entre parênteses na declaração de cada constante:

    ```java
    public enum DayOfWeek {
        MONDAY("MON"),
        TUESDAY("TUE"),
        WEDNESDAY("WED"),
        THURSDAY("THU"),
        FRIDAY("FRI"),
        SATURDAY("SAT"),
        SUNDAY("SUN");

        private final String abbreviation;

        DayOfWeek(String abbreviation) {
            this.abbreviation = abbreviation;
        }

        public String getAbbreviation() {
            return abbreviation;
        }
    }
    ```

    Nesse exemplo:

    - Cada constante fornece um argumento ao construtor.
    - O campo `abbreviation` armazena a abreviação.
    - O construtor inicializa o campo.
    - O método `getAbbreviation()` disponibiliza o valor.

    ### 4. Métodos especiais

    Enums recebem implicitamente métodos úteis:

    | Método | Finalidade |
    | --- | --- |
    | `name()` | Retorna o nome exato da constante enum. |
    | `ordinal()` | Retorna a posição da constante na declaração, começando em zero. |
    | `values()` | Retorna um array com todas as constantes do enum. |
    | `valueOf(String)` | Retorna a constante cujo nome corresponde à string informada. |

    Exemplos:

    ```java
    IO.println(DayOfWeek.MONDAY.name());    // MONDAY
    IO.println(DayOfWeek.MONDAY.ordinal()); // 0

    DayOfWeek[] days = DayOfWeek.values();
    DayOfWeek monday = DayOfWeek.valueOf("MONDAY");
    ```

    Enums também implementam a interface `Comparable`. A ordem natural é determinada pela posição das constantes na declaração, isto é, pelo valor de `ordinal()`.

    ```java
    public void compareDayOfWeek(DayOfWeek dayOfWeek) {
        int comparison = dayOfWeek.compareTo(DayOfWeek.WEDNESDAY);

        if (comparison < 0) {
            IO.println("It's before the middle of the work week.");
        } else if (comparison > 0) {
            IO.println("It's after the middle of the work week.");
        } else {
            IO.println("It's the middle of the work week.");
        }
    }
    ```

    Essa ordenação também permite ordenar coleções de enums:

    ```java
    List<DayOfWeek> days = new ArrayList<>(
        List.of(DayOfWeek.FRIDAY, DayOfWeek.TUESDAY, DayOfWeek.SATURDAY)
    );

    Collections.sort(days);
    ```

    ### 5. Enums como singleton

    Como um enum só pode possuir as instâncias declaradas como constantes, é possível representar um singleton com uma única constante:

    ```java
    public enum SomeSingleton {
        INSTANCE;

        // campos e métodos podem ser declarados aqui
    }
    ```

    O identificador `INSTANCE` representa a única constante declarada nesse enum.

    ### 6. Métodos abstratos em enums

    Mesmo que enums não possam ser estendidos por subclasses nomeadas, eles podem declarar métodos abstratos. Nesse caso, cada constante precisa fornecer sua implementação:

    ```java
    enum MyEnum {
        A() {
            @Override
            void doSomething() {
                IO.println("a");
            }
        },
        B() {
            @Override
            void doSomething() {
                IO.println("b");
            }
        };

        abstract void doSomething();
    }
    ```

    Cada constante implementa o comportamento exigido pelo método abstrato.

    ### 7. Cuidados ao alterar constantes

    Alterar a quantidade ou os nomes das constantes de um enum pode afetar outros trechos do sistema.

    Possíveis consequências:

    - **Erro de compilação:** algum código continua referenciando uma constante removida.
    - **Erro em tempo de execução ou comportamento incorreto:** um `switch` com `default` pode compilar, mas não tratar adequadamente uma nova constante.
    - **Inconsistência de dados:** um valor salvo em arquivo pode deixar de corresponder a uma constante existente quando for lido posteriormente.

    Ao modificar as constantes, revise todo o código que utiliza o enum. Isso é especialmente importante quando outras pessoas ou sistemas dependem desse tipo.

    Se o conjunto de valores for muito grande ou mudar frequentemente, pode ser mais adequado armazenar os valores em um arquivo de configuração e carregá-los pela aplicação, em vez de mantê-los todos declarados no código.

    ### 8. Conclusão da fonte

    Enums oferecem uma maneira segura e legível de representar um conjunto fixo de constantes, preservando boa parte dos recursos de uma classe. Também se integram a recursos modernos da linguagem, como switch expressions.

    A fonte menciona ainda a classe `Record`, adicionada ao Java 16, como outro tipo especial de classe, e recomenda consultar a documentação de `java.lang.Enum` para aprofundamento.

    **🧠 O que memorizar**

    - `enum` representa um conjunto fixo de constantes.
    - As instâncias possíveis são declaradas dentro do próprio enum.
    - Todo enum estende implicitamente `java.lang.Enum`.
    - O operador `==` pode comparar constantes enum.
    - `switch` permite executar comportamentos diferentes conforme a constante.
    - Switch expressions podem exigir tratamento exaustivo de todas as constantes.
    - Enums podem ter campos, construtores e métodos.
    - O ponto e vírgula separa a lista de constantes dos membros adicionais.
    - `name()` retorna o nome da constante.
    - `ordinal()` retorna sua posição na declaração, começando em zero.
    - `values()` retorna todas as constantes em um array.
    - `valueOf(String)` localiza uma constante pelo nome.
    - Enums implementam `Comparable` e sua ordem natural segue a ordem de declaração.
    - Um enum com uma única constante pode ser usado como singleton.
    - Se um enum declarar um método abstrato, cada constante deve implementá-lo.
    - Alterar constantes exige revisar os pontos do sistema que dependem delas.

    **💻 Exemplos de código**

    ### Exemplo 1 — Enum para representar status

    ```java
    enum StatusPedido {
        PENDENTE,
        PROCESSANDO,
        ENVIADO,
        ENTREGUE
    }

    class Main {
        public static void main(String[] args) {
            StatusPedido status = StatusPedido.ENVIADO;

            if (status == StatusPedido.ENVIADO) {
                IO.println("O pedido foi enviado.");
            }
        }
    }
    ```

    Saída:

    ```
    O pedido foi enviado.
    ```

    ### Exemplo 2 — Enum com campo, construtor e método

    ```java
    enum Nivel {
        BAIXO(1),
        MEDIO(2),
        ALTO(3);

        private final int prioridade;

        Nivel(int prioridade) {
            this.prioridade = prioridade;
        }

        public int getPrioridade() {
            return prioridade;
        }
    }

    class Main {
        public static void main(String[] args) {
            IO.println(Nivel.ALTO.getPrioridade());
        }
    }
    ```

    Saída:

    ```
    3
    ```

    ### Exemplo 3 — Percorrendo todas as constantes

    ```java
    enum Dia {
        SEGUNDA, TERCA, QUARTA
    }

    class Main {
        public static void main(String[] args) {
            for (Dia dia : Dia.values()) {
                IO.println(dia.name());
            }
        }
    }
    ```

    Saída:

    ```
    SEGUNDA
    TERCA
    QUARTA
    ```

    **🔎 Explicação**

    Um enum é adequado quando o domínio possui um conjunto de opções conhecido e limitado, como dias da semana, status de pedido ou níveis de prioridade. Em vez de representar esses estados com strings arbitrárias ou números sem significado, o código utiliza constantes pertencentes a um tipo específico.

    O enum também pode armazenar dados e comportamentos. No exemplo de abreviações, cada constante recebe um argumento e guarda esse valor em um campo. Os métodos especiais permitem consultar as constantes, seus nomes e suas posições.

    A ordem de declaração influencia `ordinal()`, `compareTo()` e a ordenação natural. Portanto, essa ordem faz parte do comportamento do tipo e deve ser considerada antes de alterá-la.

    **⚠️ Pontos de atenção**

    - Não confunda o nome de uma constante com uma string: `DayOfWeek.MONDAY` é uma constante enum; `"MONDAY"` é uma string.
    - `valueOf()` exige o nome correspondente à constante; uma string sem correspondência não produz uma constante válida.
    - `ordinal()` representa posição, não um identificador de negócio estável. Evite persistir esse número como se fosse uma identidade permanente.
    - Reordenar constantes pode alterar os resultados de `ordinal()`, `compareTo()` e da ordenação natural.
    - Ao adicionar constantes, revise `switch` e outros pontos que dependem do conjunto anterior.
    - Se o conjunto de valores mudar frequentemente ou for muito grande, avalie uma configuração externa em vez de um enum.
    - Cada constante deve implementar um método abstrato declarado pelo enum.

    **📝 Resumo**

    Enums são tipos especiais utilizados para representar conjuntos fixos de constantes. Podem ser comparados com `==`, utilizados em `switch` e enriquecidos com campos, construtores e métodos. Possuem operações especiais para obter nomes, posições e todas as constantes, além de uma ordenação natural baseada na declaração. Também podem representar singletons ou exigir comportamentos específicos por constante por meio de métodos abstratos. Alterações no conjunto de constantes precisam ser avaliadas em todo o sistema que utiliza o enum.

    **🏋️ Prática**

    Os exercícios abaixo são atividades didáticas suplementares, não exercícios originais da Oracle.

    **Exercício 1 — Status de pedido**

    Crie um enum `StatusPedido` com as constantes `PENDENTE`, `PAGO`, `ENVIADO` e `ENTREGUE`. Crie uma variável do tipo enum e utilize `==` para verificar se o pedido está enviado.

    **Exercício 2 — Switch expression**

    Utilize o enum do exercício anterior em uma expressão `switch` que retorne uma mensagem para cada constante. Não utilize `default`; trate todos os valores. Explique por que isso permite verificar a exaustividade.

    **Exercício 3 — Campos e construtor**

    Crie um enum `Prioridade` com as constantes `BAIXA`, `MEDIA` e `ALTA`. Cada constante deve receber um número no construtor. Crie um método que retorne essa prioridade numérica.

    **Exercício 4 — Métodos especiais**

    Percorra as constantes do enum com `values()`. Para cada uma, imprima `name()` e `ordinal()`. Depois utilize `valueOf()` para recuperar uma constante a partir de uma string.

    **Exercício 5 — Comparação**

    Crie uma lista com constantes de um enum em ordem diferente da declaração. Utilize `Collections.sort()` e explique por que a lista muda de ordem.

    **Exercício 6 — Método abstrato**

    Crie um enum com duas constantes e um método abstrato chamado `executar()`. Cada constante deve implementar uma saída diferente. Explique por que ambas precisam fornecer a implementação.

    **🔄 Revisão**

    1. O que é um enum e por que suas instâncias são consideradas um conjunto fechado?
    2. Qual é a diferença entre uma constante enum e uma string com o mesmo texto?
    3. Como o compilador verifica a exaustividade de uma switch expression?
    4. Por que é necessário colocar ponto e vírgula antes de declarar campos e métodos no enum?
    5. Qual é a diferença entre `name()` e `ordinal()`?
    6. O que os métodos `values()` e `valueOf()` fazem?
    7. Como a implementação de `Comparable` influencia a ordenação dos enums?
    8. Como um enum pode ser utilizado para representar um singleton?
    9. O que acontece quando um enum declara um método abstrato?
    10. Quais riscos devem ser considerados ao alterar as constantes de um enum?

    **✅ Checklist**

    - [ ]  Consigo explicar o que é um enum e quando utilizá-lo.
    - [ ]  Sei declarar constantes enum.
    - [ ]  Consigo comparar constantes com `==`.
    - [ ]  Sei utilizar enums em instruções e expressões `switch`.
    - [ ]  Entendo o conceito de exaustividade.
    - [ ]  Consigo adicionar campos, construtores e métodos a um enum.
    - [ ]  Sei utilizar `name()`, `ordinal()`, `values()` e `valueOf()`.
    - [ ]  Entendo a ordenação natural e o `Comparable`.
    - [ ]  Consigo explicar o uso de enum como singleton.
    - [ ]  Entendo como constantes implementam métodos abstratos.
    - [ ]  Sei identificar riscos ao alterar constantes de um enum.

    **Fonte oficial:** Enums — Dev.java

    **Contribuição informada pela fonte:** Daniel Schmid, sob a licença UPL.

    **Caminho na documentação oficial:** Learn Java → Getting to Know the Language → Object Oriented Programming → Classes and Objects → Enums.

    **Última atualização informada pela fonte:** 8 de julho de 2024.

    **Observação:** o conteúdo conceitual e os exemplos identificados como oficiais foram organizados a partir do material fornecido. Os exemplos didáticos complementares, exercícios e perguntas de revisão são materiais suplementares, não exemplos ou exercícios originais da Oracle.
     */
}
