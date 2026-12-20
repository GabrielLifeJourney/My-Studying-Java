public class Aula03_Utilizandoregistrosparamodelardadosimutáveis_notion {
    /*
        - **Utilizando registros para modelar dados imutáveis**

    **🎯 Objetivo**

    Compreender como records simplificam a criação de classes destinadas a transportar dados imutáveis. Identificar os componentes gerados pelo compilador, os construtores canônico e compacto, os acessores, as cópias defensivas, as regras de serialização e o uso de records locais.

    **📚 Conceitos**

    ### 1. O problema que os records resolvem

    Uma classe imutável tradicional pode exigir classe `final`, campos `private final`, construtor, acessores e implementações de `toString()`, `equals()` e `hashCode()`. Se os objetos precisarem ser serializados, também pode ser necessário configurar esse processo.

    Records reduzem esse código repetitivo quando a finalidade da classe é principalmente agrupar dados.

    ### 2. Declarando um record

    A palavra-chave `record` declara uma classe cujo estado é definido por seus componentes.

    Exemplo oficial:

    ```java
    public record Point(int x, int y) {}
    ```

    O compilador gera:

    - Uma classe `final), que estende` java.lang.Record`.<br>- Campos` private final`correspondentes aos componentes.<br>- Um construtor canônico.<br>- Um acessor para cada componente.<br>- Implementações de`toString()`,` equals()`e`hashCode()`.<br><br>Um record pode implementar várias interfaces, mas não pode estender outra classe.<br><br>### 3. Componentes e acessores<br><br>Os elementos entre parênteses são os componentes. Para cada componente, o compilador cria um campo e um método acessor com o mesmo nome.<br><br>Exemplo dos acessores gerados para` Point`:

    ```java
    public int x() {
        return this.x;
    }

    public int y() {
        return this.y;
    }
    ```

    O acesso é feito por `point.x()` e `point.y()`, não por métodos no formato `getX()`. É possível sobrescrever um acessor, por exemplo, para retornar uma cópia defensiva.

    ### 4. O que não pode ser declarado em um record

    Um record não permite:

    1. Campos de instância adicionais que não correspondam aos componentes.
    2. Inicializadores de campos de instância.
    3. Blocos de inicialização de instância.

    É permitido declarar campos estáticos com inicializadores e blocos de inicialização estáticos.

    ### 5. Construtor canônico

    O compilador gera um construtor canônico que recebe todos os componentes, na ordem declarada, e inicializa os campos correspondentes.

    É possível declará-lo manualmente quando for necessário validar os dados ou fazer cópias defensivas. A fonte destaca dois casos: validar o estado do record e copiar defensivamente um componente mutável.

    ### 6. Construtor compacto

    O construtor compacto redefine o construtor canônico sem repetir a lista de parâmetros.

    Exemplo oficial:

    ```java
    public record Range(int start, int end) {

        public Range {
            if (end <= start) {
                throw new IllegalArgumentException(
                    "End cannot be lesser or equal than start"
                );
            }
        }
    }
    ```

    Nesse formato, os parâmetros são implícitos. O compilador atribui seus valores aos campos depois da execução do corpo do construtor.

    - Não atribua diretamente aos campos, como em `this.start = start`.
    - É possível reatribuir os parâmetros para normalizar os valores antes da atribuição automática.

    Exemplo de normalização:

    ```java
    public Range {
        if (start < 0) {
            start = 0;
        }
        if (end < 0) {
            end = 0;
        }
    }
    ```

    ### 7. Construtor canônico explícito

    Também é possível escrever o construtor canônico completo, declarando os parâmetros e atribuindo os campos manualmente.

    Exemplo oficial:

    ```java
    public record Range(int start, int end) {

        public Range(int start, int end) {
            if (start < 0) {
                this.start = 0;
            } else {
                this.start = start;
            }

            if (end > 100) {
                this.end = 100;
            } else {
                this.end = end;
            }

            if (end <= start) {
                throw new IllegalArgumentException(
                    "End cannot be lesser or equal than start"
                );
            }
        }
    }
    ```

    Nesse formato, o próprio construtor precisa atribuir todos os campos do record.

    ### 8. Outros construtores e cópias defensivas

    Um record pode declarar outros construtores, desde que eles chamem o construtor canônico por meio de `this(...)`.

    A fonte apresenta o record `State`, que recebe nome, capital e uma lista de cidades. A lista é copiada para impedir que uma referência externa modifique o estado interno.

    Exemplo oficial:

    ```java
    public record State(
        String name,
        String capitalCity,
        List<String> cities
    ) {

        public State {
            cities = List.copyOf(cities);
        }

        public State(String name, String capitalCity) {
            this(name, capitalCity, List.of());
        }

        public State(
            String name,
            String capitalCity,
            String... cities
        ) {
            this(name, capitalCity, List.of(cities));
        }
    }
    ```

    - `List.copyOf(cities)` cria uma cópia não modificável da lista.
    - O construtor com dois parâmetros fornece uma lista vazia.
    - O construtor com varargs converte os argumentos em uma lista e delega ao construtor canônico.
    - `List.copyOf()` não aceita elementos `null` na coleção recebida.

    A imutabilidade de um record não significa automaticamente que todos os objetos referenciados por seus componentes sejam profundamente imutáveis. Quando um componente é mutável, avalie cópias defensivas no construtor e no acessor.

    ### 9. Acessores personalizados

    O compilador gera um acessor para cada componente. Quando um componente contém uma estrutura mutável, um acessor personalizado pode devolver uma cópia defensiva.

    Exemplo oficial:

    ```java
    public List<String> cities() {
        return List.copyOf(cities);
    }
    ```

    Assim, quem chama `cities()` recebe uma cópia não modificável, em vez de uma referência que permita alterar a lista interna.

    ### 10. Serialização de records

    Um record pode implementar `Serializable`, mas existem regras específicas:

    - Criar `writeObject()` e `readObject()` não altera o processo padrão de serialização do record.
    - Implementar `Externalizable` não está disponível como substituição do processo padrão.
    - Records podem atuar como objetos proxy na serialização de outros objetos.
    - Um método `readResolve()` pode retornar um record.
    - Um record pode declarar `writeReplace()`.
    - A desserialização sempre chama o construtor canônico.

    Consequentemente, as validações definidas no construtor canônico também são executadas durante a desserialização.

    ### 11. Records em um caso de uso real

    A fonte representa cidades e estados com records:

    ```java
    public record City(String name, State state) {}

    public record State(String name) {}
    ```

    A lista de cidades pode ser agrupada por estado e contabilizada:

    ```java
    Map<State, Long> numberOfCitiesPerState =
        cities.stream()
              .collect(Collectors.groupingBy(
                  City::state,
                  Collectors.counting()
              ));
    ```

    A fonte mostra a obtenção da maior contagem usando `Map.Entry`:

    ```java
    Map.Entry<State, Long> stateWithTheMostCities =
        numberOfCitiesPerState.entrySet().stream()
                              .max(Map.Entry.comparingByValue())
                              .orElseThrow();
    ```

    Como `Map.Entry` não expressa diretamente o significado de negócio, um record local pode representar o estado e sua quantidade de cidades:

    ```java
    record NumberOfCitiesPerState(
        State state,
        long numberOfCities
    ) {

        public NumberOfCitiesPerState(Map.Entry<State, Long> entry) {
            this(entry.getKey(), entry.getValue());
        }

        public static Comparator<NumberOfCitiesPerState>
        comparingByNumberOfCities() {
            return Comparator.comparing(
                NumberOfCitiesPerState::numberOfCities
            );
        }
    }
    ```

    A transformação das entradas do mapa em records permite encontrar o maior resultado com significado mais claro:

    ```java
    NumberOfCitiesPerState stateWithTheMostCities =
        numberOfCitiesPerState.entrySet().stream()
                              .map(NumberOfCitiesPerState::new)
                              .max(
                                  NumberOfCitiesPerState
                                      .comparingByNumberOfCities()
                              )
                              .orElseThrow();
    ```

    O exemplo não trata empates: se mais de um estado tiver a mesma quantidade máxima, apenas um resultado será retornado.

    **🧠 O que memorizar**

    - Record é uma classe declarada com `record`, voltada a representar agregações de dados.
    - Os componentes definem campos, construtor canônico e acessores gerados.
    - O compilador também gera `toString()`, `equals()` e `hashCode()`.
    - A classe criada é `final), estende` java.lang.Record`e pode implementar interfaces.<br>- Não são permitidos campos ou inicializadores de instância adicionais.<br>- O construtor compacto permite validar ou reatribuir parâmetros antes da atribuição automática.<br>- O construtor canônico explícito exige atribuições aos campos.<br>- Outros construtores devem delegar ao canônico.<br>- Componentes mutáveis podem exigir cópias defensivas na entrada e na saída.<br>- A desserialização chama o construtor canônico.<br>- Records locais podem dar significado de domínio a dados intermediários.<br><br><b>💻 Exemplos de código</b><br><br>Os exemplos de`Point`,` Range`,` State`,` City`e`NumberOfCitiesPerState`desta aula foram extraídos e organizados a partir do material oficial fornecido.<br><br><b>🔎 Explicação</b><br><br>A finalidade central de um record é representar um conjunto de dados com uma declaração concisa. Em vez de escrever manualmente campos, construtor, acessores e métodos comuns, você declara os componentes e deixa o compilador gerar a estrutura correspondente.<br><br>O construtor compacto é útil quando a validação ou normalização depende dos componentes recebidos. O construtor canônico explícito oferece controle direto sobre a atribuição dos campos.<br><br>Atenção especial deve ser dada aos componentes que apontam para objetos mutáveis. Um campo`final`impede que a referência armazenada seja substituída, mas não impede necessariamente que o objeto referenciado seja modificado. Por isso, uma cópia defensiva pode ser necessária.<br><br>Records locais também podem transformar estruturas técnicas intermediárias em tipos com significado para o domínio da aplicação.<br><br><b>⚠️ Pontos de atenção</b><br><br>- Não confunda os acessores de records com getters no formato`getX()`.<br>- Não declare campos de instância extras em um record.<br>- No construtor compacto, não atribua diretamente aos campos; valide ou reatribua os parâmetros.<br>- No construtor canônico explícito, atribua todos os campos.<br>- Construtores adicionais devem chamar o construtor canônico.<br>- Não presuma que` final`torna profundamente imutável um objeto referenciado.<br>- Considere cópias defensivas na entrada e na saída de componentes mutáveis.<br>-`List.copyOf()`não aceita elementos`null`.<br>- A desserialização executa o construtor canônico e suas validações.<br>- O exemplo de maior quantidade de cidades não resolve empates.<br><br><b>📝 Resumo</b><br><br>Records simplificam a criação de classes que agrupam dados. Seus componentes definem campos privados e finais, construtor canônico, acessores e implementações padrão de` toString()`,` equals()`e`hashCode()`. É possível personalizar construtores e acessores para validar valores e proteger componentes mutáveis por meio de cópias defensivas. Records também podem implementar interfaces, participar de serialização segundo regras próprias e ser declarados localmente para representar dados intermediários com significado claro.<br><br><b>🏋️ Prática</b><br><br>Os exercícios abaixo são atividades didáticas suplementares, elaboradas a partir dos conceitos da fonte oficial. Não são exercícios originais da Oracle.<br><br>1. **Ponto:** declare` Point(int x, int y)`. Crie uma instância e utilize os acessores para imprimir as coordenadas.<br>2. **Comparação:** crie dois records` Point`com os mesmos valores. Compare-os com`equals()`e explique o resultado.<br>3. **Validação:** implemente`Range(int start, int end)`com um construtor compacto que rejeite intervalos em que`end`seja menor ou igual a`start`.<br>4. **Normalização:** crie um record com um componente numérico e utilize um construtor compacto para impedir que o valor armazenado seja negativo.<br>5. **Cópia defensiva:** crie um record que receba uma lista. Faça uma cópia não modificável no construtor e teste se uma alteração na lista original afeta o record.<br>6. **Acessor:** implemente um acessor personalizado que devolva uma cópia não modificável da lista.<br>7. **Construtor adicional:** crie um record com três componentes e um construtor alternativo que inicialize um deles com um valor padrão, delegando ao canônico.<br>8. **Record local:** dentro de um método, declare um record para representar o nome de um produto e sua quantidade. Explique por que esse tipo torna a intenção do código mais clara.<br><br><b>🔄 Revisão</b><br><br>Responda sem consultar o material:<br><br>1. Qual problema os records procuram reduzir em comparação com classes imutáveis tradicionais?<br>2. O que são os componentes de um record?<br>3. Quais elementos o compilador gera automaticamente?<br>4. Por que um record não pode estender outra classe?<br>5. Quais declarações de instância não são permitidas em um record?<br>6. Qual é a diferença entre construtor compacto e construtor canônico explícito?<br>7. Por que um construtor adicional precisa chamar o construtor canônico?<br>8. O que é uma cópia defensiva e em quais situações ela é necessária?<br>9. Por que um componente declarado como referência final ainda pode exigir proteção contra mutações?<br>10. O que acontece com o construtor canônico durante a desserialização?<br>11. Como um record local pode melhorar a legibilidade de uma operação com Streams?<br>12. Qual limitação o exemplo de maior quantidade de cidades possui?<br><br><b>✅ Checklist</b><br><br>- [ ] Consigo explicar o propósito dos records.<br>- [ ] Sei declarar um record com um ou mais componentes.<br>- [ ] Sei utilizar os acessores gerados.<br>- [ ] Entendo quais métodos o compilador gera automaticamente.<br>- [ ] Sei explicar por que um record é final e estende` java.lang.Record`.
    - [ ]  Identifico quais campos e inicializadores não são permitidos.
    - [ ]  Consigo escrever um construtor compacto com validação.
    - [ ]  Consigo escrever um construtor canônico explícito.
    - [ ]  Sei criar construtores adicionais que delegam ao canônico.
    - [ ]  Entendo quando e por que utilizar cópias defensivas.
    - [ ]  Sei explicar as regras de serialização e desserialização apresentadas.
    - [ ]  Consigo utilizar um record local para representar dados intermediários.

    **Fonte oficial:** Using Records to Model Immutable Data — Dev.java

    **Caminho na documentação oficial:** Learn Java → Getting to Know the Language → Object Oriented Programming → Using Records to Model Immutable Data.

    **Última atualização informada pela fonte:** 5 de janeiro de 2024.

    **Observação:** os conceitos e exemplos identificados como oficiais foram organizados a partir do material fornecido. Os exercícios práticos e as perguntas de revisão são materiais didáticos suplementares, não exercícios originais da Oracle.
     */
}
