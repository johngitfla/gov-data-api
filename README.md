# Gov Data API 🏛️

Uma API REST moderna desenvolvida em **Java 21** e **Spring Boot 3** projetada para consumir, processar e persistir dados públicos estruturados de empresas brasileiras a partir da **Brasil API**. O projeto adota uma arquitetura em camadas bem definidas e inclui uma suíte robusta de testes unitários automatizados.

## 🛠️ Tecnologias e Ferramentas

- **Linguagem:** Java 21 (Long Term Support)
- **Framework Principal:** Spring Boot 3.x
- **Gerenciador de Dependências:** Maven
- **Banco de Dados:** PostgreSQL
- **Mapeamento Objeto-Relacional (ORM):** Spring Data JPA / Hibernate
- **Comunicação HTTP (Client):** Spring Cloud OpenFeign
- **Suíte de Testes:** JUnit 5, Mockito e AssertJ
- **Produtividade:** Lombok

## 📐 Arquitetura do Projeto

A aplicação foi estruturada seguindo as melhores práticas do ecossistema Spring, dividindo as responsabilidades de forma clara entre componentes para garantir alta manutenibilidade e facilidade de testes:

- `controller`: Expõe os endpoints REST da API, manipulando as requisições HTTP de entrada (`@RestController`).
- `service`: Camada de inteligência e regras de negócio, responsável por orquestrar o consumo externo, mapear os dados e acionar a persistência.
- `client`: Camada de integração declarativa utilizando o OpenFeign para comunicação síncrona com a API externa.
- `repository`: Abstração da camada de dados com Spring Data JPA para comunicação com o banco PostgreSQL.
- `model`: Entidades mapeadas que representam o esquema das tabelas relacionais.

## 🚀 Funcionalidades Chave

- **Consumo Declarativo com Feign:** Integração simplificada com o endpoint `/cnpj/v1/{cnpj}` da Brasil API para captura de payloads cadastrais complexos.
- **Isolamento de Domínio:** Processamento dinâmico de mapas de dados brutos vindos da integração para conversão em entidades estruturadas.
- **Persistência Automatizada:** Armazenamento automático dos dados consultados no banco de dados local.
- **Geração Automática de Schemas:** Configuração de ciclo de vida do banco orientada a desenvolvimento (`ddl-auto=update`), permitindo que as tabelas reflitam as entidades automaticamente.

## 🧪 Qualidade de Código e Testes Unitários

Visando garantir a estabilidade das regras de mapeamento e comportamento, a aplicação possui cobertura de testes unitários focados na camada de serviço (`Service`).

- **Mocks Isolados:** Utilização do **Mockito** para mocar o cliente HTTP e a camada de repositório, garantindo que os testes unitários rodem em milissegundos sem depender da API externa ou de instâncias de banco de dados ativas.
- **Deep Equality com AssertJ:** Validação rigorosa dos dados mapeados utilizando asserções recursivas campo a campo (`usingRecursiveComparison()`), garantindo integridade total entre a estrutura esperada e o resultado gerado.

Para rodar a suíte de testes locais pelo terminal, execute:
```bash
mvn test


**Como Executar o Projeto Localmente**
Pré-requisitos
Java 21 instalado e configurado nas variáveis de ambiente (JAVA_HOME).

PostgreSQL rodando localmente na porta padrão 5432.

Um banco de dados vazio criado no PostgreSQL chamado gov_api.

Passos para Configuração
Clone este repositório para a sua máquina local:
git clone https://github.com/johngitfla/gov-data-api.git

Acesse o diretório raiz do projeto:
cd gov-data-api/demo

Abra o arquivo src/main/resources/application.properties e configure as credenciais de acesso ao seu banco de dados local:
spring.datasource.url=jdbc:postgresql://localhost:5432/gov_api
spring.datasource.username=seu_usuario_postgres
spring.datasource.password=sua_senha_postgres

Compile e execute a aplicação utilizando o Maven Wrapper:
./mvnw spring-boot:run

A API estará ativa e pronta para receber requisições no endereço http://localhost:8080.

Como Testar os Endpoints
Com a aplicação rodando, você pode realizar uma requisição GET através do seu navegador ou de ferramentas como Postman/Insomnia:

GET http://localhost:8080/api/empresas/00000000000191

Fluxo de Execução:
O controller recebe o CNPJ informado.

O Feign Client faz a requisição em tempo real para a Brasil API.

O Service intercepta a resposta, filtra os campos cruciais (CNPJ, Razão Social, Nome Fantasia, Logradouro, Município) e popula a entidade.

O Repository grava o registro no PostgreSQL.

Os dados salvos são retornados em formato JSON estruturado na resposta.
