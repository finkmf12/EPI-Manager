# Integração de consulta de CNPJ

O EPI Manager consulta dados públicos de empresas pela BrasilAPI, usando o endpoint `GET https://brasilapi.com.br/api/cnpj/v1/{cnpj}`.

## Fluxo

1. O usuário informa o CNPJ no cadastro da empresa.
2. O React chama `GET /api/v1/public/cnpj/{cnpj}` no backend EPI Manager.
3. O Spring Boot valida formato e dígitos verificadores e consulta a BrasilAPI.
4. A interface recebe razão social, nome fantasia, situação cadastral, município e UF.
5. O backend também repete a consulta durante o cadastro e só permite CNPJ com situação `ATIVA`.

A chamada externa acontece exclusivamente no servidor. O navegador não acessa diretamente a BrasilAPI.

## Respostas

- `200`: dados cadastrais encontrados.
- `400`: CNPJ inválido.
- `404`: CNPJ não encontrado.
- `409`: empresa encontrada, mas não está ATIVA (durante o cadastro).
- `503`/erro interno: serviço externo indisponível; tente novamente.

## Demonstração

O identificador reservado `DEMO0000000000` continua disponível para o ambiente de demonstração e não é enviado à BrasilAPI. Ele não representa um CNPJ real.

## Observações

A BrasilAPI é um serviço comunitário de terceiros que disponibiliza dados de fontes públicas; não é uma API oficial operada diretamente pela Receita Federal. A consulta depende da disponibilidade e atualização da fonte externa. O resultado cadastral não substitui uma certidão oficial.
