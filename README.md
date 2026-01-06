# Desafio Backend - CRUD de Vendedores (Casas Bahia)

## Requisitos
- Java 21
- Maven

## Rodando
mvn spring-boot:run

## Swagger
http://localhost:8080/swagger-ui/index.html

## H2 Console
http://localhost:8080/h2-console  
JDBC URL: jdbc:h2:mem:desafio  
User: sa  
Password: (vazio)

## Fluxo assíncrono
POST /vendedores retorna 202 (Accepted) com a matrícula.

O processamento ocorre em background:
- Validação CPF/CNPJ conforme tipo de contratação
- Validação da filial (client mock)

Consultar depois em:
GET /vendedores/{matricula}  
para ver status PROCESSADO/ERRO.

## Formato de data
O campo `dataNascimento` deve ser enviado no formato:
yyyy-MM-dd

## Testes
- Teste unitário do service (Mockito)
- Teste de integração da API (Spring Boot + H2)

## Exemplos de Payloads
Os exemplos de payloads utilizados para validação da API
estão disponíveis no arquivo:

docs/payloads-teste-api-vendedores.pdf
