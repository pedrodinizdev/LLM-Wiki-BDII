---
title: Modelagem orientada a documentos
description: Coleções, documentos incorporados e referências do catálogo e da biblioteca pessoal do BearShelf no MongoDB.
type: laboratorio
sources:
  - id: modelo-atlas
    resource: ../raw/modelagem-bearshelf-mongodb.txt
    title: Modelagem do BearShelf consultada no MongoDB Atlas
  - id: aula-mongodb
    resource: ../raw/mongodb.pdf
    title: Material de aula sobre MongoDB
  - resource: ../raw/atividades-classroom.txt
---

# Modelagem orientada a documentos

O MongoDB organiza dados em coleções de documentos BSON. Um documento reúne campos simples, objetos e listas de acordo com os padrões de consulta do sistema. No laboratório de 26 de agosto, a modelagem conceitual de BD1 é adaptada para essa organização.

## Modelo do BearShelf

O banco `bearShelf`, no cluster `Academico`, organiza o domínio nas coleções `Autor`, `Livros` e `Usuario`. O catálogo concentra as fichas dos livros, enquanto o documento do usuário reúne seu cadastro, sua biblioteca e suas leituras.[^modelo-atlas]

| Coleção | Estrutura e papel no domínio |
|---|---|
| `Livros` | `_id`, `titulo`, `anoPublicacao`, `descricao`, `totalPaginas`, `categoria`, `autor` e `nacionalidadeAutor`. Reúne os dados necessários à consulta da ficha. |
| `Usuario` | `_id`, `nome`, `email`, `dataCadastro`, `leituras` e `biblioteca`. Agrupa o cadastro e a organização pessoal do leitor. |
| `Autor` | Integra a organização das coleções do domínio. Nas fichas consultadas, os dados de autoria são representados diretamente em `Livros`. |

## Autoria incorporada ao livro

Os campos `autor` e `nacionalidadeAutor` ficam na própria ficha. Assim, uma consulta ao catálogo recupera os dados de apresentação do livro e de sua autoria no mesmo documento. A categoria também é representada como um campo da ficha.

O exemplo a seguir ilustra os campos observados; o identificador é didático.

```json
{
  "_id": { "$oid": "000000000000000000000001" },
  "titulo": "O hobbit",
  "anoPublicacao": 1937,
  "descricao": "Uma jornada de Bilbo Bolseiro pela Terra-média.",
  "totalPaginas": 310,
  "categoria": "Fantasia e Aventura",
  "autor": "J. R. R. Tolkien",
  "nacionalidadeAutor": "Britanica"
}
```

## Biblioteca e leituras do usuário

`biblioteca` e `leituras` são objetos incorporados ao documento `Usuario`. Cada entrada contém `titulo` e `livroId`. O título permite apresentar o item na coleção pessoal; o `ObjectId` relaciona a entrada à ficha da coleção `Livros`.

```json
{
  "biblioteca": {
    "livroQuinto": {
      "titulo": "O hobbit",
      "livroId": { "$oid": "000000000000000000000001" }
    }
  },
  "leituras": {
    "livroDois": {
      "titulo": "O hobbit",
      "livroId": { "$oid": "000000000000000000000001" }
    }
  }
}
```

Esse trecho representa a combinação de **incorporação** e **referência**: a organização pessoal pertence ao documento do leitor, e a ficha completa do livro é identificada por `livroId`. As entradas são campos de objetos, com nomes como `livroUm` e `livroPrimeiro`.

## Critérios de modelagem

A aula relaciona a incorporação aos dados acessados em conjunto e a referência à autonomia e ao crescimento das entidades. No BearShelf, consultar a biblioteca a partir do usuário favorece a incorporação; manter uma ficha de catálogo compartilhada favorece a referência por identificador.[^aula-mongodb]

Representar o título na biblioteca e a autoria no livro cria cópias úteis para consulta. A manutenção dessas cópias faz parte da decisão de modelagem: uma alteração no dado de origem precisa considerar os documentos que também o representam. O volume das bibliotecas e os padrões de acesso orientam essa escolha conforme o sistema cresce.

## Relações com os outros laboratórios

A [visão geral do BearShelf](bearshelf.md) conecta o modelo documental à organização do domínio. No modelo relacional, [RLS](rls.md) delimita o acesso às linhas da biblioteca pessoal. O [cache de leituras](cache-aside.md) trata o progresso consultado na API, e o [Object Store](object-store.md) mantém as capas associadas ao catálogo.

[^modelo-atlas]: [Registro da modelagem do BearShelf](../raw/modelagem-bearshelf-mongodb.txt), consulta ao Data Explorer em 11 de dezembro de 2026.
[^aula-mongodb]: [Material de MongoDB](../raw/mongodb.pdf), slides 3–7 e 17–22: documentos, padrões de consulta, incorporação e referência.

[Índice](../index.md)
