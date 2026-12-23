# Refactoring from the Imperative to the Functional Style

## 🎯 Objetivo

Apresentar a série **Refactoring from the Imperative to the Functional Style**, que ensina a reconhecer operações escritas no estilo imperativo e convertê-las para equivalentes do estilo funcional em Java, quando essa conversão fizer sentido no projeto.

Esta página funciona como **visão geral e índice da série**. O conteúdo fornecido não desenvolve cada conversão; ele apresenta os cinco tutoriais que compõem a sequência.

## 📚 Conceitos

A série apresenta as seguintes correspondências:

| Tutorial | Estilo imperativo | Equivalente funcional |
| --- | --- | --- |
| Converting Simple Loops | `for()` | `range()` ou `rangeClosed()` |
| Converting Loops with Steps | `for(...i = i + ...)` | `iterate()` com `takeWhile()` |
| Converting foreach with if | `foreach(...) { if... }` | `stream()` com `filter()` |
| Converting Iteration with Transformation | `foreach(...) { ...transformation... }` | `stream()` com `map()` |
| Converting to Streams | Operação de leitura de arquivo | `Files.lines()` |

### Ideia central

O objetivo não é substituir todo código imperativo indiscriminadamente. A fonte orienta a aplicar o estilo funcional **onde fizer sentido**, utilizando as correspondências estudadas ao longo da série.

## 🧠 O que memorizar

- A série trata da refatoração do estilo imperativo para o estilo funcional.
- Loops simples podem ser representados por `range()` ou `rangeClosed()`.
- Loops com incremento por etapas podem ser representados por `iterate()` combinado com `takeWhile()`.
- Iterações com condição podem utilizar `stream()` e `filter()`.
- Iterações que transformam elementos podem utilizar `stream()` e `map()`.
- A leitura de linhas de arquivo pode utilizar `Files.lines()`.
- A escolha pelo estilo funcional deve considerar se a conversão faz sentido no contexto do projeto.

## 💻 Exemplos de código

A página de origem fornecida é um índice da série. Ela apresenta as correspondências entre construções imperativas e funcionais, mas **não contém implementações de código** para essas conversões.

Os exemplos devem ser estudados nas cinco páginas individuais listadas na seção **Conceitos**.

## 🔎 Explicação

A tabela da fonte organiza a série por tipo de operação:

1. **Repetição simples:** relaciona o loop `for()` às operações `range()` e `rangeClosed()`.
2. **Repetição com passos:** relaciona o incremento controlado de um `for` a `iterate()` e `takeWhile()`.
3. **Iteração com condição:** relaciona o `foreach` com `if` ao uso de `filter()` em um stream.
4. **Iteração com transformação:** relaciona a transformação durante o `foreach` ao uso de `map()`.
5. **Leitura de arquivo:** apresenta `Files.lines()` como alternativa funcional para a operação de leitura de arquivo.

Esta visão geral identifica o assunto de cada tutorial, mas não especifica assinaturas de métodos, regras de execução, tratamento de recursos ou limitações. Esses detalhes não estão presentes no conteúdo fornecido e devem ser obtidos nas páginas individuais.

## ⚠️ Pontos de atenção

- Estilo funcional não significa que toda estrutura imperativa deva ser substituída.
- A fonte condiciona a refatoração à adequação da mudança ao projeto.
- Não inferir comportamento, complexidade ou vantagens de desempenho apenas a partir da tabela de correspondências.
- A página fornecida não informa data de última atualização.
- Não foram fornecidos exemplos de código, exercícios ou explicações detalhadas das APIs nesta página de visão geral.

## 📝 Resumo

A série apresenta cinco caminhos de refatoração: loops simples para `range()`/`rangeClosed()`; loops com passos para `iterate()` e `takeWhile()`; iterações condicionais para streams com `filter()`; iterações com transformação para streams com `map()`; e leitura de arquivos para `Files.lines()`. O propósito é aprender equivalentes funcionais e aplicá-los quando forem adequados ao projeto.

## 🏋️ Prática

Use esta página como roteiro de estudo. Para cada tutorial individual:

1. Identifique a construção imperativa apresentada.
2. Localize a operação funcional correspondente.
3. Compare os dois trechos de código.
4. Explique com suas próprias palavras o que a operação funcional representa.
5. Implemente um exemplo próprio e teste o comportamento.

As etapas acima são uma orientação de estudo complementar; não são exercícios fornecidos pela página de origem.

## 🔄 Revisão

1. Qual é o objetivo geral da série?
2. Quais operações funcionais são apresentadas como equivalentes a loops simples?
3. Qual combinação é apresentada para loops com passos?
4. Qual operação de stream é associada a uma iteração com condição?
5. Qual operação de stream é associada a uma iteração com transformação?
6. Qual método é apresentado para leitura de linhas de arquivo?
7. A fonte recomenda converter todo código imperativo para funcional? Explique.

## ✅ Checklist

- [ ]  Identifico o objetivo da série de refatoração.
- [ ]  Sei localizar o tutorial sobre loops simples.
- [ ]  Sei localizar o tutorial sobre loops com passos.
- [ ]  Sei localizar o tutorial sobre iteração com condição.
- [ ]  Sei localizar o tutorial sobre iteração com transformação.
- [ ]  Sei localizar o tutorial sobre conversão de leitura de arquivos para streams.
- [ ]  Entendo que a adoção do estilo funcional depende da adequação ao projeto.

---

**Fonte oficial:** Refactoring from the Imperative to the Functional Style — Dev.java

**Caminho:** Learn Java → Getting to Know the Language → Generics, Lambda, and Pattern Matching → Refactoring from the Imperative to the Functional Style.

**Última atualização informada pela fonte:** não especificada no conteúdo fornecido.

**Observação editorial:** esta documentação preserva o caráter de índice da página original. A seção de prática e as perguntas de revisão são complementos didáticos para orientar o estudo das páginas individuais; não foram apresentadas como conteúdo original da fonte.

**Validação:** organização e revisão documental com base no conteúdo fornecido. Não houve compilação ou execução de código, pois a página de origem não apresenta exemplos de implementação.