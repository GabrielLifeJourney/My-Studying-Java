public class Aula009_notion {
    /*
        - **Aula 009 — When to Use Nested Classes, Local Classes, Anonymous Classes, and Lambda Expressions**

    **🎯 Objetivo**

    Compreender os critérios para escolher entre classes locais, classes anônimas, expressões lambda e classes aninhadas. Identificar as necessidades de implementação que justificam cada alternativa, considerando criação de instâncias, construtores, tipos nomeados, campos, métodos adicionais e acesso aos membros da classe envolvente.

    **📚 Conceitos**

    ### 1. Escolhendo a construção adequada

    As classes aninhadas, locais, anônimas e as expressões lambda podem ajudar a agrupar código relacionado, aumentar o encapsulamento e melhorar a legibilidade e a manutenção. Entretanto, cada construção atende a situações específicas.

    A escolha deve considerar o que a implementação realmente precisa:

    - **Classe local (local class):** utilize quando precisar criar mais de uma instância, acessar o construtor ou introduzir um novo tipo nomeado. Um tipo nomeado também é útil quando será necessário chamar métodos adicionais posteriormente.
    - **Classe anônima (anonymous class):** utilize quando precisar declarar campos ou métodos adicionais.
    - **Expressão lambda (lambda expression):** utilize para encapsular uma única unidade de comportamento que será passada a outro código. Também é adequada quando você precisa de uma instância simples de uma interface funcional e não precisa de construtor, tipo nomeado, campos ou métodos adicionais.
    - **Classe aninhada (nested class):** utilize quando os requisitos forem semelhantes aos de uma classe local, mas o tipo precisar estar disponível de maneira mais ampla e não houver necessidade de acessar variáveis locais ou parâmetros de métodos.
    - **Classe interna (inner class):** escolha uma classe aninhada não estática quando precisar acessar membros não públicos de uma instância da classe envolvente.
    - **Classe aninhada estática (static nested class):** escolha quando não precisar desse acesso à instância envolvente.

    ### 2. Quando utilizar uma classe local

    Uma classe local é apropriada quando a solução exige um tipo com nome, possibilidade de criar várias instâncias ou acesso explícito ao construtor.

    O ponto decisivo é a necessidade de uma classe identificável, em vez de apenas uma unidade de comportamento.

    ### 3. Quando utilizar uma classe anônima

    Uma classe anônima é indicada quando a implementação precisa declarar campos ou métodos adicionais.

    Ela é uma alternativa quando uma expressão lambda simples não atende às necessidades da implementação.

    ### 4. Quando utilizar uma expressão lambda

    Uma expressão lambda representa uma unidade de comportamento que pode ser transmitida para outro código.

    A fonte apresenta situações como:

    - Executar uma ação para cada elemento de uma coleção.
    - Executar uma ação quando um processo for concluído.
    - Executar uma ação quando um processo encontrar um erro.

    Use lambda também para criar uma instância simples de uma interface funcional, desde que não sejam necessários construtor, tipo nomeado, campos ou métodos adicionais.

    ### 5. Quando utilizar uma classe aninhada

    Uma classe aninhada é adequada quando os requisitos se aproximam dos de uma classe local, mas o tipo precisa ter disponibilidade mais ampla. Ela não deve depender de variáveis locais ou parâmetros de métodos.

    A escolha entre classe interna e classe aninhada estática depende do acesso necessário à instância envolvente:

    - **Não estática:** permite acessar membros não públicos da instância externa.
    - **Estática:** deve ser escolhida quando esse acesso não é necessário.

    **💡 Regra prática de decisão**

    | Necessidade | Escolha indicada |
    | --- | --- |
    | Mais de uma instância, construtor ou tipo nomeado local | Classe local |
    | Campos ou métodos adicionais em uma implementação sem nome | Classe anônima |
    | Uma única unidade de comportamento para passar a outro código | Lambda |
    | Tipo semelhante a uma classe local, mas com disponibilidade mais ampla | Classe aninhada |
    | Acesso aos membros não públicos da instância externa | Classe interna |
    | Não precisa acessar a instância externa | Classe aninhada estática |

    **🧠 O que memorizar**

    - A escolha depende dos requisitos concretos da implementação, não de preferência pessoal.
    - Classe local é indicada quando são necessários múltiplas instâncias, construtor ou tipo nomeado.
    - Classe anônima é indicada quando são necessários campos ou métodos adicionais.
    - Lambda é indicada para encapsular e transmitir uma unidade de comportamento ou criar uma instância simples de interface funcional.
    - Classe aninhada amplia a disponibilidade do tipo em comparação com uma classe local e não depende de variáveis locais ou parâmetros de métodos.
    - Classe interna acessa membros não públicos da instância envolvente.
    - Classe aninhada estática é apropriada quando esse acesso não é necessário.

    **💻 Exemplos de código**

    Os exemplos abaixo são **ilustrações didáticas complementares** para visualizar os critérios de escolha. Não são exemplos de código apresentados no trecho oficial fornecido.

    ### 1. Lambda: transmitir um comportamento

    ```java
    import java.util.List;

    public class Example {
        public static void main(String[] args) {
            List<String> names = List.of("Ana", "Bruno", "Carlos");

            names.forEach(name -> System.out.println(name));
        }
    }
    ```

    A lambda representa a ação executada para cada elemento da coleção.

    ### 2. Classe local: declarar um tipo com nome dentro de um método

    ```java
    public class Example {
        public void process() {
            class Counter {
                private int value;

                Counter(int initialValue) {
                    this.value = initialValue;
                }

                void increment() {
                    value++;
                }
            }

            Counter first = new Counter(0);
            Counter second = new Counter(10);

            first.increment();
            second.increment();
        }
    }
    ```

    A classe local tem nome, construtor e permite criar mais de uma instância.

    ### 3. Classe anônima: adicionar implementação e campo

    ```java
    interface Task {
        void execute();
    }

    public class Example {
        public static void main(String[] args) {
            Task task = new Task() {
                private final String description = "Backup";

                @Override
                public void execute() {
                    System.out.println(description);
                }

                void showDescription() {
                    System.out.println(description);
                }
            };

            task.execute();
        }
    }
    ```

    A implementação anônima declara um campo e um método adicional. O método adicional não faz parte do tipo declarado da variável `task`, portanto não pode ser chamado diretamente por essa referência.

    ### 4. Classe aninhada estática: tipo disponível como membro da classe

    ```java
    public class Computer {
        static class Processor {
            void start() {
                System.out.println("Processor started");
            }
        }
    }
    ```

    A classe `Processor` é um membro nomeado de `Computer` e não depende de uma instância externa de `Computer`.

    **🔎 Explicação**

    A diferença central entre essas opções está no tipo de estrutura exigida:

    1. Se você precisa transmitir apenas uma ação, uma lambda pode ser suficiente.
    2. Se precisa de uma implementação com campos ou métodos adicionais, considere uma classe anônima.
    3. Se precisa de um tipo local nomeado, de um construtor ou de várias instâncias, considere uma classe local.
    4. Se precisa que um tipo auxiliar tenha disponibilidade mais ampla, considere uma classe aninhada.
    5. Se esse tipo precisa acessar membros não públicos de uma instância externa, utilize uma classe interna não estática. Caso contrário, uma classe aninhada estática pode ser suficiente.

    Não escolha uma construção mais complexa sem que exista uma necessidade concreta que a justifique.

    **⚠️ Pontos de atenção**

    - Não confunda classe local com classe aninhada membro: a disponibilidade do tipo é um dos critérios de escolha apresentados pela fonte.
    - Não escolha lambda quando a implementação exigir construtor, tipo nomeado, campos ou métodos adicionais.
    - Não escolha classe anônima apenas por ser uma implementação sem nome; avalie se os campos ou métodos adicionais são realmente necessários.
    - Não confunda classe interna com classe aninhada estática: a primeira possui acesso à instância envolvente; a segunda não depende desse acesso.
    - A fonte apresenta critérios de escolha, não uma regra de que uma construção seja universalmente superior às demais.

    **📝 Resumo**

    - **Classe local:** quando precisa de nome, construtor ou múltiplas instâncias em um escopo local.
    - **Classe anônima:** quando precisa declarar campos ou métodos adicionais sem introduzir um tipo nomeado.
    - **Lambda:** quando precisa transmitir uma unidade de comportamento ou de uma instância simples de interface funcional.
    - **Classe aninhada:** quando precisa de um tipo com disponibilidade mais ampla que uma classe local.
    - **Classe interna:** quando precisa acessar membros não públicos da instância externa.
    - **Classe aninhada estática:** quando não precisa acessar a instância externa.

    **🏋️ Prática**

    As atividades a seguir são **exercícios didáticos suplementares**, elaborados a partir dos critérios apresentados pela fonte oficial.

    1. Você precisa executar uma ação para cada elemento de uma lista. Não precisa de campos, construtor ou métodos adicionais. Qual construção escolheria? Justifique.
    2. Você precisa criar duas instâncias de um tipo auxiliar dentro de um método e inicializá-las com valores diferentes. Qual construção atende melhor a esse requisito?
    3. Uma implementação precisa declarar um campo próprio e um método adicional, mas não precisa de um tipo nomeado. Qual alternativa deve ser considerada?
    4. Um tipo auxiliar precisa ser membro de outra classe, mas não precisa acessar os membros da instância externa. Qual forma de classe aninhada é adequada?
    5. Um tipo auxiliar precisa acessar um campo privado da instância externa. Qual forma de classe aninhada atende a esse requisito?

    **🔄 Revisão**

    Responda com suas próprias palavras:

    1. Quais são os critérios apresentados para escolher uma classe local?
    2. Em que situação uma classe anônima é indicada?
    3. Por que uma lambda é adequada para transmitir uma unidade de comportamento?
    4. Quais necessidades tornam uma lambda simples insuficiente?
    5. Qual é a diferença de disponibilidade entre uma classe local e uma classe aninhada?
    6. Quando uma classe interna é preferível a uma classe aninhada estática?
    7. Qual pergunta você deve fazer antes de escolher entre uma classe interna e uma classe aninhada estática?

    **✅ Checklist**

    - [ ]  Consigo explicar quando utilizar uma classe local.
    - [ ]  Sei identificar quando uma classe anônima é necessária.
    - [ ]  Consigo explicar o propósito de uma expressão lambda.
    - [ ]  Sei identificar quando uma lambda simples não atende aos requisitos.
    - [ ]  Entendo a diferença de disponibilidade entre classe local e classe aninhada.
    - [ ]  Sei quando escolher uma classe interna não estática.
    - [ ]  Sei quando escolher uma classe aninhada estática.
    - [ ]  Consigo justificar a escolha de cada construção com base nos requisitos.

    **Fonte oficial:** When to Use Nested Classes, Local Classes, Anonymous Classes, and Lambda Expressions — Dev.java

    **Caminho na documentação oficial:** Learn Java → Getting to Know the Language → Object Oriented Programming → Classes and Objects → When to Use Nested Classes, Local Classes, Anonymous Classes, and Lambda Expressions.

    **Última atualização informada pela fonte:** 14 de setembro de 2021.

    **Observação:** os critérios conceituais foram organizados a partir do conteúdo oficial fornecido. Os exemplos de código, atividades práticas e perguntas de revisão são materiais didáticos suplementares, não exemplos ou exercícios originais da Oracle.
     */
}
