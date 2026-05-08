📄 Descrição

O BlueBank é uma API REST de carteira digital robusta, desenvolvida para gerenciar transações financeiras entre usuários. 
O projeto simula um ambiente bancário real onde usuários comuns podem enviar e receber dinheiro, enquanto lojistas apenas recebem.
A aplicação foca intensamente na integridade dos dados através de transações atômicas, segurança via tokens JWT e uma arquitetura limpa utilizando DTOs para proteção de dados sensíveis.

🚀 Tecnologias Utilizadas

Linguagem: Java 17/21

- Framework: Spring Boot 3
- Segurança: Spring Security & JWT (JSON Web Token)
- Peristência: Spring Data JPA & Hibernate
- Banco de Dados: MySQL / MariaDB
- Produtividade: Lombok & Gradle

🛠️ Arquitetura e Padrões

O projeto segue o padrão de Camadas, garantindo uma separação clara de responsabilidades:

- Controller: Gerencia as rotas e a entrada de dados.
- Service: Contém as regras de negócio (Validação de saldo, tipo de usuário e autorização).
- Repository: Interface de comunicação direta com o banco de dados.
- DTO (Data Transfer Object): Utilizado para entrada e saída de dados, evitando a exposição de entidades do banco e senhas.

🔒 Regras de Negócio Implementadas

- Tipos de Usuário: O sistema diferencia usuários COMMON (podem enviar e receber) de MERCHANT (apenas recebem).
- Validação de Saldo: Antes de qualquer transação, o sistema verifica se o pagador possui fundos suficientes.
- Transações Atômicas: Caso ocorra qualquer erro durante o envio ou recebimento, o sistema realiza um rollback automático via @Transactional, garantindo que o dinheiro não "desapareça".
- Segurança: Todas as rotas de transação são protegidas. É necessário realizar login para obter um Bearer Token válido.

🛣️ Endpoints Principais

  Método  |    Endpoint     |          Descrição                      |  Acesso:

  POST    |  /auth/register |  Cadastro de novos usuários e lojistas  | Público
  POST,   |  /auth/login,   | Autenticação e geração de Token JWT.    | Público
  POST    |  /transactions, |  Realiza transferência entre contas.    | Autenticado

🔧 Como Executar o Projeto

Clone o repositório:

Bash  git clone https://github.com/seu-usuario/bluebank-wallet-api.git

Configure as credenciais do seu banco de dados MySQL no arquivo src/main/resources/application.properties.

Execute a aplicação via IntelliJ ou terminal:

Bash  ./mvnw spring-boot:run

Utilize o Apidog ou Postman para realizar as chamadas aos endpoints.

🎓 Aprendizados 

Durante o desenvolvimento, foram superados desafios técnicos como:

Prevenção de Recursão Infinita na serialização JSON com @JsonIgnore e DTOs.
Configuração de filtros customizados no Spring Security.
Manipulação de Exceções Globais para retornos HTTP amigáveis.

Desenvolvido por Mayko Fiel dos Anjos Santos

Estudante de Engenharia de Software focado em Backend Java.
