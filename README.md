# Implementação de Árvore B+ em Java

Este repositório contém a implementação de uma estrutura de dados **Árvore B+ (B+ Tree)** em Java, desenvolvida como parte de um projeto acadêmico de Sistemas de Informação.

O projeto foca na demonstração prática das diferenças entre uma Árvore B padrão e uma Árvore B+, especificamente no armazenamento de dados exclusivamente nas folhas e no encadeamento sequencial das mesmas.

## 📋 Funcionalidades

O projeto atende aos seguintes requisitos:

- **Ordem Dinâmica:** A árvore pode ser instanciada com qualquer ordem `n` (ex: n=4, n=5).
- **Inserção com Split:** Lógica de divisão de nós (Split) diferenciada para nós internos (promoção) e nós folhas (cópia + manutenção da lista).
- **Lista Encadeada nas Folhas:** Implementação de ponteiros `prox` nos nós folhas, permitindo varredura sequencial sem recursão.
- **Percursos:**
  - **Exibir Folhas:** Método iterativo que navega pela lista encadeada.
  - **In-Ordem:** Método recursivo para visualização hierárquica.
- **Testes Automatizados:** Classe `Main` configurada para realizar centenas de inserções aleatórias para validar o balanceamento.

## 🛠️ Padrões de Código

Seguindo boas práticas de **Programação Estruturada**, os métodos `void` foram implementados **sem o uso de `return;`** para interrupção de fluxo. O controle é feito inteiramente através de estruturas condicionais (`if/else`) e laços (`while`), garantindo um único ponto de saída no método.

## 🚀 Como Executar

### Pré-requisitos
- Java JDK instalado (versão 8 ou superior).

### Passos
1. Compile os arquivos Java:
   ```bash
   javac *.java
   Execute a classe principal:

2-Execute a classe principal:
  java Main

  📂 Estrutura do Projeto
No.java: Define a estrutura do nó. Contém flags para identificar folhas, vetores de chaves/dados e o ponteiro prox para a lista encadeada.

bmais.java: Contém a lógica da árvore, incluindo o algoritmo de busca (navegarAteFolha), inserção, tratamento de overflow (split) e os métodos de impressão.

Main.java: Classe de teste que executa cenários com ordem 4 e ordem 5, inserindo dados aleatórios e exibindo os resultados.
