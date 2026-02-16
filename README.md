# 🎵 Musicfy

![Java](https://img.shields.io/badge/Java-25-orange?style=for-the-badge&logo=openjdk)
![Spring Boot](https://img.shields.io/badge/SpringBoot-3.x-brightgreen?style=for-the-badge&logo=springboot)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Database-blue?style=for-the-badge&logo=postgresql)
![Maven](https://img.shields.io/badge/Maven-Build-red?style=for-the-badge&logo=apachemaven)

Musicfy é uma aplicação backend desenvolvida em **Java 25** com **Spring Boot**,  
focada na consolidação de fundamentos em backend Java,  
modelagem relacional com JPA e integração com APIs externas.

---

## 🚀 Sobre o Projeto

O sistema permite:

- 🎤 Cadastro de artistas
- 🎵 Cadastro de músicas
- 🔎 Listagem de músicas por artista
- 🤖 Geração de descrição do artista via integração com IA
- 🔐 Uso de variáveis de ambiente para segurança

Projeto estruturado seguindo organização em camadas e boas práticas de backend.

---

## 🏗 Arquitetura


```

src  
├── main  
│ ├── java  
│ │ └── br.com.mycompany.musics  
│ │ ├── main  
│ │ ├── model  
│ │ ├── repository  
│ │ └── service  
│ └── resources  
└── test  
└── java  
└── br.com.mycompany.musics

```

### 📌 Responsabilidades

- **model** → Entidades e Enum
- **repository** → Persistência com JPA
- **service** → Integração com API externa
- **main** → Interface via console
- **MusicsApplication** → Inicialização da aplicação



## 🧠 Conceitos Aplicados

- JPA com relacionamento OneToMany / ManyToOne
- Enum persistido como STRING
- Query personalizada com JPQL
- Injeção de dependência
- Organização em camadas
- Integração HTTP com API externa
- Segurança com variáveis de ambiente



## ⚙️ Configuração

### 1️⃣ Clonar o repositório

```bash
git clone https://github.com/GustavoB-Braga/Musicfy.git
cd musicfy

```

### 2️⃣ Definir variáveis de ambiente

Crie as seguintes variáveis no seu ambiente:

```bash
DB_HOST
DB_NAME_TEST
DB_USER
DB_PASSWORD
ROUTER_API_KEY

```

### 3️⃣ Executar o projeto

```bash
mvn spring-boot:run

```



## 📈 Possíveis Evoluções

-   Evolução para API REST

-   Implementação de DTOs

-   Tratamento global de exceções

-   Testes automatizados

-   Cache de respostas da IA



## 👨‍💻 Autor

**Gustavo Braga**  
Backend Java

🔗 [LinkedIn](https://www.linkedin.com/in/gustavo-braga-4759a1396)