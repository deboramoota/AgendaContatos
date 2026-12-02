
# 📒 Agenda de Contatos

> **Projeto prático desenvolvido no IFCE – Campus Maranguape**
>
> **Disciplina:** Programação Orientada a Objetos (POO)
>
> **Aluna:** Débora Ribeiro Mota
>
> **Professor:** Prof. Roger

![Java](https://img.shields.io/badge/Java-25-orange?style=for-the-badge&logo=openjdk)
![MySQL](https://img.shields.io/badge/MySQL-JDBC-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Eclipse](https://img.shields.io/badge/Eclipse-IDE-2C2255?style=for-the-badge&logo=eclipseide)
![IFCE](https://img.shields.io/badge/IFCE-Campus%20Maranguape-green?style=for-the-badge)
![Versão](https://img.shields.io/badge/Versão-V10.0.0-blue?style=for-the-badge)
![Status](https://img.shields.io/badge/Status-Em%20Desenvolvimento-yellow?style=for-the-badge)

---

## 📌 Sobre o Projeto

A Agenda de Contatos é um sistema desenvolvido em Java com o objetivo de aplicar, na prática, os principais conceitos de Programação Orientada a Objetos (POO), permitindo o gerenciamento de informações de contatos de maneira organizada e estruturada.

O projeto foi desenvolvido de forma incremental, iniciando com conceitos básicos de programação, como variáveis, estruturas condicionais e estruturas de repetição, até alcançar uma arquitetura organizada em camadas, utilizando classes, objetos, encapsulamento, coleções dinâmicas, persistência de dados e padrões de desenvolvimento de software.

Ao longo das versões, foram incorporados novos recursos e melhorias na organização do código, proporcionando maior modularidade, facilidade de manutenção e separação de responsabilidades.

A versão V10.0.0 tem como objetivo a evolução da persistência de dados por meio da tecnologia JDBC e do banco de dados MySQL, contando com uma estrutura destinada à conexão com o banco de dados.

---

## 🎯 Objetivos do Projeto

- Aplicar os conceitos de Programação Orientada a Objetos.
- Desenvolver um sistema de gerenciamento de contatos.
- Implementar operações de CRUD.
- Utilizar classes, objetos e encapsulamento.
- Trabalhar com coleções dinâmicas de dados.
- Organizar o código em pacotes e camadas.
- Aplicar os padrões arquiteturais MVC e DAO.
- Compreender a persistência de informações em arquivos.
- Preparar a integração entre Java e MySQL utilizando JDBC.
- Desenvolver boas práticas de programação e documentação.
- Utilizar Git e GitHub para versionamento de código.

---

## ✨ Funcionalidades do Sistema

| Funcionalidade | Descrição |
| :--- | :--- |
| ➕ Adicionar contato | Permite cadastrar um contato com nome, celular e e-mail. |
| 📋 Listar contatos | Apresenta os contatos cadastrados no sistema. |
| 🔍 Pesquisar contato | Permite localizar contatos por meio de critérios de pesquisa. |
| ✏️ Atualizar contato | Possibilita modificar as informações de um contato existente. |
| 🗑️ Excluir contato | Permite remover contatos cadastrados. |
| ⚠️ Confirmar exclusão | Solicita confirmação antes da remoção de um contato. |
| 💾 Persistência de dados | Armazenamento de informações por meio de arquivos ou banco de dados, conforme a versão. |
| 🗃️ Integração JDBC/MySQL | Estrutura destinada à comunicação com um banco de dados relacional. |
| 🔢 Identificação por ID | Recurso previsto na evolução para a versão V10.0.0. |
| ℹ️ Sobre o sistema | Apresenta informações relacionadas à aplicação. |
| 🚪 Encerrar aplicação | Permite finalizar a execução do programa. |

---

## 🛠️ Tecnologias Utilizadas

| Tecnologia | Finalidade |
| :--- | :--- |
| ☕ Java | Linguagem principal utilizada no desenvolvimento do sistema. |
| 💻 Eclipse IDE | Ambiente de desenvolvimento e organização do projeto. |
| 🐬 MySQL | Banco de dados relacional previsto para a persistência de informações. |
| 🔗 JDBC | Tecnologia utilizada para comunicação entre Java e bancos de dados. |
| 📦 MySQL Connector/J | Biblioteca destinada à conexão entre Java e MySQL. |
| 📄 Arquivos TXT | Armazenamento de informações nas versões anteriores. |
| 🌱 Git | Controle de versões do código-fonte. |
| 🐙 GitHub | Hospedagem, documentação e compartilhamento do projeto. |
| 📝 Markdown | Linguagem utilizada na documentação do repositório. |

---

## 📊 Evolução das Versões

| Versão | Abordagem | Principais conceitos |
| :--- | :--- | :--- |
| V0.0.0 | Variáveis simples | Scanner, condicionais e estruturas de repetição. |
| V0.1.0 | Arrays | Vetores, índices e armazenamento de múltiplos contatos. |
| V0.2.0 | List e ArrayList | Coleções dinâmicas e manipulação de elementos. |
| V0.3.0 | CRUD completo | Cadastro, pesquisa, alteração e exclusão. |
| V1.0.0 | Modularização procedural | Organização em métodos estáticos. |
| V1.1.0 | Separação de responsabilidades | Divisão do código em classes dedicadas. |
| V1.1.1 | Correção de erros | Melhorias no Scanner e no fluxo de execução. |
| V2.1.0 | Persistência em TXT | Leitura e gravação de informações em arquivos. |
| V3.0.0 | Classes e objetos | Criação da entidade Contato. |
| V3.1.0 | Coleção de objetos | List, Generics e for-each. |
| V3.2.0 | CRUD orientado a objetos | Manipulação de instâncias da classe Contato. |
| V3.3.0 | Encapsulamento | Atributos privados, construtores, getters e setters. |
| V4.0.0 | DAO e pacotes | Separação da persistência e organização do código. |
| V5.0.0 | Arquitetura MVC | Separação entre Model, View e Controller. |
| V5.1.0 | MVC completo | View responsável pelo loop principal da aplicação. |
| **V10.0.0** | **JDBC e MySQL** | **Evolução para banco de dados relacional e localização por ID ou nome.** |

> As versões V6.0.0 a V9.0.0 fazem parte do cronograma didático, mas não constam no histórico de atualizações integradas ao projeto principal.

---

# 📚 Histórico Detalhado das Versões

## 🔹 Fase 1 — Programação Procedural

### V0.0.0 — Versão Inicial

Primeira implementação da Agenda de Contatos, utilizando variáveis simples para armazenar as informações de um único contato.

Principais conceitos:

- Declaração de variáveis.
- Tipos de dados.
- Entrada de informações com Scanner.
- Estruturas condicionais if e else.
- Estruturas de repetição while.
- Exibição de informações no terminal.

### V0.1.0 — Utilização de Arrays

Introdução de vetores para permitir o armazenamento de múltiplos contatos, superando a limitação da versão inicial.

Principais melhorias:

- Utilização de arrays.
- Armazenamento de vários contatos.
- Manipulação de índices.
- Utilização de estruturas de repetição for.
- Organização das informações em estruturas de tamanho fixo.

### V0.2.0 — Coleções Dinâmicas

Substituição dos vetores por coleções dinâmicas, permitindo maior flexibilidade no armazenamento dos contatos.

Principais melhorias:

- Utilização de List e ArrayList.
- Inserção de elementos com add().
- Consulta de elementos com get().
- Remoção de elementos com remove().
- Verificação do tamanho da coleção com size().

### V0.3.0 — Implementação do CRUD

Ampliação das funcionalidades do sistema, permitindo o gerenciamento completo dos contatos.

Operações implementadas:

- Create: adicionar contatos.
- Read: listar e pesquisar contatos.
- Update: atualizar informações.
- Delete: excluir contatos.

Introdução do método set() para alteração de elementos das coleções.

### V1.0.0 — Modularização Procedural

Reorganização do código em métodos específicos, reduzindo repetições e melhorando a legibilidade.

Principais melhorias:

- Criação de métodos estáticos.
- Separação das operações do sistema.
- Organização no pacote br.edu.principal.
- Melhor aproveitamento e reutilização do código.

### V1.1.0 — Separação de Responsabilidades

Distribuição das funcionalidades em classes específicas, permitindo uma organização mais adequada da aplicação.

Classes utilizadas:

- Agenda: gerenciamento das operações.
- Uteis: funcionalidades auxiliares.
- Principal: inicialização do programa.

### V1.1.1 — Correção de Erros

Versão destinada à correção de problemas identificados durante a execução do sistema.

Principais melhorias:

- Ajustes na leitura de informações com Scanner.
- Correção do buffer de entrada.
- Melhorias nas mensagens exibidas.
- Correção do fluxo de encerramento da aplicação.

---

## 🔹 Fase 2 — Persistência de Dados

### V2.1.0 — Persistência em Arquivos TXT

Implementação do armazenamento permanente de informações utilizando arquivos de texto.

Essa versão permite que os contatos sejam recuperados em novas execuções da aplicação.

Principais conceitos:

- Manipulação de arquivos.
- Utilização do pacote java.io.
- Leitura e gravação de informações.
- Criação da classe Persistencia.
- Armazenamento dos contatos em arquivo TXT.

Formato de armazenamento:

```text
nome;celular;email
```

---

## 🔹 Fase 3 — Programação Orientada a Objetos

### V3.0.0 — Introdução a Classes e Objetos

Criação da classe Contato, responsável por representar individualmente cada contato cadastrado.

Principais conceitos:

- Classes e objetos.
- Atributos.
- Instanciação de objetos.
- Utilização do operador new.
- Representação de entidades.

### V3.1.0 — Coleção de Objetos

Substituição das coleções de informações simples por coleções de objetos da classe Contato.

Principais melhorias:

- Utilização de List<Contato>.
- Introdução aos Generics.
- Percurso de coleções com for-each.
- Manipulação de instâncias da classe Contato.

### V3.2.0 — CRUD Orientado a Objetos

Refatoração das operações de gerenciamento para trabalhar diretamente com objetos.

Principais melhorias:

- Cadastro de objetos Contato.
- Pesquisa de objetos em coleções.
- Atualização de atributos.
- Exclusão de objetos.
- Integração entre objetos e persistência de dados.

### V3.3.0 — Encapsulamento

Aplicação do encapsulamento para proteger os atributos da classe Contato e controlar o acesso às informações.

Principais conceitos:

- Modificador de acesso private.
- Construtores parametrizados.
- Métodos getters e setters.
- Palavra-chave this.
- Proteção do estado interno dos objetos.

---

## 🔹 Fase 4 — Arquitetura e Organização

### V4.0.0 — DAO e Organização em Pacotes

Introdução do padrão DAO (Data Access Object), responsável por separar as operações de persistência das demais funcionalidades do sistema.

Principais melhorias:

- Criação da classe ContatoDAO.
- Organização do código em pacotes.
- Separação das responsabilidades.
- Utilização de imports.
- Manipulação de arquivos com try-with-resources.
- Maior facilidade de manutenção.

### V5.0.0 — Arquitetura MVC

Implementação do padrão MVC (Model-View-Controller), permitindo separar os dados, as regras de negócio e a interface do usuário.

Principais componentes:

- Model: representação dos dados.
- View: interação com o usuário.
- Controller: gerenciamento das operações.
- DAO: acesso e persistência dos dados.

Principais melhorias:

- Criação da classe AgendaController.
- Criação da classe AgendaView.
- Injeção de dependências.
- Confirmação antes da exclusão.
- Utilização de retornos booleanos para indicar sucesso ou falha.

### V5.1.0 — MVC Completo com View Loop

Aprimoramento da arquitetura MVC, transferindo o controle do loop principal para a camada de visualização.

Principais melhorias:

- View responsável pelo menu principal.
- Métodos executar*() responsáveis pela interação com o Controller.
- Remoção da classe Uteis.
- Centralização das mensagens na View.
- Simplificação da classe Principal.
- Melhor separação das responsabilidades.
- Organização das dependências da aplicação.

---

## 🔹 Fase 5 — Banco de Dados Relacional

### V10.0.0 — Integração JDBC e MySQL

A versão V10.0.0 representa uma nova etapa na evolução da Agenda de Contatos, com foco na utilização de um banco de dados relacional para o gerenciamento e a persistência das informações.

A proposta dessa versão é substituir a persistência em arquivos de texto por operações realizadas em um banco de dados MySQL, utilizando a tecnologia JDBC.

Principais recursos e objetivos:

- Integração entre Java e MySQL.
- Utilização da biblioteca MySQL Connector/J.
- Criação do pacote br.edu.conexao.
- Criação da classe Conexao.
- Criação da classe InicializadorBanco.
- Evolução da classe ContatoDAO.
- Identificação individual dos contatos por ID.
- Localização de contatos por ID ou nome.
- Organização das operações de acesso aos dados.
- Utilização de comandos SQL.
- Manutenção da arquitetura MVC.
- Separação entre conexão, persistência e regras de negócio.

### 📌 Situação da Integração

A estrutura de conexão e a biblioteca MySQL Connector/J estão presentes no projeto.

A configuração do banco de dados, a vinculação da biblioteca e os testes de integração ainda estão pendentes.

---

## 🗂️ Estrutura Atual do Projeto

```text
AgendaContatos/
│
├── lib/
│   └── mysql-connector-j-26.10.0.jar
│
├── src/
│   └── br/
│       └── edu/
│           ├── conexao/
│           │   ├── Conexao.java
│           │   └── InicializadorBanco.java
│           │
│           ├── controle/
│           │   └── AgendaController.java
│           │
│           ├── dao/
│           │   └── ContatoDAO.java
│           │
│           ├── modelo/
│           │   └── Contato.java
│           │
│           ├── principal/
│           │   └── Principal.java
│           │
│           └── visao/
│               └── AgendaView.java
│
├── .gitignore
├── contato.txt
└── README.md
```

---

## 🏗️ Arquitetura do Sistema

O projeto utiliza o padrão MVC (Model-View-Controller), juntamente com o padrão DAO (Data Access Object), promovendo a separação das responsabilidades e facilitando a manutenção e evolução do sistema.

### Model — Modelo

Responsável pela representação das informações dos contatos, utilizando atributos, construtores e métodos de acesso.

### View — Visualização

Responsável pela interação com o usuário, apresentação dos menus, recebimento das informações e exibição dos resultados.

### Controller — Controle

Responsável por coordenar as operações solicitadas pelo usuário e aplicar as regras de negócio da aplicação.

### DAO — Acesso aos Dados

Responsável pelas operações relacionadas ao armazenamento, recuperação, atualização e exclusão das informações.

### Conexão

Camada destinada à configuração da comunicação entre a aplicação Java e o banco de dados MySQL.

### Principal

Responsável pela inicialização da aplicação e organização das dependências necessárias para sua execução.

---

## 🔄 Fluxo da Arquitetura

Fluxo arquitetural previsto para a integração com MySQL:

```mermaid
flowchart TD
    A[Usuário] --> B[AgendaView]
    B --> C[AgendaController]
    C --> D[ContatoDAO]
    D --> E[Conexao]
    E --> F[(MySQL)]
    C --> G[Contato]
    H[Principal] --> B
    H --> I[InicializadorBanco]
    I --> E
```

---

## 📦 Organização das Classes

| Classe | Pacote | Responsabilidade |
| :--- | :--- | :--- |
| Contato.java | br.edu.modelo | Representação dos dados dos contatos. |
| AgendaController.java | br.edu.controle | Gerenciamento das regras de negócio. |
| AgendaView.java | br.edu.visao | Interface, menus e interação com o usuário. |
| ContatoDAO.java | br.edu.dao | Operações de persistência e acesso aos dados. |
| Conexao.java | br.edu.conexao | Estrutura destinada à conexão com MySQL. |
| InicializadorBanco.java | br.edu.conexao | Estrutura destinada à inicialização do banco de dados. |
| Principal.java | br.edu.principal | Inicialização e execução da aplicação. |

---

## 💾 Persistência de Dados

O sistema passou por diferentes formas de armazenamento durante seu desenvolvimento.

### Armazenamento em Memória

Nas primeiras versões, os contatos eram armazenados em variáveis, arrays e coleções dinâmicas, permanecendo disponíveis apenas durante a execução da aplicação.

### Armazenamento em Arquivos

Com a evolução do projeto, foi introduzida a persistência em arquivos TXT, permitindo armazenar as informações dos contatos para utilização posterior.

### Armazenamento em Banco de Dados

A versão V10.0.0 tem como proposta a utilização do MySQL para realizar o armazenamento das informações de forma estruturada, utilizando JDBC para comunicação com a aplicação Java.

---

## 📋 Operações CRUD

CRUD representa as quatro operações fundamentais de gerenciamento de dados.

| Operação | Significado | Aplicação no sistema | Comando SQL correspondente |
| :--- | :--- | :--- | :--- |
| Create | Criar | Adicionar contato | INSERT |
| Read | Ler | Listar e pesquisar contatos | SELECT |
| Update | Atualizar | Alterar informações | UPDATE |
| Delete | Excluir | Remover contato | DELETE |

---

## 🚀 Como Executar o Projeto

### Pré-requisitos

- Java JDK compatível com o projeto.
- Eclipse IDE.
- MySQL Server, para utilização da persistência em banco de dados.
- MySQL Connector/J, para integração JDBC.
- Git, opcionalmente, para clonagem do repositório.

### Etapas

1. Baixe ou clone o repositório.
2. Abra o Eclipse IDE.
3. Importe o projeto AgendaContatos.
4. Verifique as configurações do Java.
5. Configure o banco de dados, caso utilize a versão com JDBC.
6. Localize a classe Principal.java.
7. Selecione Run As → Java Application.

> A execução das funcionalidades dependentes do MySQL exige que a conexão e o banco de dados estejam devidamente configurados.

---

## 📈 Conhecimentos Desenvolvidos

Durante o desenvolvimento deste projeto, foram trabalhados os seguintes conhecimentos:

- Lógica de programação.
- Estruturas condicionais e de repetição.
- Métodos e modularização.
- Arrays e coleções dinâmicas.
- Classes e objetos.
- Encapsulamento.
- Construtores.
- Getters e setters.
- Generics.
- Manipulação de arquivos.
- Persistência de dados.
- Tratamento de exceções.
- Organização em pacotes.
- Arquitetura MVC.
- Padrão DAO.
- Injeção de dependências.
- Fundamentos de JDBC.
- Banco de dados relacional.
- Fundamentos da linguagem SQL.
- Versionamento e documentação de software.

---

## 🎓 Contexto Acadêmico

Este projeto foi desenvolvido como atividade prática da disciplina de Programação Orientada a Objetos, no Instituto Federal de Educação, Ciência e Tecnologia do Ceará — Campus Maranguape.

Seu desenvolvimento busca consolidar os conhecimentos adquiridos durante a disciplina, demonstrando a evolução de um sistema simples até uma aplicação organizada em camadas, utilizando padrões de arquitetura e conceitos de persistência de dados.

---

## 👩‍💻 Autoria

**Desenvolvedora:** Débora Ribeiro Mota

**Professor orientador:** Prof. Roger

**Instituição:** Instituto Federal do Ceará — IFCE

**Campus:** Maranguape

**Disciplina:** Programação Orientada a Objetos (POO)

**Ano:** 2026

---

<div align="center">

### 📒 Agenda de Contatos — V10.0.0

Desenvolvido para fins acadêmicos e aprimoramento dos conhecimentos em desenvolvimento de software.

**IFCE — Campus Maranguape | 2026**

☕ Java • 🐬 MySQL • 💻 Programação Orientada a Objetos

</div>
