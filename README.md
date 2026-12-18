# Lode Manutenções - Backend

API REST para gerenciar equipamentos de poços artesianos (bombas, painéis e tubulações) e registrar a necessidade de manutenção.

O frontend deste projeto está em: https://github.com/leandroghisibs-maker/lodemanutencoes-front

## Tecnologias

- Java 17
- Spring Boot (Web, Data JPA, Validation)
- PostgreSQL
- JUnit 5 e Mockito

## Como rodar

Pré-requisitos: Java 17+ e Docker.

1. Subir o banco de dados:

```
docker compose up -d
```

2. Rodar a aplicação:

```
./mvnw spring-boot:run
```

No Windows: `mvnw.cmd spring-boot:run`

A API fica disponível em `http://localhost:8080`. A tabela é criada automaticamente na primeira execução.

A conexão com o banco está em `src/main/resources/application.properties` (banco `lode`, usuário `lode`, senha `lode123`).

## Endpoints

| Método | Rota | Descrição |
|--------|------|-----------|
| GET | `/equipamentos` | Lista todos os equipamentos |
| GET | `/equipamentos/{id}` | Busca um equipamento |
| POST | `/equipamentos` | Cadastra um equipamento |
| PUT | `/equipamentos/{id}` | Atualiza um equipamento |
| PATCH | `/equipamentos/{id}/status` | Altera somente o status |
| DELETE | `/equipamentos/{id}` | Remove um equipamento |

### Exemplo de equipamento

```json
{
  "nome": "Bomba Submersa 01",
  "tipo": "BOMBA",
  "dataInstalacao": "2024-03-15",
  "status": "OPERACIONAL"
}
```

Valores aceitos:

- `tipo`: `BOMBA`, `PAINEL`, `TUBULACAO`
- `status`: `OPERACIONAL`, `MANUTENCAO_NECESSARIA`, `CRITICO`

### Alterar status

```
PATCH /equipamentos/1/status
{ "status": "CRITICO" }
```

### Erros

Os erros voltam com a mensagem em JSON, por exemplo `{ "erro": "O nome é obrigatório" }`.

- `400`: dados inválidos (nome em branco, tipo ou status inexistente)
- `404`: equipamento não encontrado

## Testes

Os testes unitários ficam em `EquipamentoServiceTest` e usam Mockito, então não precisam do banco:

```
./mvnw test -Dtest=EquipamentoServiceTest
```

Eles cobrem:

- não permitir cadastrar equipamento sem nome
- cadastro com nome válido
- alteração de status
- erro ao alterar status de equipamento que não existe ou com status nulo

## Estrutura

```
src/main/java/br/com/lode/manutencoes
├── config        configuração de CORS
├── controller    endpoints REST
├── exception     exceções e tratamento de erros
├── model         entidade Equipamento e enums
├── repository    acesso ao banco (Spring Data JPA)
└── service       regras de negócio
```
