📚 Literalura
Literalura é uma aplicação Java com Spring Boot que consome a API do OMDb para buscar informações sobre filmes e literatura adaptada. O projeto foi desenvolvido com foco em aprendizado, boas práticas e integração com serviços externos.

🚀 Funcionalidades
🔍 Busca de filmes por título via API OMDb

📦 Persistência de dados com Spring Data JPA

🧠 Mapeamento de JSON para objetos Java com Jackson

🛠️ Arquitetura em camadas (Model, Repository, Service, Principal)

🧰 Tecnologias utilizadas
Java 17

Spring Boot

Maven

OMDb API

Jackson

H2 Database (ou outro, se preferir)

📦 Como executar o projeto
Clone o repositório:

bash
git clone https://github.com/VahissaRafaely/literalura.git
Navegue até o diretório:

bash
cd literalura
Execute com Maven:

bash
./mvnw spring-boot:run
Acesse a aplicação (se houver interface ou API):

Código
http://localhost:8080
🔐 Configuração da API OMDb
No arquivo application.properties, insira sua chave da API:

properties
omdb.api.key=SUA_API_KEY_AQUI
🧪 Testes
O projeto inclui testes básicos com JUnit. Para executá-los:

bash
./mvnw test
📄 Licença
Este projeto está sob a licença MIT. Veja o arquivo LICENSE para mais detalhes.

✍️ Autor
Feito com @VahissaRafaely
