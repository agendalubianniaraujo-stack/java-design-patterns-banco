
# 🏦 Sistema Bancário — Java Design Patterns

## 📌 Sobre o projeto

Projeto desenvolvido como desafio prático da Digital Innovation One (DIO), com o objetivo de aplicar padrões de projeto (Design Patterns) utilizando Java Puro no contexto do setor bancário.

O sistema simula operações bancárias, demonstrando conceitos de programação orientada a objetos, reutilização de código e tratamento de exceções.

## 🚀 Funcionalidades

- Realização de depósitos.
- Realização de saques.
- Consulta de saldo bancário.
- Validação de valores.
- Tratamento de saldo insuficiente.
- Compilação e execução automatizadas com GitHub Actions.

## 🧩 Padrões de projeto utilizados

### Singleton
Garante uma única instância da classe Banco, centralizando o gerenciamento do saldo.

### Strategy
Permite implementar diferentes estratégias de operações bancárias por meio de uma interface comum.

### Facade
Simplifica o acesso às funcionalidades bancárias, oferecendo uma interface centralizada para o usuário do sistema.

## 💻 Tecnologias utilizadas

- Java 21
- Programação Orientada a Objetos (POO)
- Design Patterns
- Git
- GitHub
- GitHub Actions

## 📂 Estrutura do projeto

    src/
    ├── Banco.java
    ├── Operacao.java
    ├── Deposito.java
    ├── Saque.java
    ├── BancoFacade.java
    └── Main.java

## ▶️ Como executar

Compile os arquivos:

    javac -encoding UTF-8 -d out src/*.java

Execute o programa:

    java -cp out Main

## 📊 Resultado esperado

    === SISTEMA BANCARIO ===
    Deposito realizado: R$ 1000,00
    Saque realizado: R$ 250,00
    Saldo atual: R$ 750.00
    Erro: Saldo insuficiente
    === OPERACAO FINALIZADA ===

## 📚 Conhecimentos aplicados

- Encapsulamento
- Interfaces
- Polimorfismo
- Tratamento de exceções
- Organização de código
- Automação de compilação e execução
- Padrões de projeto de software

## 👩‍💻 Autora

**Lubianni de Araújo Gomes**

Projeto desenvolvido para fins educacionais e composição de portfólio profissional.

## 📄 Licença

Este projeto está sob a licença MIT.
