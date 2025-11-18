# Dashboard Bar VIP

Sistema desenvolvido para apoio operacional do Bar VIP, composto por backend em **Java 21 / Spring Boot** e frontend em **HTML, CSS e JavaScript**. O projeto segue uma arquitetura organizada, com camadas bem definidas e foco em manutenibilidade e escalabilidade.

---

## Tecnologias

**Backend**
- Java 21
- Spring Boot (Web, Data JPA, Security)
- Maven
- PostgreSQL
- Lombok

**Frontend**
- HTML5
- CSS3
- JavaScript Vanilla

---

## Estrutura do Backend
```
src/
└── main/
    ├── java/
    │   └── br/com/seuprojeto/
    │       ├── DashboardBotecoApplication.java
    │       ├── config/
    │       ├── controller/
    │       ├── dto/
    │       ├── enums/
    │       ├── exception/
    │       ├── model/
    │       ├── repository/
    │       ├── service/
    │       ├── serviceImpl/
    │       └── utils/
    │
    └── resources/
        ├── application.properties
        ├── static/
        │   ├── css/
        │   │   └── dashboard.css
        │   ├── js/
        │   │   └── dashboard.js
        │   └── dashboard.html
        └── templates/

```

## 🚀 Como Executar

### 1. Banco de Dados (PostgreSQL)
Crie o banco de dados:
```sql
CREATE DATABASE dashboard_boteco;
```

### 2. Configuração da Aplicação
No arquivo `application.properties`, configure as propriedades do banco de dados:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/dashboard_boteco
spring.datasource.username=postgres
spring.datasource.password=SUASENHA

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### 3. Executar o backend(Spring Boot)
Na raiz do projeto, execute:
```bash
mvn spring-boot:run
```
A API ficará disponível em:
```
http://localhost:8080
```
### 4. Acessar o Frontend
Após o backend estar ativo, abra o arquivo:
```
src/main/resources/static/dashboard.html
```
em seu navegador para acessar o dashboard.


### 👤 Autor

Emmanuel Gomes — Desenvolvedor Java / Spring Boot
GitHub: https://github.com/EmmanuelGomesSilva
