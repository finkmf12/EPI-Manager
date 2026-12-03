- 3FN: elimina dependências transitivas.
A ideia principal da 3FN é: cada informação deve depender da chave primária, da chave inteira e de nada além da chave.



# Colinha para apresentação — Normalização de Banco de Dados

**Estudo de caso:** Loja de roupas  
**Conteúdo:** 1ª, 2ª e 3ª Formas Normais  
**Curso:** Técnico em Desenvolvimento de Sistemas — Banco de Dados

> Material de apoio para os integrantes da equipe. As falas são curtas para ajudar durante a apresentação; expliquem com suas próprias palavras.

## Slide 1 — Introdução

“Nosso trabalho fala sobre normalização de banco de dados, usando como exemplo uma loja de roupas. Vamos apresentar as três formas normais: 1FN, 2FN e 3FN.”

## Slide 2 — O que é normalização?

“Normalização é uma forma de organizar os dados no banco, evitando informações repetidas e erros. Assim, fica mais fácil cadastrar, alterar e excluir informações.”

## Slide 3 — Problemas que a normalização evita

“A normalização evita a repetição de informações e problemas na inserção, atualização e exclusão de dados. Por exemplo, não precisamos alterar o telefone de um cliente em várias vendas.”

## Slide 4 — Tabela não normalizada

“Aqui temos um exemplo de uma tabela desorganizada da loja. Os dados de clientes, vendedores e produtos aparecem repetidos, e isso pode causar inconsistências.”

## Slide 5 — Primeira Forma Normal (1FN)

“Na primeira forma normal, cada campo deve ter apenas um valor. Quando uma venda possui vários produtos, cada produto fica em uma linha individual. A identificação do item usa a chave composta ID Venda mais ID Produto.”

## Slide 6 — Segunda Forma Normal (2FN)

“Na segunda forma normal, eliminamos as dependências parciais da chave composta. Os dados que dependem do produto ficam separados dos dados que dependem da venda. A quantidade depende da combinação completa dos dois.”

## Slide 7 — Tabelas após a 2FN

“Aqui vemos a separação em três tabelas: Produtos, Vendas e Itens_Venda. A tabela Itens_Venda conecta a venda ao produto e registra a quantidade.”

## Slide 8 — Terceira Forma Normal (3FN)

“Na terceira forma normal, separamos informações que dependem de outros atributos que não são chave. Por exemplo, criamos uma tabela própria para as marcas, e o produto guarda apenas o ID da marca.”

## Slide 9 — Estrutura final — 3FN

“Esta é a estrutura final, com seis tabelas: Clientes, Vendedores, Marcas, Produtos, Vendas e Itens_Venda. Cada tabela guarda informações de uma responsabilidade específica.”

## Slide 10 — DER final

“Este diagrama mostra como as tabelas se relacionam. As chaves primárias identificam os registros e as chaves estrangeiras fazem as ligações entre as tabelas. Vendas relaciona clientes e vendedores, enquanto Itens_Venda liga vendas aos produtos.”

## Slide 11 — Conclusão

“Concluímos que a normalização organizou os dados da loja, reduziu repetições e deixou os relacionamentos mais claros. Assim, o banco fica mais organizado e menos sujeito a inconsistências.”

---

## Perguntas que o professor pode fazer

**1. O que é normalização?**  
É o processo de organizar os dados em tabelas para reduzir repetições e evitar inconsistências.

**2. Qual é a diferença entre 1FN, 2FN e 3FN?**
- **1FN:** cada campo possui um único valor e não há grupos repetitivos.
- **2FN:** elimina dependências parciais de uma chave composta.
- **3FN:** elimina dependências transitivas, separando atributos que dependem de outros atributos não-chave.

**3. O que é chave primária (PK)?**  
É o campo — ou conjunto de campos — que identifica cada registro de forma única em uma tabela.

**4. O que é chave estrangeira (FK)?**  
É um campo que referencia a chave primária de outra tabela, criando um relacionamento.

**5. Por que a tabela Itens_Venda usa uma chave composta?**  
Porque a combinação de ID Venda e ID Produto identifica cada produto dentro de uma venda.

**6. Por que criar uma tabela separada para Marcas?**  
Para armazenar o nome da marca em um único lugar. A tabela Produtos guarda o ID da marca como chave estrangeira.

**7. O que significa redundância?**  
É a repetição desnecessária da mesma informação em vários registros.

**8. O que são anomalias?**  
São problemas que podem acontecer ao inserir, atualizar ou excluir dados em uma tabela mal organizada.

## Resumo rápido para memorizar

| Forma normal | Ideia principal |
|---|---|
| **1FN** | Um valor por campo; sem grupos repetitivos. |
| **2FN** | Todos os atributos dependem da chave completa. |
| **3FN** | Atributos não-chave dependem da chave, e não de outros atributos não-chave. |

## Dicas para a equipe

- Não é necessário decorar o texto palavra por palavra.
- Expliquem o exemplo da loja de roupas para deixar cada forma normal mais fácil de entender.
- Se esquecerem uma frase, expliquem a ideia principal com suas próprias palavras.
- **PK** significa chave primária; **FK** significa chave estrangeira.
