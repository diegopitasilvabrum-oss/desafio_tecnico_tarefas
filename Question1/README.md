# 🔠 Gerador de Anagramas em Java

Apresentação da atividade proposta, trata-se de uma atividade proposta pela PM Viviane para um teste técnico.

1. Escreva um programa Java para resolver o seguinte problema:
Você tem a tarefa de criar uma função utilitária para um aplicativo de processamento de texto. A função deve gerar todos os anagramas possíveis a partir de um determinado grupo de letras distintas. Por exemplo, a entrada {a, b, c} deve retornar a saída: abc, acb, bac, bca, cab, cba.
Requisitos adicionais:
1. O programa deve aceitar qualquer grupo de letras distintas como entrada e produzir o resultado correto.
2. Otimize para legibilidade e clareza.
3. Inclua validação básica (por exemplo, certifique-se de que a entrada não esteja vazia e contenha apenas letras).
4. Escreva testes unitários para validar sua função com pelo menos três casos de teste diferentes, incluindo casos extremos (por exemplo, entrada com uma única letra ou entrada vazia).
5. Documente seu código de forma clara, explicando a lógica para gerar anagramas.

---

## 📌 Funcionalidades
- Geração de **todas as permutações** de uma string de letras distintas.
- **Validação de entrada**:
  - String não vazia.
  - Apenas letras (A–Z ou a–z).
  - Letras **sem duplicidade**.
- Implementação clara usando **backtracking**.
- **Testes unitários** com **JUnit 5**.

---

## 🚀 Tecnologias
- Java 17
- Maven
- JUnit 5

---

## 📂 Estrutura
```
Question1/
├── pom.xml
├── src
│   ├── main
│   │   └── java
│   │       └── com
│   │           └── example
│   │               └── TextAnagrams.java
│   └── test
│       └── java
│           └── com
│               └── example
│                   └── TextAnagramsTest.java
└── README.md
```

---

## 🔧 Como executar

1) **Compilar**
```bash
mvn compile
```

2) **Executar** (exemplo com `abc`)
```bash
mvn exec:java -Dexec.args="abc"
```
Saída esperada:
```
abc
acb
bac
bca
cab
cba
```

3) **Rodar os testes**
```bash
mvn test
```

---

## 🧪 Casos de teste
1. Três letras distintas → gera `3! = 6` anagramas.  
2. Uma única letra → gera apenas um resultado.  
3. Entrada vazia → lança `IllegalArgumentException`.  
4. Entrada com dígitos/caracteres não alfabéticos → lança exceção.  
5. Letras duplicadas → lança exceção.

---

## 📖 Caso de uso
Útil para:
- Jogos de palavras (anagramas, caça-palavras, scrabble).
- Geração de sugestões a partir de letras fornecidas.
- Testes de combinação/permutações simples (ex.: protótipos de criptografia).



## 🏗 Detalhes da implementação
- Algoritmo: **Backtracking** (constrói permutações caractere a caractere, marcando `used[]`).
- Complexidade: `O(n · n!)` no tempo e `O(n)` de pilha (fora da lista de resultados).
- Validação: entrada não vazia, somente letras e sem duplicatas.

---

## ✨ Boas práticas
- **Clean Code**: nomes claros, funções pequenas, sem duplicação desnecessária.
- **Testes**: cobertura de cenários felizes e de erro proposto tbm pela PM.
- **Separação de responsabilidades**: código principal vs. testes.

---

## 📜 Licença
Uso livre para estudo e projetos pessoais e para teste
