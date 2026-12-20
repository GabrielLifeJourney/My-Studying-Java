public class Aula005_CreatingandUsingObjects_notion {
    /*
        - **Aula 005 — Creating and Using Objects**

    **🎯 Objetivo**

    Compreender o ciclo de vida básico de um objeto em Java: declarar uma variável de referência, criar e inicializar uma instância, acessar seus campos, chamar seus métodos e reconhecer quando um objeto se torna elegível para coleta de lixo.

    **📚 Conceitos**

    ### 1. O que são objetos?

    Programas Java normalmente criam vários objetos que interagem por meio de chamadas de métodos. Essas interações permitem realizar tarefas como construir interfaces gráficas, executar animações e trocar informações pela rede.

    A fonte utiliza duas classes:

    - `Point`, que representa um ponto com coordenadas `x` e `y`.
    - `Rectangle`, que possui uma origem do tipo `Point`, além de largura e altura.

    Exemplo original da fonte:

    ```java
    class Point {
        int x, y;

        Point(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    class Rectangle {
        Point origin;
        int height, width;

        Rectangle(Point origin, int height, int width) {
            this.origin = origin;
            this.height = height;
            this.width = width;
        }

        Rectangle(int height, int width) {
            this.origin = new Point(0, 0);
            this.height = height;
            this.width = width;
        }
    }

    Point origin = new Point(23, 94);
    Rectangle rectangle = new Rectangle(origin, 100, 200);

    IO.println("Width of rectangle: " + rectangle.width);
    IO.println("Height of rectangle: " + rectangle.height);
    ```

    Resultado apresentado:

    ```
    Width of rectangle: 200
    Height of rectangle: 100
    ```

    ### 2. As três partes da criação de um objeto

    Uma instrução como:

    ```java
    Point origin = new Point(23, 94);
    ```

    combina três operações:

    1. **Declaração:** `Point origin` declara uma variável capaz de referenciar um objeto do tipo `Point`.
    2. **Instanciação:** `new` cria uma nova instância e aloca memória para o objeto.
    3. **Inicialização:** a chamada ao construtor `Point(23, 94)` inicializa o objeto.

    Declarar uma variável de referência não cria, por si só, um objeto:

    ```java
    Point origin;
    ```

    Nesse momento, a variável ainda não recebeu uma referência válida para um objeto. É necessário atribuir um objeto antes de utilizá-la; caso contrário, o código não compila quando tenta acessar essa variável sem inicialização.

    ### 3. Instanciando uma classe com `new`

    O operador `new` instancia uma classe: aloca memória para um novo objeto, invoca seu construtor e retorna uma referência para a instância criada.

    A referência normalmente é armazenada em uma variável:

    ```java
    Point origin = new Point(23, 94);
    ```

    Mas também pode ser utilizada diretamente em uma expressão:

    ```java
    int x = new Point(23, 94).x;
    ```

    A expressão cria um objeto `Point` e acessa imediatamente seu campo `x`.

    **Terminologia:** instanciar uma classe significa criar um objeto, isto é, uma instância daquela classe.

    ### 4. Inicializando objetos e sobrecarregando construtores

    Um construtor possui o mesmo nome da classe e não declara tipo de retorno. Seus parâmetros recebem os valores utilizados para inicializar o objeto.

    Uma classe pode declarar vários construtores, desde que tenham assinaturas diferentes. O compilador diferencia as opções pela quantidade e pelos tipos dos parâmetros.

    Exemplo original da fonte, com quatro construtores:

    ```java
    class Point {
        int x, y;

        Point(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    class Rectangle {
        int width, height;
        Point origin;

        Rectangle() {
            origin = new Point(0, 0);
        }

        Rectangle(Point p) {
            this.origin = p;
        }

        Rectangle(int width, int height) {
            this.origin = new Point(0, 0);
            this.width = width;
            this.height = height;
        }

        Rectangle(Point origin, int width, int height) {
            this.origin = origin;
            this.width = width;
            this.height = height;
        }
    }
    ```

    Exemplos de seleção de construtores:

    ```java
    Point origin = new Point(10, 10);
    Rectangle first = new Rectangle(origin, 100, 200);
    Rectangle second = new Rectangle(50, 100);
    Rectangle third = new Rectangle();
    ```

    - `new Rectangle(origin, 100, 200)` seleciona o construtor que recebe um `Point` e dois `int`.
    - `new Rectangle(50, 100)` seleciona o construtor que recebe dois `int`.
    - `new Rectangle()` seleciona o construtor sem argumentos.

    No primeiro caso, o campo `origin` do retângulo recebe a referência que já aponta para o objeto `Point`. Portanto, existem duas referências para o mesmo objeto: a variável `origin` e o campo `first.origin`.

    **Construtor padrão:** se uma classe não declarar nenhum construtor, o compilador fornece um construtor sem argumentos, chamado construtor padrão. Ele chama o construtor sem argumentos da classe pai (ou de `Object`, quando não há outro pai). Se a classe declarar seus próprios construtores, não recebe automaticamente esse construtor padrão.

    ### 5. Acessando os campos de um objeto

    Dentro da própria classe, um campo pode ser acessado pelo nome simples, desde que não exista ambiguidade.

    Fora da classe, é necessário utilizar uma referência ao objeto, seguida do operador ponto e do nome do campo:

    ```java
    objectReference.fieldName
    ```

    Exemplo:

    ```java
    IO.println("Width of rectangle: " + rectangle.width);
    IO.println("Height of rectangle: " + rectangle.height);
    ```

    Cada instância possui sua própria cópia dos campos de instância. Assim, dois objetos `Rectangle` podem ter valores diferentes em `origin`, `width` e `height`.

    Também é possível acessar um campo usando uma expressão que retorne uma referência:

    ```java
    int height = new Rectangle().height;
    ```

    Essa instrução cria um objeto, lê seu campo `height` e não armazena a referência do objeto em uma variável. Depois que a expressão termina, não há uma referência mantida pelo programa para esse objeto.

    ### 6. Chamando métodos de um objeto

    Para chamar um método, utiliza-se uma referência ao objeto, o operador ponto, o nome do método e os argumentos entre parênteses:

    ```java
    objectReference.methodName(argumentList);
    objectReference.methodName();
    ```

    A fonte amplia a classe `Rectangle` com três métodos:

    - `area()`: calcula a área.
    - `move()`: altera a origem.
    - `print()`: exibe os dados do retângulo.

    Exemplo original da fonte:

    ```java
    class Point {
        int x, y;

        Point(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    class Rectangle {
        int width, height;
        Point origin;

        Rectangle(Point origin, int width, int height) {
            this.origin = origin;
            this.width = width;
            this.height = height;
        }

        Rectangle(int width, int height) {
            this.origin = new Point(0, 0);
            this.width = width;
            this.height = height;
        }

        int area() {
            return this.width * this.height;
        }

        void move(int dx, int dy) {
            this.origin.x += dx;
            this.origin.y += dy;
        }

        void print() {
            IO.println("Rectangle");
            IO.println("  origin x: " + origin.x);
            IO.println("  origin y: " + origin.y);
            IO.println("  width:    " + width);
            IO.println("  height:   " + height);
        }
    }

    Point origin = new Point(0, 0);
    Rectangle rectangle = new Rectangle(origin, 20, 10);
    rectangle.print();
    IO.println("Area: " + rectangle.area());
    IO.println("Moving rectangle");
    rectangle.move(5, 15);
    rectangle.print();
    IO.println("Area: " + rectangle.area());
    ```

    Resultado apresentado:

    ```
    Rectangle
      origin x: 0
      origin y: 0
      width:    20
      height:   10
    Area: 200
    Moving rectangle
    Rectangle
      origin x: 5
      origin y: 15
      width:    20
      height:   10
    Area: 200
    ```

    Um método também pode ser chamado diretamente sobre a referência retornada por `new`:

    ```java
    new Rectangle(100, 50).area();
    ```

    Quando o método retorna um valor, sua chamada pode fazer parte de uma expressão ou ter o resultado atribuído a uma variável:

    ```java
    int area = new Rectangle(100, 50).area();
    ```

    ### 7. Coletor de lixo (*Garbage Collector*)

    Java gerencia automaticamente a memória dos objetos. O ambiente de execução possui um coletor de lixo que libera a memória ocupada por objetos que já não são alcançáveis por referências do programa.

    Um objeto torna-se **elegível para coleta de lixo** quando não existem mais referências para ele.

    Isso pode acontecer, por exemplo, quando:

    - A variável que mantinha a referência sai de escopo.
    - A referência é explicitamente descartada, atribuindo-se `null` à variável.
    - Todas as referências existentes para o mesmo objeto deixam de existir.

    Um objeto pode ter várias referências. Portanto, descartar apenas uma delas não torna o objeto elegível se outras referências ainda apontarem para ele.

    O coletor executa automaticamente quando a JVM determina que é apropriado. Tornar-se elegível para coleta não significa que a memória será liberada imediatamente.

    **🧠 O que memorizar**

    - Declarar uma variável de referência não cria um objeto.
    - `new` instancia o objeto e retorna uma referência.
    - O construtor inicializa a nova instância.
    - Construtores sobrecarregados precisam ter assinaturas diferentes.
    - O construtor padrão só é fornecido automaticamente quando a classe não declara nenhum construtor.
    - O operador ponto (`.`) permite acessar campos e chamar métodos por meio de uma referência.
    - Cada objeto possui seus próprios campos de instância.
    - Duas referências podem apontar para o mesmo objeto.
    - Java possui coleta automática de lixo; objetos sem referências são elegíveis para coleta, mas não necessariamente coletados imediatamente.

    **💻 Exemplos de código**

    Exemplo didático complementar — observe a diferença entre criar duas instâncias e manter duas referências para a mesma instância:

    ```java
    Point firstPoint = new Point(2, 3);
    Point secondPoint = new Point(2, 3);

    Point anotherReference = firstPoint;
    ```

    - `firstPoint` e `secondPoint` referenciam objetos distintos.
    - `firstPoint` e `anotherReference` referenciam o mesmo objeto.

    **🔎 Explicação**

    O ponto central desta aula é distinguir três coisas: a classe, o objeto e a variável de referência.

    A classe define a estrutura e o comportamento. O objeto é a instância criada a partir dessa definição. A variável de referência permite acessar essa instância.

    A expressão `new Rectangle(100, 50)` cria um objeto e devolve uma referência. Essa referência pode ser guardada em uma variável ou utilizada imediatamente para acessar um campo ou chamar um método.

    Quando duas referências apontam para o mesmo objeto, ambas permitem observar ou modificar aquela mesma instância. Já duas instâncias da mesma classe possuem seus próprios campos de instância.

    Por fim, o coletor de lixo cuida da memória dos objetos que não podem mais ser alcançados pelo programa. O programador não precisa destruir manualmente esses objetos.

    **⚠️ Pontos de atenção**

    - Não confunda declaração de referência com instanciação: `Point origin;` não equivale a `new Point(...)`.
    - Não tente acessar campos ou chamar métodos por uma referência que ainda não aponta para um objeto.
    - Não confunda construtor com método: construtores têm o nome da classe e não possuem tipo de retorno.
    - Não confunda construtor sem argumentos com construtor padrão: o padrão é fornecido pelo compilador somente quando nenhum construtor foi declarado.
    - Não presuma que dois nomes de referência representam dois objetos diferentes.
    - Não presuma que um objeto elegível para coleta será removido imediatamente.
    - A página da Oracle apresenta, em um exemplo de saída, a linha `rectangle origin y = rectangle.origin.x`; isso parece ser um erro tipográfico no exemplo, pois a coordenada y deveria ser lida do campo `y`. O exemplo posterior da própria página utiliza `origin.y`.

    **📝 Resumo**

    O ciclo básico de utilização de objetos em Java envolve declarar uma referência, criar uma instância com `new`, inicializá-la por meio de um construtor e utilizar a referência para acessar campos ou chamar métodos. Uma instância pode ser compartilhada por várias referências. Quando nenhuma referência permanece, o objeto torna-se elegível para a coleta automática de lixo.

    **🏋️ Prática**

    Atividades didáticas suplementares — não são exercícios originais da Oracle.

    1. Crie uma classe `Point` com os campos `x` e `y`, além de um construtor que inicialize os dois campos.
    2. Crie uma classe `Rectangle` com os campos `origin`, `width` e `height`.
    3. Implemente dois construtores para `Rectangle`: um que receba largura e altura e outro que receba também um objeto `Point`.
    4. Crie dois retângulos com dimensões diferentes e imprima os campos de cada um.
    5. Implemente um método `area()` que retorne largura multiplicada pela altura.
    6. Crie uma segunda variável de referência apontando para o mesmo objeto `Point` e explique o que as duas referências compartilham.
    7. Explique por que declarar `Point point;` não é suficiente para acessar `point.x`.

    **🔄 Revisão**

    Responda sem consultar o material:

    1. Quais são as três partes presentes em uma instrução como `Point origin = new Point(23, 94);`?
    2. Qual é a diferença entre declarar uma variável de referência e instanciar um objeto?
    3. O que o operador `new` retorna?
    4. Como o compilador escolhe qual construtor sobrecarregado será chamado?
    5. Em que condição o compilador fornece um construtor padrão?
    6. Como um código externo à classe acessa um campo de instância?
    7. Qual é a diferença entre duas referências para o mesmo objeto e duas instâncias distintas?
    8. Quando um objeto se torna elegível para coleta de lixo?
    9. A elegibilidade para coleta significa que o objeto será removido imediatamente? Explique.

    **Explique com suas próprias palavras:** descreva o caminho entre declarar uma variável de referência, criar um objeto, utilizar seus campos e métodos e, por fim, o objeto tornar-se elegível para coleta de lixo.

    **✅ Checklist**

    - [ ]  Diferencio classe, objeto e variável de referência.
    - [ ]  Sei explicar declaração, instanciação e inicialização.
    - [ ]  Sei utilizar `new` para criar objetos.
    - [ ]  Reconheço um construtor e diferencio-o de um método.
    - [ ]  Compreendo a sobrecarga de construtores.
    - [ ]  Sei quando o compilador fornece o construtor padrão.
    - [ ]  Consigo acessar campos e chamar métodos por uma referência.
    - [ ]  Diferencio referências para o mesmo objeto de referências para objetos distintos.
    - [ ]  Compreendo quando um objeto se torna elegível para coleta de lixo.
    - [ ]  Implementei e testei os exercícios.
    - [ ]  Consigo explicar os conceitos com minhas próprias palavras.

    ---

    **Fonte oficial:** Oracle — Creating and Using Objects

    **Caminho na documentação oficial:** Learn Java → Getting to Know the Language → Object Oriented Programming → Classes and Objects → Creating and Using Objects.

    **Última atualização informada pela fonte:** 5 de janeiro de 2024.

    **Observação:** os conceitos e exemplos identificados como originais foram organizados a partir do conteúdo oficial fornecido. As atividades práticas e perguntas de revisão são materiais didáticos suplementares, não exercícios originais da Oracle.
     */
}
