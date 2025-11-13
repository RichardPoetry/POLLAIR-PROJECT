
                                                PollAir

O PollAir é uma aplicação que utiliza a API IQAir AirVisual para exibir em tempo real a qualidade do ar e as condições climáticas de uma cidade.
A proposta é oferecer uma interface simples e visual para que qualquer pessoa possa entender rapidamente se o ar que está respirando é saudável ou não.

                                     Tecnologias Utilizadas

Flutter: Framework principal para o desenvolvimento da interface

Dart: Linguagem de programação

HTTP Package: Comunicação com a API AirVisual



                                             Objetivo do Projeto

Criar uma interface moderna e intuitiva que apresente os dados ambientais de forma clara e acessível, facilitando a conscientização sobre a qualidade do ar nas cidades.

Como Rodar o Projeto

Entre na pasta do projeto:

cd pollair-frontend


Instale as dependências:

flutter pub get

Execute o app:

flutter run


Certifique-se de que o backend está rodando localmente ou no IP configurado no arquivo api_service.dart.

 Integração com o Backend

O PollAir Front se comunica com uma API REST desenvolvida em Spring Boot.
Para garantir o funcionamento correto, altere o endereço base no arquivo api_service.dart:

static const String baseUrl = "http://SEU_IP:8080/pollution";


   O IP deve ser o mesmo da máquina onde o backend está rodando (use o IP local se estiver testando no celular físico).

         Testes e Ambiente

O app foi testado nos seguintes ambientes:

Emulador Android (Pixel 6)

Dispositivo físico via debug USB

