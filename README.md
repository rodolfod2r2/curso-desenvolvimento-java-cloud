# 📘 Projeto Java – Exercícios Práticos e Jogos

Este repositório reúne uma coleção completa de **exercícios práticos em Java**, organizados por domínio e dificuldade, com foco em **fundamentos da linguagem**, **orientação a objetos**, **boas práticas**, **arquitetura em camadas**, **persistência manual** e **interação via console**.

O projeto foi desenvolvido com caráter **educacional**, servindo como material de estudo e referência para conceitos essenciais do Java moderno.

---

## 🛠️ Tecnologias Utilizadas

* Java 17+
* Maven
* Programação Orientada a Objetos (POO)
* Estrutura em camadas (`model`, `service`, `repository`, `app`)
* Entrada e saída via console
* Persistência em arquivo texto (I/O padrão do Java)
* Enumerações, herança, polimorfismo e encapsulamento

---

## 📁 Estrutura Geral do Projeto

> 📌 **Observação importante**
> Não existe mais uma classe `Main` central.
> **Cada módulo possui sua própria classe com método `main`**, responsável por executar aquele contexto específico.

```
src/main/java
│
├── basicos
│   ├── AreaQuadrado
│   ├── AreaRetangulo
│   ├── CalculoIMC
│   ├── DiferencaIdade
│   ├── DivisaoComResto
│   ├── IdadePessoa
│   ├── ParesOuImpares
│   └── Tabuada
│
├── banco
│   ├── model
│   │   └── ContaBancaria
│   ├── service
│   │   └── ContaBancariaService
│   └── BancoAplicacao   ← main
│
├── cinema
│   ├── model
│   │   ├── Ingresso
│   │   ├── MeiaEntrada
│   │   └── IngressoFamilia
│   └── Cinema           ← main
│
├── formasgeo
│   ├── model
│   │   ├── FormaGeometrica
│   │   ├── Quadrado
│   │   ├── Retangulo
│   │   └── Circulo
│   └── service
│       └── FormasGeometricas
│
├── imposto
│   ├── model
│   │   ├── Produto
│   │   ├── Alimentacao
│   │   ├── SaudeBemEstar
│   │   ├── Vestuario
│   │   └── Cultura
│   └── Imposto          ← main
│
├── marketing
│   ├── service
│   │   ├── ServicoMensagem
│   │   ├── SmsService
│   │   ├── EmailService
│   │   ├── WhatsAppService
│   │   └── RedesSociaisService
│   └── Marketing        ← main
│
├── relogio
│   ├── model
│   │   ├── Relogio
│   │   ├── RelogioAmericano
│   │   ├── RelogioBrasileiro
│   │   └── Horas
│   └── RelogioApp       ← main
│
├── usuario
│   ├── model
│   │   ├── Usuario
│   │   ├── Gerente
│   │   ├── Vendedor
│   │   └── Atendente
│   └── RelatorioUsuario ← main
│
├── sudoku
│   ├── model
│   ├── service
│   └── SudokuApp        ← main
│
└── memoria
    ├── app
    │   └── MemoryGameApp ← main
    ├── model
    │   ├── Carta
    │   ├── Colecao
    │   ├── Jogo
    │   └── StatusJogo
    ├── service
    │   └── JogoMemoriaService
    └── repository
        └── PersistenciaRepository
```

---

## 📚 Conteúdos Abordados

### 🔹 Exercícios Básicos

* Entrada e saída de dados
* Operações matemáticas
* Estruturas de decisão (`if`, `switch`)
* Estruturas de repetição (`for`, `while`, `do while`)
* Manipulação de números e strings

### 🔹 Orientação a Objetos

* Classes e objetos
* Encapsulamento
* Herança e polimorfismo
* Construtores
* `final` e imutabilidade
* `record`
* Enumerações

### 🔹 Arquitetura

* Separação em camadas
* Responsabilidade única
* Organização por domínio
* Serviços de negócio

---

## 🎮 Jogos Desenvolvidos

### 🧩 Sudoku

* Menu interativo
* Números fixos e editáveis
* Validação de conflitos
* Status do jogo (não iniciado, incompleto, completo)
* Finalização condicionada à validade do tabuleiro

### 🧠 Jogo da Memória

* Projeto Maven
* Menu interativo
* Criação de coleções de cartas
* Jogo pausável
* Persistência manual em arquivo texto (sem Jackson)
* Contabilização de lances
* Percentual de acertos
* Arquitetura em camadas

---

## 💾 Persistência de Dados

* Persistência feita **sem bibliotecas externas**
* Uso exclusivo da API padrão do Java
* Leitura e escrita em arquivos `.txt`
* Estado do jogo restaurado ao iniciar a aplicação

---

## ▶️ Como Executar

1. Clone o repositório
2. Abra o projeto em sua IDE
3. Escolha o módulo desejado
4. Execute a classe `main` correspondente ao domínio
5. Interaja pelo console

---

## 🎯 Objetivo do Projeto

* Consolidar fundamentos da linguagem Java
* Praticar orientação a objetos de forma realista
* Exercitar lógica e estruturação de código
* Criar base sólida para projetos maiores
* Preparar para testes técnicos e entrevistas

---

📌 **Este repositório funciona como um laboratório completo de aprendizado em Java**, com exemplos progressivos e organizados por contexto.
