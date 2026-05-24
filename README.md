Access Control API

API desenvolvida para gerenciamento de controle de visitas em condomínios utilizando Java, Spring Boot e Arquitetura Hexagonal.

O projeto foi criado com foco em:

Escalabilidade
Segurança
Boas práticas de arquitetura
Separação de responsabilidades
Facilidade de manutenção e testes

Tecnologias Utilizadas
Java 21
Spring Boot
Spring Security
JWT Authentication
Maven
JPA / Hibernate
ModelMapper
Lombok

Arquitetura

O projeto segue os princípios da Arquitetura Hexagonal (Ports and Adapters).
src/main/java
└── edu.dev.accessControl
    ├── adapter
    │   ├── controller
    │   ├── dto
    │   ├── entities
    │   ├── repositories
    │   └── converts
    │
    ├── core
    │   ├── domain
    │   ├── ports
    │   └── service
    │
    └── config

    Funcionalidades
Cadastro de visitantes
Busca de visitantes por RG
Listagem de visitantes
Controle de acesso

OBS: o banco de dados usado foi H2, para quem quiser evoluir usando esse repositório, poderá criar um banco de dados(Postgres, Mongo, Mysql, SQl , etc) e criar um docker compose para subir o banco.
