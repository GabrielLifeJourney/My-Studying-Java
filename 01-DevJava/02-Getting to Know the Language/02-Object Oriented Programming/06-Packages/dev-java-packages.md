# Packages

## 🎯 Objetivo

Compreender como os **packages (pacotes)** organizam tipos relacionados em Java, evitam conflitos de nomes e participam do controle de acesso. Aprender a declarar pacotes, seguir convenções de nomenclatura e utilizar tipos de outros pacotes.

## 📚 Conceitos

### 1. O que é um pacote?

Um pacote é um agrupamento de tipos relacionados — classes, interfaces, enumerações e tipos de anotação — que oferece organização, gerenciamento de nomes (namespace) e proteção de acesso.

Exemplos da plataforma Java:

- **java.lang:** classes fundamentais.
- **java.io:** classes de entrada e saída.

### 2. Criar um pacote

A declaração **package** deve aparecer no início do arquivo-fonte, antes de imports e declarações de tipos. Só pode existir uma declaração de pacote por arquivo, e ela se aplica a todos os tipos de nível superior nele.

```java
package graphics;

public class Circle {
    // implementação
}
```

Sem declaração de pacote, o tipo pertence ao **pacote sem nome (unnamed package)**. A fonte recomenda reservá-lo para aplicações pequenas, temporárias ou fases iniciais de desenvolvimento.

### 3. Organização dos arquivos

A fonte utiliza o pacote **graphics**, com os tipos **Draggable**, **Graphic**, **Circle**, **Rectangle**, **Point** e **Line**. Cada tipo público de nível superior deve ficar em um arquivo com o mesmo nome: Draggable.java, Graphic.java, Circle.java, Rectangle.java, Point.java e Line.java.

Todos os arquivos começam com **package graphics;**. A classe Circle, por exemplo, pode estender Graphic e implementar Draggable.

Um arquivo pode conter tipos de nível superior não públicos junto de um tipo público, mas eles terão acesso restrito ao pacote. A fonte desaconselha essa prática, exceto para tipos pequenos e estreitamente relacionados.

### 4. Nome completo e conflitos

O nome totalmente qualificado (*fully qualified name*) combina o pacote e o nome do tipo. Por exemplo, **graphics.Rectangle** e **java.awt.Rectangle** podem coexistir, pois pertencem a pacotes diferentes.

### 5. Convenções de nomenclatura

- Nomes de pacotes são escritos em letras minúsculas.
- Organizações normalmente utilizam o domínio de internet invertido como prefixo.
- Exemplo: example.com → com.example.mypackage.
- Pacotes da plataforma Java começam com **java.** ou **javax.**.

A fonte sugere adaptar caracteres inválidos no domínio com sublinhado:

| Domínio | Prefixo de pacote sugerido |
| --- | --- |
| hyphenated-name.example.org | org.example.hyphenated_name |
| example.int | int_.example |
| 123name.example.com | com.example._123name |

### 6. Utilizar membros de um pacote

Para utilizar um tipo público de outro pacote, há três opções:

1. Escrever seu nome totalmente qualificado.
2. Importar o tipo específico.
3. Importar os tipos do pacote.

O nome simples pode ser usado diretamente quando o tipo pertence ao mesmo pacote ou foi importado.

### 7. Importar um tipo específico

A declaração **import** fica depois da declaração package, se existir, e antes das declarações de tipos.

```java
import graphics.Rectangle;

public class Drawing {
    Rectangle rectangle = new Rectangle();
}
```

Essa forma é útil quando apenas alguns tipos de outro pacote são necessários.

### 8. Importar todos os tipos de um pacote

```java
import graphics.*;

public class Drawing {
    Circle circle = new Circle();
    Rectangle rectangle = new Rectangle();
}
```

O asterisco importa os tipos do pacote indicado, mas **não importa seus subpacotes**. Assim, import java.awt.* não importa java.awt.color nem java.awt.font. A sintaxe import graphics.A*; é inválida: o curinga não seleciona tipos por prefixo.

A fonte também apresenta a forma menos comum de importar classes aninhadas públicas:

```java
import graphics.Rectangle;
import graphics.Rectangle.*;
```

O segundo import não substitui o primeiro: importa os tipos aninhados públicos de Rectangle, não a própria classe Rectangle.

### 9. Imports automáticos

O compilador disponibiliza automaticamente:

- o pacote **java.lang**;
- o pacote atual do arquivo.

Por isso, tipos como String podem ser utilizados sem import explícito.

### 10. Ambiguidade entre nomes

Se dois pacotes importados contêm um tipo com o mesmo nome simples, a referência pode ficar ambígua. Por exemplo, graphics.Rectangle e java.awt.Rectangle. Utilize o nome totalmente qualificado para identificar o tipo:

```java
graphics.Rectangle graphicRectangle;
java.awt.Rectangle awtRectangle;
```

### 11. Import estático

O **static import** permite utilizar membros estáticos de uma classe sem repetir o nome da classe.

Importando um membro:

```java
import static java.lang.Math.PI;
```

Importando os membros estáticos acessíveis como grupo:

```java
import static java.lang.Math.*;
```

Exemplo:

```java
double result = Math.cos(PI * theta);
```

A fonte recomenda utilizar imports estáticos com moderação: o excesso pode esconder de qual classe vem uma constante ou método e dificultar a leitura.

### 12. Estrutura de diretórios e CLASSPATH

Os caminhos dos arquivos-fonte e dos arquivos compilados refletem o nome do pacote. A fonte também observa que pode ser necessário configurar o **CLASSPATH** para que o compilador e a JVM encontrem os arquivos .class.

## 🧠 O que memorizar

- Um pacote agrupa tipos relacionados, organiza nomes e participa do controle de acesso.
- A declaração package deve aparecer no início do arquivo-fonte.
- Só pode existir uma declaração package por arquivo.
- A declaração vale para todos os tipos de nível superior daquele arquivo.
- Um tipo público de nível superior deve ter seu próprio arquivo com o mesmo nome.
- Sem declaração de pacote, o tipo fica no pacote sem nome.
- O nome totalmente qualificado inclui pacote e tipo.
- Pacotes diferentes podem conter tipos com o mesmo nome simples.
- Nomes de pacotes são escritos em minúsculas e normalmente usam domínio invertido.
- Importar um pacote não importa seus subpacotes.
- java.lang e o pacote atual são disponibilizados automaticamente.
- import static permite utilizar membros estáticos sem qualificar o nome da classe.
- Imports estáticos devem ser usados com moderação.

## 💻 Exemplos de código

Os exemplos são trechos didáticos baseados na lição. Cada bloco representa um arquivo ou fragmento independente; não copie todos para um único arquivo.

### Exemplo 1 — Tipos no pacote graphics

**Arquivo: Draggable.java**

```java
package graphics;

public interface Draggable {
    void drag();
}
```

**Arquivo: Graphic.java**

```java
package graphics;

public abstract class Graphic {
    // comportamento comum aos elementos gráficos
}
```

**Arquivo: Circle.java**

```java
package graphics;

public class Circle extends Graphic implements Draggable {
    @Override
    public void drag() {
        System.out.println("Arrastando círculo");
    }
}
```

Cada tipo público está em seu próprio arquivo. Os corpos dos métodos foram completados didaticamente para tornar o exemplo ilustrativo.

### Exemplo 2 — Utilizar um tipo de outro pacote

**Arquivo: Drawing.java**, em um pacote diferente de graphics:

```java
import graphics.Circle;

public class Drawing {
    public static void main(String[] args) {
        Circle circle = new Circle();
        circle.drag();
    }
}
```

O import permite utilizar Circle pelo nome simples. O exemplo pressupõe que graphics esteja disponível no caminho de compilação e execução.

### Exemplo 3 — Resolver nomes iguais

```java
public class Drawing {
    graphics.Rectangle customRectangle;
    java.awt.Rectangle awtRectangle;
}
```

O uso dos nomes totalmente qualificados elimina a ambiguidade.

### Exemplo 4 — Import estático

```java
import static java.lang.Math.PI;
import static java.lang.Math.cos;

public class Geometry {
    public double calculate(double theta) {
        return cos(PI * theta);
    }
}
```

PI e cos podem ser utilizados sem escrever Math. em cada ocorrência. O exemplo pressupõe o arquivo Geometry.java.

## 🔎 Explicação

### Por que usar pacotes?

Sem pacotes, projetos grandes ficam mais difíceis de organizar e tipos de autores diferentes podem entrar em conflito. O pacote cria um espaço de nomes e agrupa tipos que fazem parte de uma mesma área funcional.

### Qual é a diferença entre nome simples e nome qualificado?

Rectangle é o nome simples. graphics.Rectangle é o nome qualificado, pois identifica o pacote ao qual o tipo pertence. O nome qualificado é útil quando não existe import ou quando há conflito entre tipos com o mesmo nome.

### O que o curinga realmente importa?

import graphics.* disponibiliza os tipos do pacote graphics pelo nome simples. Ele não percorre a hierarquia de pacotes. Cada subpacote necessário deve ser importado separadamente.

### O que muda com o import estático?

Um import comum disponibiliza tipos para serem referenciados pelo nome simples. Um import estático disponibiliza membros estáticos de um tipo, como constantes e métodos estáticos. Ele não cria uma instância da classe nem transforma membros de instância em membros estáticos.

### Como o pacote participa do controle de acesso?

Tipos do mesmo pacote podem acessar membros com visibilidade de pacote. Tipos de outros pacotes não recebem esse acesso apenas por importar o pacote. Importar organiza a resolução de nomes; não concede permissões adicionais.

## ⚠️ Pontos de atenção

- A declaração package não pode aparecer depois de um import ou de uma declaração de tipo.
- Um arquivo-fonte não pode declarar dois pacotes.
- Separe tipos públicos de nível superior em arquivos próprios com nomes correspondentes.
- Tipos de nível superior sem modificador de acesso são acessíveis apenas dentro do próprio pacote.
- O pacote sem nome não é recomendado para projetos organizados.
- Importar um pacote não importa seus subpacotes.
- import graphics.A* é inválido; o curinga não filtra nomes.
- import graphics.Rectangle.* importa tipos aninhados públicos, não a classe externa.
- Importar pacotes que contêm tipos de mesmo nome pode tornar o nome simples ambíguo.
- Um import não altera as regras de visibilidade.
- O uso excessivo de static import pode reduzir a clareza sobre a origem dos membros.
- A fonte menciona CLASSPATH, mas não detalha comandos ou configuração de IDE nesta lição. Não deduza uma configuração específica apenas com base nesse trecho.

## 📝 Resumo

Packages são mecanismos de organização, namespace e controle de acesso em Java. A declaração package associa os tipos de um arquivo a um pacote e deve aparecer no início do código-fonte. Para utilizar tipos de outros pacotes, é possível escrever o nome totalmente qualificado, importar um tipo específico ou importar os tipos de um pacote. Imports não percorrem subpacotes. O import estático disponibiliza membros estáticos sem a qualificação da classe, mas deve ser usado com moderação.

## 🏋️ Prática

As atividades abaixo são complementos didáticos, não exercícios reproduzidos da página oficial.

1. Crie um pacote chamado br.com.seunome.geometry e declare nele uma classe pública Circle.
2. Crie a interface pública Draggable no mesmo pacote, em arquivo separado, e faça Circle implementá-la.
3. Crie uma classe em outro pacote e utilize Circle por meio de um import específico.
4. Remova o import e utilize o nome totalmente qualificado. Compare a legibilidade.
5. Declare dois tipos com o mesmo nome em pacotes diferentes e resolva a ambiguidade sem renomeá-los.
6. Teste import java.util.* e explique por que isso não disponibiliza automaticamente tipos de java.util.concurrent.
7. Utilize import static java.lang.Math.PI em um cálculo e depois reescreva o código sem import estático.
8. Explique por que colocar duas classes públicas de nível superior em um único arquivo viola a organização apresentada na fonte.

## 🔄 Revisão

Responda sem consultar a documentação:

1. O que é um pacote e quais problemas ele ajuda a resolver?
2. Onde deve aparecer a declaração package?
3. Quantas declarações package podem existir em um arquivo-fonte?
4. O que acontece quando um arquivo não declara um pacote?
5. Por que graphics.Rectangle e java.awt.Rectangle podem coexistir?
6. Qual é a convenção comum para nomear pacotes de uma organização?
7. Qual é a diferença entre importar um tipo específico e importar um pacote?
8. Por que import java.awt.* não importa java.awt.color?
9. O que é importado por import graphics.Rectangle.*?
10. Quais pacotes o compilador disponibiliza automaticamente?
11. Como resolver a ambiguidade entre dois tipos com o mesmo nome simples?
12. Qual é a finalidade de import static e qual cuidado deve ser tomado ao utilizá-lo?
13. Qual relação existe entre o nome do pacote e o caminho dos arquivos?

## ✅ Checklist

- [ ]  Consigo explicar o propósito dos pacotes.
- [ ]  Sei declarar um pacote corretamente no início do arquivo.
- [ ]  Entendo o pacote sem nome e suas limitações.
- [ ]  Sei organizar tipos públicos em arquivos separados.
- [ ]  Consigo explicar a diferença entre nome simples e nome totalmente qualificado.
- [ ]  Conheço a convenção de domínio invertido para nomes de pacotes.
- [ ]  Sei importar um tipo específico e todos os tipos de um pacote.
- [ ]  Entendo que imports não incluem subpacotes.
- [ ]  Sei identificar e resolver conflitos de nomes.
- [ ]  Sei diferenciar import comum de import estático.
- [ ]  Entendo que import não concede acesso a tipos ou membros não acessíveis.
- [ ]  Consigo explicar a relação entre pacote, diretório e localização dos arquivos compilados.

**Fonte oficial:** Packages — Dev.java

**Caminho:** Learn Java → Getting to Know the Language → Object Oriented Programming → Packages → Understanding Packages.

**Última atualização informada pela fonte:** 14 de setembro de 2021.

**Observação:** os exemplos de Draggable, Graphic, Circle, Rectangle, Point e Line foram organizados a partir do material oficial. Os corpos de métodos e os exemplos de prática foram acrescentados didaticamente. A fonte apresenta as regras gerais de CLASSPATH, mas não fornece uma configuração operacional específica nesta lição.

**Validação:** conteúdo estruturado conforme a fonte fornecida e revisado quanto às regras descritas. Não foi executada compilação nem testes.