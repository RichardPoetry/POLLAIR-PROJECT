                        🧠 AirCheck — Documentação Backend


                                📋 Visão Geral

     O AirCheck é um backend desenvolvido em Spring Boot para consultar e disponibilizar informações sobre a
     qualidade do ar de diferentes localidades. Os dados são obtidos diretamente da API externa AirVisual,
     sem necessidade de banco de dados local.

                         🏗️ Estrutura do Projeto


    aircheck/
    ├── src/
    │   ├── main/
    │   │   ├── java/
    │   │   │   └── br/com/aircheck/
    │   │   │       ├── controller/
    │   │   │       ├── model/
    │   │   │       └── service/
    │   │   └── resources/
    │   │       └── application.yml
    │   └── test/  (opcional - testes unitários)
    │
    ├── Dockerfile
    ├── pom.xml
    ├── HELP.md
    ├── .gitignore
    └── mvnw / mvnw.cmd


             📂 Descrição das pastas

    controller/ → contém as classes que recebem as requisições HTTP (endpoints).
    service/ → contém as regras de negócio e chamadas à API AirVisual.
    model/ → classes de dados (DTOs / entidades) para representar as respostas da API.
    resources/ → arquivos de configuração do projeto, como application.yml.


                             💡 Observações

    O backend não utiliza banco de dados (sem PostgreSQL, sem .env).
    Toda a informação é obtida por requisições HTTP à API AirVisual.
    A API Key deve ser configurada manualmente dentro do application.yml.
    O servidor roda por padrão na porta 8080.


                            🌍 Fluxo de funcionamento

    O cliente (frontend ou Postman) envia uma requisição para um dos endpoints do AirCheck.

    O backend chama a API AirVisual, utilizando a api.key configurada.

    A resposta da API externa é tratada e devolvida ao cliente em formato JSON.

                        
