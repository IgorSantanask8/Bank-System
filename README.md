Bem vindo ao Projeto **BANK SYSTEM**.
----
**Resumo** 


Este projeto foi desenvolvido em cima do modelo arquitetônico de uma API REST, a API tem como funcionalidade simular um sistema bancário real onde existem relações usuário -> banco e banco -> usuário.
O meu sistema bancário possui opções como criar um usuário, criar uma conta,sacar uma quantia e depositar a mesma assim como um banco funcionaria normalmente. 

TECNOLOGIAS
---
**Spring Boot** . O projeto foi construído utilizando do framework que conta com diversas bibliotecas e funcionalidades essenciais para o funcionamento do projeto.

**JAVA 24** . Utilizando do java na versão 24.01, o projeto explora desde POO, interfaces, collections, streams e lambdas e diversas demais funcionalidades que você pode encontrar durante a visita ao meu proejto.

**SPRING DATA JPA**. Para persistência de dados a biblioteca Jpa foi bastante utilizada na criação de entitidades e tabelas, relacionamentos bidirecionais e unidimencioanis.

**POSTGRESQL 18**. Como banco de dados utilizei o PostGreSQL 18.

**PROTOCOLO**. Hibernate.

**TESTES** .Alguns testes foram realizados com o Jnuit5 de forma automatizada para garantir criações de contas e corrigir bugs como listas de contas ja criadas retornando vazias. O postman tamb[em foi bastante utilizado
para realização dos protocolos HTTP (GET, POST, PUT, DELETE).

Arquitetura
----
O projeto foi dividido no modelo de responsabilidades, temos pacotes de classes modelos, onde se encontram as classes como: Conta - Usuário - Transferências - Empréstimos - Endereço.
Essas classes são fundamentais para construção e funcionamento do projeto como um todo pois destas classes temos as classes de serviço, as classes de controllers (RestControllers), as classes de repositorios (Conversam com o banco de dados)
,as classes de Dto(Data transfer objects), e as exceções que foram tratadas de forma global (GlobalExceptionHandler) implementando um padrão de ResponseErrros.

Diferenciais
-----
O projeto conta com testes automatizados e unitários fazendo do coódigo um código mais seguro, com os testes focados principalmente nas classes onde temos maior fluxo de compilações.
Os relacionamentos foram feitos de forma eficiente, garantindo assim um melhor gerenciamento que cada entidade possui uma com a outra.

Funcionalidades CRUD
----
Existem diversas opções, como : CRIAR CONTAS, CADASTRAR USUÁRIOS NESSAS CONTAS, APROVAR UM EMPRESTIMO, APROVAR UM LIMITE DE CRÉDITO, ADICIONAR UM ENDEREÇO, DELETAR UMA CONTA, PAGAR PARCELAS DE UMA DIVÍDA, SACAR DINHEIRO, DEPOSITAR E TRANSFERIR ENTRE CONTAS EXISTENTES.

---------------------------------------------------------------------------------------------
Welcome to the BANK SYSTEM Project.
---
Summary
----
This project was developed based on the REST API architectural model. The API's functionality is to simulate a real banking system involving user -> bank and bank -> user relationships. My banking system includes options such as creating a user, creating an account, withdrawing an amount, and depositing it, just as a bank would normally function.

TECHNOLOGIES
-----
**Spring Boot**. The project was built using this framework, which features several essential libraries and functionalities for the project's operation.

**JAVA 24**. Using Java version 24.01, the project explores everything from OOP, interfaces, collections, streams, and lambdas to various other features you can find while visiting my project.

**SPRING DATA JPA**. For data persistence, the JPA library was extensively used in the creation of entities and tables, as well as bidirectional and unidirectional relationships.

**POSTGRESQL 18**. I used PostgreSQL 18 as the database.

**PROTOCOL**. Hibernate.

**TESTING**. Several automated tests were performed with JUnit5 to ensure account creation and fix bugs, such as lists of existing accounts returning empty. Postman was also heavily used to perform HTTP protocols (GET, POST, PUT, DELETE).

Architecture
---------
The project was divided into a responsibility model. We have packages for model classes, where classes such as Account, User, Transfers, Loans, and Address are located. These classes are fundamental to the construction and operation of the project as a whole, as from them we derive the service classes, controller classes (RestControllers), repository classes (which communicate with the database), DTO classes (Data Transfer Objects), and exceptions that were handled globally (GlobalExceptionHandler) by implementing a ResponseErrors pattern.

Key Features
--------
The project features automated and unit tests, making the code more secure, with tests focused mainly on the classes with the highest compilation flow. Relationships were established efficiently, ensuring better management of each entity's connection with another.

CRUD Functionalities
-----
There are several options, such as: CREATING ACCOUNTS, REGISTERING USERS TO THESE ACCOUNTS, APPROVING A LOAN, APPROVING A CREDIT LIMIT, ADDING AN ADDRESS, DELETING AN ACCOUNT, PAYING DEBT INSTALLMENTS, WITHDRAWING MONEY, DEPOSITING, AND TRANSFERRING BETWEEN EXISTING ACCOUNTS.
