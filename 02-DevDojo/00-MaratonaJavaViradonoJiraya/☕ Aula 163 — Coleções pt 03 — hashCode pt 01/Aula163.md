# Aula 163 — Coleções pt 03 — hashCode pt 01

## 📌 Informações da aula

- **Curso:** Maratona Java Virado no Jiraya
- **Canal:** DevDojo
- **Linguagem:** Java
- **Módulo:** Coleções
- **Duração:** 6min27s
- **Tipo:** Teórica e conceitual
- **Vídeo:** [Assistir à aula](https://www.youtube.com/watch?v=Q4fgk7i0GG4)

---

## 🎯 1. Objetivo

Compreender o funcionamento do hashing, a finalidade do
método `hashCode()`, a organização por buckets, as colisões
e a relação entre `equals()` e `hashCode()` nas coleções Java.

---

## 📚 2. Conceitos fundamentais

### 2.1 — O que é hashCode()?

`hashCode()` é um método definido na classe `Object`
que retorna um número inteiro do tipo `int`.

Sua finalidade é fornecer um código hash associado ao
objeto, auxiliando estruturas de dados baseadas em hashing
na organização e localização de elementos.

Assinatura do método:

```java
public int hashCode()
```

Coleções e estruturas que utilizam hashing:

- HashMap
- HashSet
- Hashtable
- LinkedHashMap
- LinkedHashSet

O código hash não representa necessariamente:

- Um identificador único.
- Um endereço de memória.
- Um índice de array.

### 2.2 — O problema da busca sequencial

> ⏱️ TIMESTAMP: 00:00–01:05

Imagine um array não ordenado contendo milhões de nomes.

Para encontrar determinado nome, uma busca sequencial
pode precisar percorrer todos os elementos.

```text
Buscar: Dirk

[ Bob ] [ Alex ] [ Maria ] [ João ] [ Dirk ]
    X       X        X        X        OK

Resultado: elemento encontrado na quinta comparação.
```

A complexidade temporal no pior caso é O(n).

Quanto maior a quantidade de elementos, maior poderá
ser o custo da busca.

O hashing procura reduzir esse custo direcionando
a busca para uma região específica da estrutura.

### 2.3 — O que é hashing?

Hashing é uma técnica que utiliza uma função para
transformar uma entrada em um valor hash.

```text
         OBJETO
            |
            v
      FUNÇÃO HASH
            |
            v
       CÓDIGO HASH
            |
            v
    SELEÇÃO DO BUCKET
            |
            v
   LOCALIZAÇÃO DOS CANDIDATOS
```

O código hash não é necessariamente o índice físico
do bucket. A estrutura determina esse índice conforme
sua implementação e capacidade.

### 2.4 — O que é um bucket?

> ⏱️ TIMESTAMP: 03:19

Um bucket é um compartimento interno de uma estrutura
de dados baseada em hashing.

Ele pode armazenar candidatos que precisam ser
examinados durante uma operação de busca.

### 2.5 — O que é uma colisão?

> ⏱️ TIMESTAMP: 04:23

Uma colisão de hash acontece quando entradas distintas
produzem o mesmo código hash.

Colisões são permitidas e não representam,
necessariamente, um erro de implementação.

Uma boa função hash procura distribuir os elementos
adequadamente, reduzindo colisões desnecessárias.

---

## 🧠 3. O que memorizar

| Conceito | Definição |
|---|---|
| Hash | Valor produzido por uma função hash. |
| hashCode() | Método Java que retorna um código hash inteiro. |
| Hashing | Técnica de organização e localização por hash. |
| Bucket | Compartimento de uma estrutura baseada em hash. |
| Colisão | Mesmo hash produzido por entradas distintas. |
| equals() | Método que verifica igualdade lógica. |
| O(n) | Complexidade linear. |
| O(1) | Complexidade constante. |

Regra fundamental:

> Objetos iguais devem possuir hashes iguais.
> Objetos com hashes iguais não são necessariamente iguais.

---

## 💻 4. Exemplos conceituais da aula

> ⏱️ TIMESTAMP: 01:56

O professor utiliza uma função hash simplificada,
associando cada letra do alfabeto a um número.

### 4.1 — Tabela de valores

| Letra | Valor | Letra | Valor |
|---|---:|---|---:|
| A | 1 | N | 14 |
| B | 2 | O | 15 |
| C | 3 | P | 16 |
| D | 4 | Q | 17 |
| E | 5 | R | 18 |
| F | 6 | S | 19 |
| G | 7 | T | 20 |
| H | 8 | U | 21 |
| I | 9 | V | 22 |
| J | 10 | W | 23 |
| K | 11 | X | 24 |
| L | 12 | Y | 25 |
| M | 13 | Z | 26 |

### 4.2 — Calculando o hash de Alex

```text
A = 1
L = 12
E = 5
X = 24

Hash = 1 + 12 + 5 + 24
Hash = 42
```

### 4.3 — Calculando o hash de Bob

```text
B = 2
O = 15
B = 2

Hash = 2 + 15 + 2
Hash = 19
```

### 4.4 — Calculando o hash de Dirk

```text
D = 4
I = 9
R = 18
K = 11

Hash = 4 + 9 + 18 + 11
Hash = 42
```

### 4.5 — Resultado dos cálculos

| Nome | Hash ilustrativo |
|---|---:|
| Alex | 42 |
| Bob | 19 |
| Dirk | 42 |

Alex e Dirk possuem o mesmo hash ilustrativo,
apesar de serem nomes diferentes.

Isso caracteriza uma colisão.

**Atenção:** essa função é exclusivamente didática.
Ela não representa o algoritmo real de
`String.hashCode()` utilizado pelo Java.

---

## 🔎 5. Explicação detalhada

### 5.1 — Organização por buckets

Representação simplificada da analogia apresentada
na aula:

```text
+-------------------------+
| Hash 19                 |
|                         |
| Bob                     |
+-------------------------+

+-------------------------+
| Hash 42                 |
|                         |
| Alex                    |
| Dirk                    |
+-------------------------+
```

Os números representam hashes ilustrativos,
não necessariamente índices reais dos buckets.

### 5.2 — Como uma busca funciona?

Imagine que precisamos localizar Dirk.

```text
            Buscar Dirk
                 |
                 v
            Função hash
                 |
                 v
              Hash 42
                 |
                 v
        +-------------------+
        | Alex     Dirk     |
        +-------------------+
            |        |
          false     true
                     |
                     v
                Encontrado
```

Fluxo conceitual:

1. A estrutura obtém o hash do elemento procurado.
2. Determina o bucket correspondente.
3. Examina os candidatos relevantes.
4. Verifica identidade ou igualdade lógica.
5. Localiza o elemento correspondente, caso exista.

### 5.3 — Diferença entre equals() e hashCode()

| equals() | hashCode() |
|---|---|
| Verifica igualdade lógica. | Fornece um código hash. |
| Retorna boolean. | Retorna int. |
| Distingue objetos. | Auxilia na localização. |
| Define critérios de igualdade. | Deve respeitar esses critérios. |

### 5.4 — Analogia ELI5

Imagine uma biblioteca com milhares de livros.

Em vez de procurar um livro em todas as prateleiras,
você recebe uma indicação da prateleira onde ele pode estar.

- hashCode(): ajuda a identificar a prateleira.
- Bucket: representa a prateleira.
- Colisão: livros diferentes na mesma prateleira.
- equals(): ajuda a identificar o livro correto.

Essa analogia simplifica o funcionamento das
estruturas de dados baseadas em hashing.

---

## 📐 6. Contrato entre equals() e hashCode()

> ⏱️ TIMESTAMP: 05:48

O professor destaca que os métodos devem trabalhar
de maneira compatível.

As regras abaixo complementam a explicação com
o contrato definido pela classe Object.

### Regra 01 — Objetos iguais possuem hashes iguais

```text
a.equals(b) == true

Portanto:

a.hashCode() == b.hashCode()
```

### Regra 02 — Hashes iguais não garantem igualdade

```text
a.hashCode() == b.hashCode()

Não implica necessariamente:

a.equals(b) == true
```

### Regra 03 — Hashes diferentes indicam desigualdade

Se dois objetos possuem códigos hash diferentes,
eles não podem ser iguais segundo equals(),
desde que o contrato esteja sendo respeitado.

### Regra 04 — Consistência

Chamadas repetidas de hashCode() sobre o mesmo objeto
devem retornar o mesmo valor durante uma execução,
desde que as informações utilizadas nas comparações
de equals() não sejam modificadas.

O código hash não precisa permanecer igual entre
diferentes execuções da aplicação.

### Tabela de possibilidades

| equals() | Hashes iguais? | Situação |
|---|---|---|
| true | Sim | Válida |
| false | Sim | Válida: colisão |
| false | Não | Válida |
| true | Não | Violação do contrato |

---

## 🖥️ 7. Exemplos práticos em Java

Os exemplos desta seção são complementos didáticos.
Não representam uma reprodução literal do código
do professor.

Cada classe pública deve ser salva em seu próprio
arquivo Java caso seja utilizada para execução.

### 7.1 — Simulando a função hash da aula

Arquivo: HashDidaticoTest.java

```java
public class HashDidaticoTest {

    public static int calcularHash(String nome) {
        int soma = 0;

        for (char letra : nome.toCharArray()) {
            soma += Character.toUpperCase(letra) - 'A' + 1;
        }

        return soma;
    }

    public static void main(String[] args) {
        System.out.println(calcularHash("Alex"));
        System.out.println(calcularHash("Bob"));
        System.out.println(calcularHash("Dirk"));
    }
}
```

Resultado esperado:

```text
42
19
42
```

A função pressupõe entradas compostas exclusivamente
por letras ASCII de A até Z.

### 7.2 — Utilizando o hashCode() real do Java

Arquivo: HashCodeTest.java

```java
public class HashCodeTest {

    public static void main(String[] args) {
        String nome1 = "Alex";
        String nome2 = "Bob";
        String nome3 = "Dirk";

        System.out.println(nome1.hashCode());
        System.out.println(nome2.hashCode());
        System.out.println(nome3.hashCode());
    }
}
```

Resultado esperado:

```text
2043454
66965
2130650
```

O algoritmo de String.hashCode() considera a posição
dos caracteres e utiliza uma fórmula baseada em 31.

Fórmula conceitual:

```text
hash = 31 * hashAnterior + caractere
```

O cálculo começa com zero e utiliza a aritmética
do tipo int do Java.

### 7.3 — Demonstrando uma colisão real

Arquivo: HashCollisionTest.java

```java
public class HashCollisionTest {

    public static void main(String[] args) {
        String texto1 = "Aa";
        String texto2 = "BB";

        System.out.println(texto1.hashCode());
        System.out.println(texto2.hashCode());
        System.out.println(texto1.equals(texto2));
    }
}
```

Resultado esperado:

```text
2112
2112
false
```

Cálculo de "Aa":

```text
31 * 65 + 97 = 2112
```

Cálculo de "BB":

```text
31 * 66 + 66 = 2112
```

Representação visual:

```text
       "Aa"                   "BB"
         |                      |
         v                      v
    hashCode()             hashCode()
         |                      |
         v                      v
        2112                   2112
         |                      |
         +----------+-----------+
                    |
                    v
             MESMO HASH
                    |
                    v
          "Aa".equals("BB")
                    |
                    v
                  false
```

Conclusão: as duas strings possuem o mesmo código
hash, mas não são logicamente iguais.

---

## ⚡ 8. Complexidade e desempenho

Complemento técnico.

| Operação | Complexidade |
|---|---|
| Busca sequencial em array não ordenado | O(n) no pior caso |
| Acesso direto a um índice de array | O(1) |
| Busca em HashMap com boa distribuição | O(1) em média |
| Busca em HashSet com boa distribuição | O(1) em média |

### Representação conceitual

```text
Busca linear:

10 elementos         -> até 10 comparações
1.000 elementos      -> até 1.000 comparações
1.000.000 elementos  -> até 1.000.000 comparações

Hashing com distribuição adequada:

Código hash
    |
    v
Bucket correspondente
    |
    v
Verificação dos candidatos
```

O desempenho depende da distribuição dos hashes,
da quantidade de colisões e da implementação.

O(1) não significa execução instantânea.
Significa complexidade constante em relação
ao tamanho da entrada, nas condições consideradas.

---

## 🏗️ 9. Aplicação no desenvolvimento backend

Complemento técnico para contextualização profissional.

| Estrutura | Aplicação |
|---|---|
| HashMap | Associação entre chaves e valores. |
| HashSet | Armazenamento de elementos únicos. |
| LinkedHashMap | Associação com ordem de iteração definida. |
| LinkedHashSet | Elementos únicos com ordem de inserção. |

Exemplos de aplicação:

- Localização de usuários por identificador.
- Organização de produtos por código.
- Eliminação de elementos duplicados.
- Agrupamento de informações.
- Implementação de caches em memória.
- Verificação da existência de registros em memória.

### Exemplo conceitual de um sistema backend

```text
           REQUISIÇÃO
                |
                v
         ID DO USUÁRIO
                |
                v
            HashMap
                |
                v
        Localização da chave
                |
                v
         Dados do usuário
```

Essas estruturas não substituem automaticamente
bancos de dados, índices persistentes ou caches
distribuídos.

---

## ⚠️ 10. Pontos de atenção

### Erro 01 — Acreditar que hashCode() é único

Incorreto. Objetos diferentes podem produzir
o mesmo código hash.

### Erro 02 — Confundir hash com endereço de memória

O contrato de hashCode() não exige que seu resultado
represente um endereço de memória.

### Erro 03 — Comparar objetos apenas pelo hash

Trecho independente e conceitualmente incorreto:

```java
boolean iguais = a.hashCode() == b.hashCode();
```

Hashes iguais não comprovam igualdade lógica.

Comparação adequada, considerando uma referência
a não nula e uma implementação correta:

```java
boolean iguais = a.equals(b);
```

### Erro 04 — Sobrescrever equals() sem hashCode()

Isso pode violar o contrato entre os métodos e
provocar comportamentos incorretos em estruturas
baseadas em hashing.

### Erro 05 — Acreditar que hashing elimina colisões

Colisões são possíveis porque hashCode() retorna
um int, que possui uma quantidade finita de valores.

### Erro 06 — Confundir hashing com criptografia

hashCode() não fornece garantias criptográficas.

Não deve ser utilizado como mecanismo de proteção
de senhas ou informações sensíveis.

### Erro 07 — Modificar atributos de uma chave

Alterar atributos utilizados por equals() e hashCode()
enquanto um objeto é utilizado como chave de uma
estrutura baseada em hash pode comprometer sua
localização.

### Erro 08 — Acreditar que equals() sempre será chamado

A execução de equals() depende da implementação
da estrutura e dos candidatos encontrados.

---

## 📝 11. Resumo

```text
hashCode()
    |
    +-- Retorna int
    |
    +-- Auxilia na localização
    |
    +-- Pode produzir colisões
    |
    +-- Deve respeitar o contrato de equals()

equals()
    |
    +-- Retorna boolean
    |
    +-- Verifica igualdade lógica
    |
    +-- Distingue candidatos com hashes iguais
```

O hashing permite organizar elementos de maneira
a favorecer operações de busca.

O método hashCode() fornece um código hash, enquanto
equals() determina a igualdade lógica entre objetos.

Ambos devem respeitar seus respectivos contratos.

---

## 🏋️ 12. Exercícios resolvidos

### Exercício 01

Calcule o hash ilustrativo da palavra JAVA.

**Resposta:**

```text
J = 10
A = 1
V = 22
A = 1

10 + 1 + 22 + 1 = 34
```

### Exercício 02

Calcule o hash ilustrativo de ABC e CBA.

**Resposta:**

```text
ABC = 1 + 2 + 3 = 6
CBA = 3 + 2 + 1 = 6
```

Existe uma colisão nessa função didática.

### Exercício 03

Dois objetos possuem hashCode() igual a 500.
Isso comprova que são iguais?

**Resposta:**

Não. É necessário verificar a igualdade lógica,
pois objetos diferentes podem possuir hashes iguais.

### Exercício 04

Dois objetos são iguais segundo equals(), mas possuem
códigos hash diferentes. A implementação está correta?

**Resposta:**

Não. Essa situação viola o contrato entre os métodos.

### Exercício 05

Qual será o resultado esperado?

Trecho independente para execução dentro de main:

```java
String a = "Aa";
String b = "BB";

System.out.println(a.hashCode() == b.hashCode());
System.out.println(a.equals(b));
```

**Resposta:**

```text
true
false
```

Existe uma colisão real de hash entre as strings.

### Exercício 06

Um objeto possui hashCode() igual a -500.
Esse resultado é permitido?

**Resposta:**

Sim. hashCode() retorna um int, que pode assumir
valores negativos, positivos ou zero.

### Exercício 07

Por que uma função que retorna sempre 1 pode
prejudicar o desempenho de uma coleção?

**Resposta:**

Porque todos os objetos terão o mesmo código hash,
aumentando a concentração de candidatos e reduzindo
a eficiência da distribuição.

Uma função constante pode respeitar o contrato de
hashCode(), mas apresentar desempenho inadequado.

---

## 🔄 13. Revisão — Perguntas e respostas

### 1. O que é hashCode()?

É um método da classe Object que retorna um código
hash inteiro associado ao objeto.

### 2. Qual é sua finalidade?

Auxiliar estruturas baseadas em hashing na organização
e localização de elementos.

### 3. O que é hashing?

É uma técnica que transforma entradas em códigos hash
para auxiliar a organização e localização de informações.

### 4. O que é um bucket?

É um compartimento interno de uma estrutura de dados
baseada em hashing.

### 5. O que é uma colisão?

É a ocorrência de um mesmo código hash para entradas
distintas.

### 6. Objetos diferentes podem possuir hashes iguais?

Sim. Colisões são permitidas pelo contrato.

### 7. Objetos iguais podem possuir hashes diferentes?

Não, desde que equals() e hashCode() respeitem
seus contratos.

### 8. Qual é a diferença entre equals() e hashCode()?

equals() verifica igualdade lógica e retorna boolean.

hashCode() fornece um código hash e retorna int.

### 9. Por que devemos sobrescrever os dois métodos?

Para manter a compatibilidade entre a igualdade lógica
e os códigos hash utilizados pelas coleções.

### 10. O que acontece quando existe uma colisão?

A estrutura examina os candidatos relevantes e
utiliza verificações de identidade ou igualdade
lógica, conforme sua implementação.

### 11. HashCode é um identificador único?

Não. Objetos logicamente diferentes podem compartilhar
o mesmo código hash.

### 12. Por que uma boa função hash melhora o desempenho?

Porque distribui adequadamente os elementos, reduzindo
a concentração de candidatos nos mesmos buckets.

### 13. Qual é a complexidade média de busca em HashMap?

O(1), considerando uma distribuição adequada dos hashes
e as condições previstas pela implementação.

### 14. HashCode pode retornar números negativos?

Sim. Seu retorno é do tipo int.

### 15. HashCode é uma função criptográfica?

Não. Seu contrato não oferece garantias criptográficas.

### 16. O código hash é necessariamente o índice do bucket?

Não. A estrutura determina o índice conforme sua
implementação e capacidade.

### 17. O hash ilustrativo da aula é o algoritmo real do Java?

Não. A soma dos valores das letras é apenas uma
analogia utilizada para explicar hashing.

### 18. Qual é a principal regra desta aula?

Objetos iguais segundo equals() devem possuir
o mesmo hashCode().

Entretanto, objetos com hashes iguais não são
necessariamente iguais.

---

## 🗺️ 14. Mapa mental

```text
                    COLEÇÕES JAVA
                          |
                       HASHING
                          |
          +---------------+---------------+
          |               |               |
      hashCode()        BUCKET         equals()
          |               |               |
       Retorna         Organiza         Verifica
         int          candidatos       igualdade
          |               |               |
          +---------------+---------------+
                          |
                       COLISÕES
                          |
                Objetos diferentes
                com o mesmo hash
                          |
                          v
                 CONTRATO ENTRE
              equals() E hashCode()
```

---

## ✅ 15. Checklist de aprendizagem

- [ ] Compreendo o conceito de hashing.
- [ ] Sei explicar o método hashCode().
- [ ] Compreendo o funcionamento dos buckets.
- [ ] Sei identificar colisões.
- [ ] Distingo hash de igualdade lógica.
- [ ] Compreendo o contrato entre equals() e hashCode().
- [ ] Sei interpretar os exemplos Java.
- [ ] Compreendo a complexidade média das buscas.
- [ ] Distingo hashing de criptografia.
- [ ] Sei explicar a analogia utilizada pelo professor.
- [ ] Consigo responder às perguntas sem consultar o material.
- [ ] Estou preparado para estudar a implementação de hashCode().

---

## 📖 16. Referências

### Material original

- [DevDojo — Aula 163](https://www.youtube.com/watch?v=Q4fgk7i0GG4)

### Documentação técnica complementar

- [Java 8 — Object](https://docs.oracle.com/javase/8/docs/api/java/lang/Object.html)
- [Java 8 — String](https://docs.oracle.com/javase/8/docs/api/java/lang/String.html)
- [Java 8 — HashMap](https://docs.oracle.com/javase/8/docs/api/java/util/HashMap.html)
- [Java 8 — HashSet](https://docs.oracle.com/javase/8/docs/api/java/util/HashSet.html)

---

## 📌 Encerramento

A Aula 163 apresenta os fundamentos conceituais
de hashing e hashCode().

Os exemplos Java desta documentação são complementares
e seus resultados são esperados, não resultados de
testes executados nesta documentação.

A implementação de hashCode() na classe Smartphone
será abordada na próxima aula.

**Próxima aula:** 164 — Coleções pt 04 — hashCode pt 02.

---

**Autor dos estudos:** Gabriel

**Curso:** Maratona Java Virado no Jiraya — DevDojo
