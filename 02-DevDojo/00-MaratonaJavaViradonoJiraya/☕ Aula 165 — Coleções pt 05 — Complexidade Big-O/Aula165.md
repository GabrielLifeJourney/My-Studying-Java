# Aula 165 — Coleções pt 05 — Complexidade Big-O

## 📌 Informações da aula

- **Curso:** Maratona Java Virado no Jiraya
- **Canal:** DevDojo
- **Linguagem:** Java
- **Módulo:** Coleções
- **Duração:** 8min25s
- **Tipo:** Teórica e conceitual
- **Vídeo:** [Assistir à aula](https://www.youtube.com/watch?v=NxuGmdGBDdk)

---

## 🎯 1. Objetivo

Compreender a organização do Java Collections Framework,
as diferenças entre coleções ordenadas e classificadas
e a complexidade algorítmica das estruturas de dados.

Aprender a selecionar uma coleção considerando:

- Desempenho.
- Inserção de elementos.
- Remoção de elementos.
- Busca de elementos.
- Acesso por índice.
- Ordem de iteração.
- Permissão de elementos duplicados.

---

## 📚 2. Conceitos fundamentais

### 2.1 — O que são coleções?

> ⏱️ TIMESTAMP: 00:00

Coleções são estruturas utilizadas para armazenar,
organizar e manipular grupos de elementos.

O Java Collections Framework disponibiliza interfaces,
classes e algoritmos para trabalhar com esses dados.

Exemplos de estruturas:

- ArrayList
- LinkedList
- HashSet
- TreeSet
- HashMap
- TreeMap
- ArrayDeque
- PriorityQueue

Cada estrutura possui características e finalidades
específicas.

Não existe uma coleção que seja superior a todas
as outras em todas as operações.

### 2.2 — Ordered: ordem definida

Uma estrutura ordered possui uma ordem de iteração
definida.

Por exemplo, uma ArrayList mantém os elementos
organizados de acordo com suas posições.

```text
Índice:      0        1        2

          +-------+-------+-------+
          | Carlos|  Ana  | Bruno |
          +-------+-------+-------+
```

A ordem não precisa ser alfabética ou numérica.

O importante é que exista uma sequência definida
para os elementos.

### 2.3 — Sorted: classificação

> ⏱️ TIMESTAMP: 01:03

Uma estrutura sorted mantém seus elementos ou chaves
classificados segundo um critério.

Esse critério pode ser:

- Ordem natural.
- Ordem alfabética.
- Ordem numérica.
- Um comparador personalizado.

Exemplo:

```text
Entrada:

Carlos, Ana, Bruno

Classificação alfabética:

Ana, Bruno, Carlos
```

Estruturas como TreeSet e TreeMap utilizam critérios
de classificação.

### 2.4 — Estruturas sem ordem garantida

Complemento técnico.

Nem todas as coleções possuem ordem de iteração
garantida.

HashSet e HashMap, por exemplo, não garantem uma
ordem específica de iteração.

Uma ordem observada durante a execução não deve
ser interpretada como uma garantia da API.

### 2.5 — Comparação entre as categorias

| Característica | Ordered | Sorted | Ordem não garantida |
|---|---|---|---|
| Ordem de iteração definida | Sim | Sim | Não |
| Classificação automática | Não necessariamente | Sim | Não |
| Exemplo | ArrayList | TreeSet | HashSet |

Toda estrutura sorted possui uma ordem definida
por seu critério de classificação.

Entretanto, nem toda estrutura ordered é sorted.

---

## 🏗️ 3. Java Collections Framework

> ⏱️ TIMESTAMP: 02:07

O Java Collections Framework é um conjunto de
interfaces, implementações e algoritmos destinados
à manipulação de grupos de objetos.

### 3.1 — Hierarquia simplificada

Diagrama didático reconstruído com base na aula.

Não representa a hierarquia completa do Java.

```text
                         Iterable
                            |
                        Collection
                            |
           +----------------+----------------+
           |                |                |
          List             Set             Queue
           |                |                |
      +----+----+      +----+----+      +----+---------+
      |         |      |         |      |              |
  ArrayList LinkedList HashSet SortedSet Deque   PriorityQueue
                                 |       |
                            NavigableSet |
                                 |       |
                              TreeSet    |
                                    +----+------+
                                    |           |
                               ArrayDeque   LinkedList
```

LinkedList implementa tanto List quanto Deque.

A hierarquia acima apresenta apenas algumas
das interfaces e implementações disponíveis.

### 3.2 — Hierarquia de Map

Map pertence ao Java Collections Framework,
mas não estende a interface Collection.

```text
                       Map
                        |
          +-------------+-------------+
          |             |             |
       HashMap       Hashtable     SortedMap
          |                           |
     LinkedHashMap               NavigableMap
                                      |
                                   TreeMap
```

Map trabalha com associações entre chaves e valores.

Exemplo conceitual:

```text
+---------+-----------+
| Chave   | Valor     |
+---------+-----------+
| 101     | Gabriel   |
| 102     | Ana       |
| 103     | Carlos    |
+---------+-----------+
```

### 3.3 — Diferença entre List, Set, Queue e Map

| Interface | Finalidade |
|---|---|
| List | Sequência de elementos com acesso por posição. |
| Set | Conjunto sem elementos duplicados. |
| Queue | Elementos organizados para processamento. |
| Deque | Inserção e remoção nas duas extremidades. |
| Map | Associação entre chaves e valores. |

---

## 🧠 4. O que memorizar

| Conceito | Definição |
|---|---|
| Collection | Interface que representa grupos de elementos. |
| Collections | Classe utilitária para operações sobre coleções. |
| List | Coleção que admite duplicatas e possui posições. |
| Set | Coleção que não admite elementos duplicados. |
| Map | Estrutura de associação entre chaves e valores. |
| Ordered | Estrutura com ordem de iteração definida. |
| Sorted | Estrutura classificada segundo um critério. |
| Big-O | Notação de limite superior assintótico. |
| Coesão | Grau de relação entre as responsabilidades de um componente. |
| Acoplamento | Grau de dependência entre componentes. |

---

## 🔗 5. Programação orientada a interfaces

> ⏱️ TIMESTAMP: 03:03

O professor destaca que as coleções Java são
organizadas por interfaces e implementações.

Uma interface define um contrato.

Uma classe concreta fornece uma implementação
desse contrato.

```text
                  Interface
                     List
                       |
          +------------+------------+
          |                         |
      ArrayList                 LinkedList
```

### 5.1 — Declaração utilizando uma classe concreta

Trecho independente:

```java
ArrayList<String> nomes = new ArrayList<>();
```

### 5.2 — Declaração utilizando uma interface

Trecho independente:

```java
List<String> nomes = new ArrayList<>();
```

Nesse segundo exemplo, a variável utiliza
a interface List como tipo de referência.

Isso permite trabalhar com o contrato da interface,
reduzindo a dependência de uma implementação específica.

### 5.3 — Substituindo a implementação

Trecho independente:

```java
List<String> nomes = new LinkedList<>();
```

O tipo da referência continua sendo List,
mas a implementação foi alterada.

Essa substituição exige atenção às diferenças
de desempenho e comportamento entre as classes.

Os exemplos pressupõem os imports correspondentes
do pacote java.util.

---

## 📐 6. Complexidade Big-O

> ⏱️ TIMESTAMP: 03:03–04:06

Big-O é uma notação matemática utilizada para
representar um limite superior assintótico
do crescimento do custo de um algoritmo.

Ela permite analisar como o custo computacional
cresce conforme aumenta o tamanho da entrada.

A variável n normalmente representa a quantidade
de elementos processados.

Big-O pode ser utilizada para analisar:

- Complexidade temporal.
- Complexidade espacial.

### 6.1 — Complexidade temporal

Representa o crescimento do custo de execução
de um algoritmo.

Não representa necessariamente o tempo exato
em segundos ou milissegundos.

### 6.2 — Complexidade espacial

Representa o crescimento da quantidade de memória
utilizada por um algoritmo.

Complemento técnico:

É necessário distinguir memória total utilizada
de memória auxiliar utilizada pelo algoritmo.

### 6.3 — Big-O não é um benchmark

O tempo real de execução também depende de:

- Processador.
- Memória.
- Implementação.
- JVM.
- Características dos dados.
- Custo das operações individuais.

Big-O analisa o comportamento de crescimento,
não a duração absoluta da execução.

---

## 📊 7. Principais complexidades

| Notação | Nome | Exemplo |
|---|---|---|
| O(1) | Constante | Acesso por índice em array. |
| O(log n) | Logarítmica | Busca binária em array ordenado. |
| O(n) | Linear | Busca sequencial. |
| O(n log n) | Linearítmica | Merge Sort. |
| O(n²) | Quadrática | Comparação de todos os pares. |
| O(2^n) | Exponencial | Enumeração de subconjuntos. |
| O(n!) | Fatorial | Enumeração de permutações. |

As duas últimas complexidades são complementos
para contextualização.

### 7.1 — Comparação matemática

Valores ilustrativos das funções de crescimento,
utilizando logaritmo de base 2.

| Complexidade | n = 16 | n = 256 | n = 1024 |
|---|---:|---:|---:|
| 1 | 1 | 1 | 1 |
| log₂ n | 4 | 8 | 10 |
| n | 16 | 256 | 1024 |
| n log₂ n | 64 | 2048 | 10240 |
| n² | 256 | 65536 | 1048576 |

Esses números representam valores matemáticos
das funções, não medições reais de desempenho.

### 7.2 — Representação gráfica conceitual

```text
Custo
  ^
  |
  |                             / O(n²)
  |                            /
  |                           /
  |                   _______/ O(n log n)
  |              ____/
  |         ____/_____________ O(n)
  |     ___/
  |  __/______________________ O(log n)
  |___________________________ O(1)
  |
  +------------------------------------> n

          Tamanho da entrada
```

Ilustração qualitativa, sem escala matemática.

### 7.3 — Ordem de crescimento

Para valores suficientemente grandes de n:

```text
O(1)
  |
O(log n)
  |
O(n)
  |
O(n log n)
  |
O(n²)
  |
O(2^n)
  |
O(n!)

Menor crescimento
        |
        v
Maior crescimento
```

---

## ⚡ 8. Complexidade constante — O(1)

Uma operação apresenta complexidade constante
quando seu custo permanece limitado por uma constante
independentemente do tamanho da entrada.

### Exemplo em Java

Trecho independente para utilização dentro de main:

```java
int[] numeros = {10, 20, 30, 40, 50};

System.out.println(numeros[3]);
```

Resultado esperado:

```text
40
```

Representação:

```text
Índice:   0    1    2    3    4

        [10] [20] [30] [40] [50]
                        ^
                        |
                  Acesso direto
```

Não é necessário percorrer os índices anteriores
para acessar a posição desejada.

Complexidade do acesso:

```text
O(1)
```

O(1) não significa execução instantânea.

---

## 🔍 9. Complexidade linear — O(n)

Uma operação apresenta crescimento linear quando
seu custo cresce proporcionalmente à quantidade
de elementos processados.

### Exemplo em Java

Trecho independente para utilização dentro de main:

```java
int[] numeros = {10, 20, 30, 40, 50};

for (int numero : numeros) {
    System.out.println(numero);
}
```

Resultado esperado:

```text
10
20
30
40
50
```

Representação:

```text
[10] -> [20] -> [30] -> [40] -> [50]

Cada elemento é visitado uma vez.
```

Considerando custo constante por iteração,
a complexidade temporal é O(n).

### Busca sequencial

Trecho independente:

```java
int[] numeros = {10, 20, 30, 40, 50};
int procurado = 50;

for (int numero : numeros) {
    if (numero == procurado) {
        System.out.println("Encontrado");
        break;
    }
}
```

No pior caso, todos os elementos precisam
ser examinados.

Complexidade no pior caso:

```text
O(n)
```

---

## 🧮 10. Complexidade logarítmica — O(log n)

Uma operação apresenta crescimento logarítmico
quando reduz repetidamente o espaço de busca
por um fator constante.

Um exemplo clássico é a busca binária.

### Representação conceitual

```text
16 elementos
      |
      v
 8 elementos
      |
      v
 4 elementos
      |
      v
 2 elementos
      |
      v
 1 elemento
```

A busca binária exige dados classificados
segundo um critério compatível com a busca.

### Exemplo complementar em Java

Trecho independente para utilização dentro de main,
com import java.util.Arrays:

```java
int[] numeros = {10, 20, 30, 40, 50, 60, 70};

int indice = Arrays.binarySearch(numeros, 60);

System.out.println(indice);
```

Resultado esperado:

```text
5
```

Complexidade temporal no pior caso:

```text
O(log n)
```

---

## 🔄 11. Complexidade quadrática — O(n²)

Uma operação apresenta crescimento quadrático
quando seu custo cresce proporcionalmente
ao quadrado da quantidade de elementos.

### Exemplo complementar

Trecho independente para utilização dentro de main:

```java
int[] numeros = {1, 2, 3};

for (int i : numeros) {
    for (int j : numeros) {
        System.out.println(i + " - " + j);
    }
}
```

Resultado esperado:

```text
1 - 1
1 - 2
1 - 3
2 - 1
2 - 2
2 - 3
3 - 1
3 - 2
3 - 3
```

Representação:

```text
          1      2      3
       +------+------+------+
    1  | 1,1  | 1,2  | 1,3  |
       +------+------+------+
    2  | 2,1  | 2,2  | 2,3  |
       +------+------+------+
    3  | 3,1  | 3,2  | 3,3  |
       +------+------+------+

3 x 3 = 9 iterações
```

Complexidade temporal:

```text
O(n²)
```

Dois laços aninhados não implicam automaticamente
complexidade quadrática.

É necessário analisar os limites e o comportamento
de cada laço.

---

## 📈 12. Complexidade O(n log n)

Essa complexidade é encontrada em diversos
algoritmos eficientes de classificação.

Exemplo clássico: Merge Sort.

Representação simplificada da divisão:

```text
          [8, 3, 5, 1]
                |
        +-------+-------+
        |               |
      [8, 3]          [5, 1]
        |               |
      +---+           +---+
      |   |           |   |
     [8] [3]         [5] [1]
      |   |           |   |
      +---+           +---+
        |               |
      [3, 8]          [1, 5]
        |               |
        +-------+-------+
                |
          [1, 3, 5, 8]
```

O Merge Sort possui complexidade temporal
O(n log n) no pior caso em sua forma convencional.

---

## 🧪 13. Melhor caso, caso médio e pior caso

Complemento técnico.

Big-O não significa obrigatoriamente pior caso.

É possível analisar diferentes cenários.

### Melhor caso

Representa uma situação favorável.

Exemplo: encontrar o elemento procurado na primeira
posição de uma busca sequencial.

```text
Buscar: 10

[10] [20] [30] [40] [50]
  ^
  |
Encontrado imediatamente
```

Complexidade do melhor caso: O(1).

### Caso médio

Representa o custo esperado segundo hipóteses
sobre as entradas e seu comportamento.

### Pior caso

Representa o maior custo entre as entradas
consideradas de determinado tamanho.

```text
Buscar: 50

[10] [20] [30] [40] [50]
  X    X    X    X    OK
```

Complexidade do pior caso: O(n).

### Complexidade amortizada

Analisa o custo distribuído ao longo de uma
sequência de operações.

Exemplo: adicionar elementos ao final de ArrayList.

Normalmente, a inserção ao final possui custo
constante, mas ocasionalmente o array interno
precisa ser redimensionado.

```text
Capacidade disponível:

[10] [20] [  ] [  ]

Adicionar 30:

[10] [20] [30] [  ]

Quando a capacidade acaba:

[10] [20] [30] [40]
          |
          v
Redimensionamento e cópia
          |
          v
[10] [20] [30] [40] [50] [  ] ...
```

A inserção ao final possui custo O(1) amortizado.

Uma inserção individual que exige redimensionamento
pode possuir custo O(n).

---

## 🏎️ 14. Complexidade das coleções Java

> ⏱️ TIMESTAMP: 04:06–06:20

Os custos apresentados abaixo são complementos
técnicos para comparação das estruturas.

Pressupõem custos usuais de comparação, igualdade
e cálculo de hash.

### 14.1 — ArrayList

| Operação | Complexidade |
|---|---|
| get(index) | O(1) |
| set(index, elemento) | O(1) |
| contains(elemento) | O(n), pior caso |
| add(elemento) ao final | O(1), amortizado |
| add(index, elemento) | O(n), pior caso |
| remove(index) | O(n), pior caso |
| remove(objeto) | O(n), pior caso |

### 14.2 — LinkedList

| Operação | Complexidade |
|---|---|
| get(index) | O(n), pior caso |
| contains(elemento) | O(n), pior caso |
| addFirst(elemento) | O(1) |
| addLast(elemento) | O(1) |
| removeFirst() | O(1) |
| removeLast() | O(1) |
| add(index, elemento) | O(n), pior caso |
| remove(objeto) | O(n), pior caso |

Inserções e remoções em uma posição já localizada
podem ser constantes.

Localizar essa posição pode exigir uma busca linear.

### 14.3 — HashSet

| Operação | Complexidade |
|---|---|
| add(elemento) | O(1), médio |
| contains(elemento) | O(1), médio |
| remove(elemento) | O(1), médio |
| get(index) | Não disponível |

Esses custos médios pressupõem distribuição
adequada dos hashes.

### 14.4 — TreeSet

| Operação | Complexidade |
|---|---|
| add(elemento) | O(log n) |
| contains(elemento) | O(log n) |
| remove(elemento) | O(log n) |
| get(index) | Não disponível |

TreeSet mantém os elementos classificados
por ordem natural ou comparador.

### 14.5 — HashMap

| Operação | Complexidade |
|---|---|
| put(chave, valor) | O(1), médio |
| get(chave) | O(1), médio |
| containsKey(chave) | O(1), médio |
| containsValue(valor) | O(n), pior caso |
| remove(chave) | O(1), médio |

### 14.6 — TreeMap

| Operação | Complexidade |
|---|---|
| put(chave, valor) | O(log n) |
| get(chave) | O(log n) |
| containsKey(chave) | O(log n) |
| remove(chave) | O(log n) |

TreeMap mantém as chaves classificadas.

### 14.7 — ArrayDeque

| Operação | Complexidade |
|---|---|
| addFirst(elemento) | O(1), amortizado |
| addLast(elemento) | O(1), amortizado |
| removeFirst() | O(1) |
| removeLast() | O(1) |
| contains(elemento) | O(n), pior caso |

### 14.8 — PriorityQueue

| Operação | Complexidade |
|---|---|
| offer(elemento) | O(log n) |
| poll() | O(log n) |
| peek() | O(1) |
| contains(elemento) | O(n) |
| remove(objeto) | O(n) |

PriorityQueue organiza o elemento da cabeça
segundo um critério de prioridade.

Sua iteração não garante que todos os elementos
sejam apresentados em ordem classificada.

---

## ⚔️ 15. ArrayList versus HashSet

> ⏱️ TIMESTAMP: 05:09–07:20

O professor utiliza a operação contains()
para demonstrar diferenças de desempenho.

### 15.1 — Busca em ArrayList

```text
Buscar: Gabriel

[Ana] [Carlos] [Bruno] [Gabriel]
   X      X       X        OK
```

ArrayList pode precisar comparar todos os elementos.

Complexidade no pior caso:

```text
O(n)
```

### 15.2 — Busca em HashSet

```text
Buscar: Gabriel
        |
        v
    hashCode()
        |
        v
      Bucket
        |
        v
Verificação dos candidatos
        |
        v
     Resultado
```

HashSet utiliza hashing para localizar candidatos.

Complexidade média, sob distribuição adequada:

```text
O(1)
```

### 15.3 — Comparação

| Característica | ArrayList | HashSet |
|---|---|---|
| Permite duplicatas | Sim | Não |
| Acesso por índice | Sim | Não |
| Ordem de iteração | Definida | Não garantida |
| contains() | O(n), pior caso | O(1), médio |
| Utiliza hashing para localizar elementos | Não | Sim |

### 15.4 — Elementos duplicados

Imagine dez nomes, dos quais exatamente dois
são iguais entre si e os demais são distintos.

```text
ArrayList:

[Ana]
[Bruno]
[Carlos]
[Daniel]
[Eduardo]
[Felipe]
[Gabriel]
[Helena]
[Igor]
[Gabriel]

Total: 10 elementos
```

Representação dos elementos únicos:

```text
HashSet:

Ana
Bruno
Carlos
Daniel
Eduardo
Felipe
Gabriel
Helena
Igor

Total: 9 elementos
```

A sequência apresentada acima é ilustrativa.

HashSet não garante essa ordem de iteração.

---

## 💻 16. Exemplos complementares em Java

A aula original é conceitual e utiliza diagramas.

Os exemplos seguintes foram elaborados como
complementos didáticos.

Cada classe pública deve ser salva em seu próprio
arquivo Java caso seja utilizada para execução.

### 16.1 — Comparando List e Set

Arquivo: CollectionComparisonTest.java

```java
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class CollectionComparisonTest {

    public static void main(String[] args) {

        List<String> nomes = new ArrayList<>();

        nomes.add("Gabriel");
        nomes.add("Ana");
        nomes.add("Carlos");
        nomes.add("Gabriel");

        Set<String> nomesUnicos = new HashSet<>(nomes);

        System.out.println("List: " + nomes.size());
        System.out.println("Set: " + nomesUnicos.size());

        System.out.println(
                nomes.contains("Gabriel")
        );

        System.out.println(
                nomesUnicos.contains("Gabriel")
        );
    }
}
```

Resultado esperado:

```text
List: 4
Set: 3
true
true
```

A lista permite a repetição de Gabriel.

O conjunto mantém apenas um elemento logicamente
igual a Gabriel.

### 16.2 — Comparando ordem e classificação

Arquivo: CollectionOrderTest.java

```java
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class CollectionOrderTest {

    public static void main(String[] args) {

        List<String> nomes = new ArrayList<>(
                Arrays.asList(
                        "Carlos",
                        "Ana",
                        "Bruno"
                )
        );

        Set<String> classificados =
                new TreeSet<>(nomes);

        System.out.println(nomes);
        System.out.println(classificados);
    }
}
```

Resultado esperado:

```text
[Carlos, Ana, Bruno]
[Ana, Bruno, Carlos]
```

ArrayList mantém a sequência definida pelas posições.

TreeSet classifica os elementos pela ordem natural
das strings.

### 16.3 — Acesso por índice

Arquivo: ArrayListAccessTest.java

```java
import java.util.ArrayList;
import java.util.List;

public class ArrayListAccessTest {

    public static void main(String[] args) {

        List<String> nomes = new ArrayList<>();

        nomes.add("Ana");
        nomes.add("Bruno");
        nomes.add("Gabriel");

        System.out.println(nomes.get(2));
    }
}
```

Resultado esperado:

```text
Gabriel
```

A implementação ArrayList permite acesso por
índice em tempo constante.

---

## 🧰 17. Collection versus Collections

> ⏱️ TIMESTAMP: 07:20

Collection e Collections possuem nomes semelhantes,
mas representam conceitos diferentes.

### 17.1 — Collection

É uma interface do pacote java.util.

Representa um contrato para grupos de elementos.

```text
             Collection
                  |
        +---------+---------+
        |         |         |
       List      Set       Queue
```

### 17.2 — Collections

É uma classe utilitária do pacote java.util.

Disponibiliza métodos estáticos para trabalhar
com coleções.

Exemplos:

| Método | Finalidade |
|---|---|
| Collections.sort() | Classificar uma lista. |
| Collections.reverse() | Inverter a ordem de uma lista. |
| Collections.shuffle() | Embaralhar uma lista. |
| Collections.min() | Encontrar o menor elemento. |
| Collections.max() | Encontrar o maior elemento. |
| Collections.frequency() | Contar ocorrências de um elemento. |

### 17.3 — Exemplo complementar

Arquivo: CollectionsUtilTest.java

```java
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class CollectionsUtilTest {

    public static void main(String[] args) {

        List<Integer> numeros = new ArrayList<>(
                Arrays.asList(30, 10, 20)
        );

        Collections.sort(numeros);

        System.out.println(numeros);
        System.out.println(Collections.min(numeros));
        System.out.println(Collections.max(numeros));
    }
}
```

Resultado esperado:

```text
[10, 20, 30]
10
30
```

### 17.4 — Comparação definitiva

| Collection | Collections |
|---|---|
| Interface | Classe utilitária |
| Define contratos | Disponibiliza métodos estáticos |
| Representa grupos de elementos | Manipula coleções |
| List e Set são subinterfaces | Não é uma coleção de elementos |

---

## 🧒 18. Explicação ELI5

Imagine que você precisa organizar livros.

### ArrayList

É semelhante a uma estante numerada.

```text
Posição 0 -> Livro A
Posição 1 -> Livro B
Posição 2 -> Livro C
```

Você consegue acessar diretamente uma posição.

Entretanto, procurar um livro pelo nome pode
exigir verificar vários livros.

### HashSet

É semelhante a um sistema que utiliza etiquetas
para localizar livros.

```text
Nome do livro
      |
      v
Código de localização
      |
      v
Compartimento
      |
      v
Verificação do livro
```

A busca pode ser mais eficiente, mas o conjunto
não permite elementos logicamente duplicados.

### TreeSet

É semelhante a uma estante que mantém os livros
classificados alfabeticamente.

### Big-O

Imagine que sua biblioteca cresce de dez para
milhões de livros.

Big-O ajuda a compreender como o trabalho necessário
para encontrar um livro cresce junto com a biblioteca.

---

## 🏢 19. Aplicação no desenvolvimento backend

Complemento técnico para contextualização profissional.

### 19.1 — Seleção de estruturas

| Necessidade | Estrutura candidata |
|---|---|
| Acesso frequente por índice | ArrayList |
| Eliminar duplicatas | HashSet |
| Consultar existência sem exigir ordem | HashSet |
| Manter elementos classificados | TreeSet |
| Associar identificadores a objetos | HashMap |
| Manter chaves classificadas | TreeMap |
| Processar elementos pelas extremidades | ArrayDeque |
| Processar elementos por prioridade | PriorityQueue |

### 19.2 — Exemplo de sistema backend

```text
                 API REST
                    |
                    v
             Camada de serviço
                    |
          +---------+---------+
          |         |         |
          v         v         v
      ArrayList  HashSet   HashMap
          |         |         |
      Resultados  Valores   Objetos
      em ordem    únicos    por chave
```

### 19.3 — Exemplo de escolha inadequada

Um sistema precisa verificar frequentemente
se determinado identificador já existe.

Utilizar uma ArrayList pode exigir buscas lineares.

Um HashSet pode ser mais adequado quando:

- Não existem requisitos de duplicidade.
- Não é necessário acesso por índice.
- Não é necessária uma ordem de iteração específica.

A escolha deve considerar os requisitos reais
e, quando necessário, medições de desempenho.

Coleções em memória não substituem automaticamente
bancos de dados, índices persistentes ou caches
distribuídos.

---

## ⚠️ 20. Pontos de atenção

### Erro 01 — Acreditar que Big-O mede segundos

Big-O descreve crescimento assintótico,
não o tempo absoluto de execução.

### Erro 02 — Acreditar que O(1) é instantâneo

Uma operação constante ainda possui custo.

### Erro 03 — Acreditar que HashSet sempre é melhor

HashSet não oferece acesso por índice
nem permite elementos duplicados.

### Erro 04 — Confundir ordered com sorted

Uma sequência definida não precisa estar
classificada alfabeticamente ou numericamente.

### Erro 05 — Acreditar que toda coleção possui ordem

HashSet e HashMap não garantem ordem de iteração.

### Erro 06 — Afirmar que Map estende Collection

Map pertence ao Collections Framework,
mas possui uma hierarquia separada.

### Erro 07 — Confundir Collection com Collections

Collection é uma interface.

Collections é uma classe utilitária.

### Erro 08 — Acreditar que LinkedList sempre insere mais rápido

O custo depende da operação e da necessidade
de localizar a posição.

### Erro 09 — Acreditar que HashSet.contains() sempre é O(1)

O desempenho médio depende da distribuição
adequada dos hashes.

Colisões e outras condições podem aumentar o custo.

### Erro 10 — Ignorar equals() e hashCode()

Estruturas baseadas em hashing dependem de
implementações compatíveis desses métodos.

Esse conteúdo foi estudado nas aulas 161 a 164.

### Erro 11 — Confundir pior caso com custo amortizado

ArrayList.add() ao final possui custo O(1)
amortizado, mas uma inserção individual pode
exigir redimensionamento e cópia.

---

## 📝 21. Resumo

```text
                JAVA COLLECTIONS FRAMEWORK
                            |
          +-----------------+-----------------+
          |                                   |
      Collection                             Map
          |                                   |
    +-----+-----+                      +------+------+
    |     |     |                      |             |
   List  Set  Queue                 HashMap       TreeMap
    |     |     |
    |     |   Processamento
    |     |
    |   Elementos únicos
    |
  Sequência de elementos
```

```text
                   COMPLEXIDADE BIG-O
                            |
       +----------+---------+---------+----------+
       |          |         |         |          |
      O(1)     O(log n)    O(n)   O(n log n)   O(n²)
       |          |         |         |          |
   Constante Logarítmica Linear Linearítmica Quadrática
```

A seleção de uma coleção depende de suas
características, responsabilidades e complexidade
das operações necessárias.

---

## 🏋️ 22. Exercícios resolvidos

### Exercício 01

Qual é a complexidade do acesso por índice
em uma ArrayList?

**Resposta:**

O(1), pois a implementação permite acesso direto
à posição do array interno.

### Exercício 02

Qual é a complexidade de contains() em ArrayList?

**Resposta:**

O(n) no pior caso, pois pode ser necessário
examinar todos os elementos.

### Exercício 03

Qual é a complexidade média de contains()
em HashSet?

**Resposta:**

O(1), considerando distribuição adequada
dos hashes.

### Exercício 04

Uma ArrayList possui dez elementos.

Exatamente dois são iguais entre si e todos
os demais são distintos.

Quantos elementos existirão após a conversão
para HashSet?

**Resposta:**

```text
10 - 1 = 9 elementos
```

O elemento duplicado não será mantido
como um novo elemento distinto.

### Exercício 05

Qual estrutura utilizar para armazenar elementos
únicos e classificados?

**Resposta:**

TreeSet, considerando que seu critério de
comparação seja adequado ao requisito.

### Exercício 06

Qual estrutura utilizar para associar o ID
de um usuário aos seus dados?

**Resposta:**

HashMap, quando não houver necessidade
de classificação ou ordem de iteração.

### Exercício 07

Qual é a complexidade do seguinte trecho?

```java
for (int i = 0; i < n; i++) {
    System.out.println(i);
}
```

**Resposta:**

O(n), considerando custo constante por iteração.

O trecho é independente e pressupõe que n
seja um inteiro não negativo previamente definido.

### Exercício 08

Qual é a complexidade do seguinte trecho?

```java
for (int i = 0; i < n; i++) {
    for (int j = 0; j < n; j++) {
        System.out.println(i + " - " + j);
    }
}
```

**Resposta:**

O(n²), considerando custo constante por iteração.

O corpo interno é executado n vezes para cada
uma das n iterações externas.

### Exercício 09

Map implementa Collection?

**Resposta:**

Não. Map possui uma hierarquia separada
dentro do Java Collections Framework.

### Exercício 10

Qual é a diferença entre Collection e Collections?

**Resposta:**

Collection é uma interface que representa
grupos de elementos.

Collections é uma classe utilitária que fornece
métodos estáticos para manipular coleções.

### Exercício 11

Uma operação O(1) sempre será mais rápida
que uma operação O(n)?

**Resposta:**

Não necessariamente.

Big-O descreve crescimento assintótico.
Para entradas pequenas, constantes e outros
custos podem influenciar o desempenho real.

### Exercício 12

Qual estrutura permite elementos duplicados
e acesso por índice?

**Resposta:**

ArrayList é uma implementação adequada
da interface List para esses requisitos.

---

## 🔄 23. Revisão — Perguntas e respostas

### 1. O que é o Java Collections Framework?

É um conjunto de interfaces, implementações
e algoritmos para manipulação de grupos de objetos.

### 2. O que significa ordered?

Significa que existe uma ordem de iteração definida.

### 3. O que significa sorted?

Significa que os elementos ou chaves são
classificados segundo um critério.

### 4. Toda coleção ordered é sorted?

Não. Uma ArrayList pode possuir uma sequência
definida sem estar classificada.

### 5. HashSet garante ordem de iteração?

Não.

### 6. O que é Big-O?

É uma notação matemática que representa um limite
superior assintótico de crescimento de uma função.

### 7. Big-O mede o tempo em segundos?

Não. Representa o crescimento do custo.

### 8. O que significa O(1)?

Complexidade constante em relação ao tamanho
da entrada.

### 9. O que significa O(n)?

Complexidade linear.

### 10. O que significa O(log n)?

Complexidade logarítmica.

### 11. O que significa O(n log n)?

Complexidade linearítmica.

### 12. O que significa O(n²)?

Complexidade quadrática.

### 13. O que representa n?

Normalmente, o tamanho da entrada analisada.

### 14. Big-O representa obrigatoriamente o pior caso?

Não. A notação pode ser aplicada a diferentes
cenários de análise.

### 15. Qual é a complexidade de ArrayList.get()?

O(1).

### 16. Qual é a complexidade de ArrayList.contains()?

O(n) no pior caso.

### 17. Qual é a complexidade média de HashSet.contains()?

O(1), sob condições adequadas de hashing.

### 18. HashSet permite elementos duplicados?

Não admite elementos considerados iguais
segundo seu critério de igualdade.

### 19. List permite elementos duplicados?

Sim, o contrato de List admite duplicatas.

### 20. HashSet permite acesso por índice?

Não.

### 21. Qual é a finalidade de Map?

Associar chaves a valores.

### 22. Map pertence ao Collections Framework?

Sim.

### 23. Map estende Collection?

Não.

### 24. O que é Collections?

Uma classe utilitária que disponibiliza métodos
estáticos para manipulação de coleções.

### 25. Por que programar orientado a interfaces?

Para trabalhar com contratos e reduzir
a dependência de implementações concretas.

### 26. O que é complexidade amortizada?

É a análise do custo distribuído ao longo
de uma sequência de operações.

### 27. Qual é o custo amortizado de adicionar
um elemento ao final de ArrayList?

O(1).

### 28. Qual é a relação entre hashing e HashSet?

HashSet utiliza hashing para localizar candidatos
e depende da consistência de equals() e hashCode().

### 29. Qual é a melhor coleção Java?

Não existe uma coleção universalmente superior.

A escolha depende das operações, dos requisitos
e das características dos dados.

### 30. Qual é o principal ensinamento desta aula?

Selecionar estruturas de dados considerando
suas responsabilidades, comportamento e custo
computacional.

---

## 🗺️ 24. Mapa mental

```text
                      COLEÇÕES JAVA
                            |
        +-------------------+-------------------+
        |                   |                   |
    ORGANIZAÇÃO          ESTRUTURAS         DESEMPENHO
        |                   |                   |
   +----+----+         +----+----+        +-----+-----+
   |         |         |         |        |           |
Ordered    Sorted     List      Set     Tempo       Espaço
                       |         |        |
                   ArrayList  HashSet   Big-O
                       |         |        |
                   LinkedList TreeSet    O(1)
                                          |
                                       O(log n)
                                          |
                                         O(n)
                                          |
                                      O(n log n)
                                          |
                                        O(n²)

                  ESCOLHA DA ESTRUTURA
                            |
          +-----------------+-----------------+
          |                 |                 |
        Busca            Inserção          Remoção
          |                 |                 |
          +-----------------+-----------------+
                            |
                    Requisitos do sistema
```

---

## 📊 25. Comparação entre as aulas anteriores

| Aula | Conteúdo |
|---|---|
| 161 | Fundamentos de equals(). |
| 162 | Implementação de equals(). |
| 163 | Fundamentos de hashCode() e colisões. |
| 164 | Implementação de hashCode(). |
| 165 | Collections Framework e complexidade Big-O. |

Representação da progressão conceitual:

```text
Igualdade lógica
       |
       v
    equals()
       |
       v
   hashCode()
       |
       v
    Hashing
       |
       v
   Coleções Java
       |
       v
 Complexidade Big-O
       |
       v
Escolha de estruturas
```

---

## ✅ 26. Checklist de aprendizagem

- [ ] Compreendo o Java Collections Framework.
- [ ] Distingo Collection de Collections.
- [ ] Sei explicar a interface List.
- [ ] Sei explicar a interface Set.
- [ ] Sei explicar a interface Map.
- [ ] Compreendo a finalidade de Queue.
- [ ] Distingo ordered de sorted.
- [ ] Identifico estruturas sem ordem garantida.
- [ ] Compreendo o conceito de Big-O.
- [ ] Distingo complexidade temporal de espacial.
- [ ] Sei explicar O(1).
- [ ] Sei explicar O(log n).
- [ ] Sei explicar O(n).
- [ ] Sei explicar O(n log n).
- [ ] Sei explicar O(n²).
- [ ] Distingo melhor caso, caso médio e pior caso.
- [ ] Compreendo complexidade amortizada.
- [ ] Sei comparar ArrayList e HashSet.
- [ ] Compreendo a relação com equals() e hashCode().
- [ ] Consigo selecionar estruturas conforme os requisitos.
- [ ] Consigo responder às revisões sem consultar o material.

---

## 📖 27. Referências

### Material original

- [DevDojo — Aula 165](https://www.youtube.com/watch?v=NxuGmdGBDdk)

### Documentação técnica complementar

- [Java 8 — Collection](https://docs.oracle.com/javase/8/docs/api/java/util/Collection.html)
- [Java 8 — Collections](https://docs.oracle.com/javase/8/docs/api/java/util/Collections.html)
- [Java 8 — List](https://docs.oracle.com/javase/8/docs/api/java/util/List.html)
- [Java 8 — Set](https://docs.oracle.com/javase/8/docs/api/java/util/Set.html)
- [Java 8 — Map](https://docs.oracle.com/javase/8/docs/api/java/util/Map.html)
- [Java 8 — ArrayList](https://docs.oracle.com/javase/8/docs/api/java/util/ArrayList.html)
- [Java 8 — LinkedList](https://docs.oracle.com/javase/8/docs/api/java/util/LinkedList.html)
- [Java 8 — HashSet](https://docs.oracle.com/javase/8/docs/api/java/util/HashSet.html)
- [Java 8 — TreeSet](https://docs.oracle.com/javase/8/docs/api/java/util/TreeSet.html)
- [Java 8 — HashMap](https://docs.oracle.com/javase/8/docs/api/java/util/HashMap.html)
- [Java 8 — TreeMap](https://docs.oracle.com/javase/8/docs/api/java/util/TreeMap.html)
- [Java 8 — ArrayDeque](https://docs.oracle.com/javase/8/docs/api/java/util/ArrayDeque.html)
- [Java 8 — PriorityQueue](https://docs.oracle.com/javase/8/docs/api/java/util/PriorityQueue.html)
- [Big-O Cheat Sheet](https://www.bigocheatsheet.com/)

---

## 📌 Encerramento

A Aula 165 apresenta os fundamentos necessários
para compreender as diferenças entre as estruturas
do Java Collections Framework.

A aula original possui caráter conceitual,
utilizando diagramas e comparações de complexidade.

Os diagramas desta documentação são reconstruções
didáticas baseadas na transcrição.

Os exemplos Java, exercícios resolvidos e aplicações
backend são complementos técnicos.

Os resultados apresentados são resultados esperados,
não evidências de testes executados.

---

**Autor dos estudos:** Gabriel

**Curso:** Maratona Java Virado no Jiraya — DevDojo

**Módulo:** Coleções

**Aula:** 165 — Complexidade Big-O
