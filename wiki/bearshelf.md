---
title: BearShelf e os laboratórios de Banco de Dados II
description: Domínio da biblioteca digital e aplicações de modelagem, controle de acesso, transações, cache e armazenamento.
type: projeto
sources:
  - resource: ../raw/atividades-classroom.txt
  - resource: ../raw/modelagem-bearshelf-mongodb.txt
  - resource: ../raw/implementacao/acid-dd677c0/LeituraService.java
  - resource: ../raw/implementacao/acid-dd677c0/Leitura.java
  - resource: ../raw/implementacao/CapaService.java
---

# BearShelf e os laboratórios de Banco de Dados II

O BearShelf organiza um catálogo de livros e a biblioteca pessoal de cada leitor. Esse domínio serve de referência para estudar como representar relações, controlar acesso, reaproveitar consultas e armazenar arquivos nas atividades de Banco de Dados II.

## Do domínio às decisões de dados

| Necessidade do BearShelf | Conceito relacionado | Página |
|---|---|---|
| Reunir livros, autoria e biblioteca do leitor | Coleções, incorporação e referência | [Modelagem MongoDB](mongodb.md) |
| Vincular o acesso à biblioteca ao usuário autenticado | Políticas por linha e identidade da sessão | [Row Level Security](rls.md) |
| Consultar repetidamente o progresso de leitura | Cache por usuário e livro, TTL e invalidação | [Cache-aside](cache-aside.md) |
| Guardar e localizar as imagens das capas | Bucket, chave do objeto e metadados no banco | [Object Store](object-store.md) |
| Coordenar atualizações do progresso de leitura | Transações, versionamento e resposta a conflitos concorrentes | [ACID e bloqueio otimista](acid-base-cap-pacelc.md) |

## Um livro, diferentes responsabilidades

O catálogo descreve o livro; a biblioteca expressa o vínculo pessoal com ele. No MongoDB, `livroId` relaciona os objetos do leitor à ficha do catálogo. No SQL de RLS, o vínculo da biblioteca é selecionado pelo usuário da sessão. A imagem da capa tem outra responsabilidade: seus bytes ficam no armazenamento de objetos, enquanto o cadastro mantém a chave usada para localizá-la.

## Consulta e atualização

A consulta de progresso pode ser atendida pelo cache enquanto a entrada estiver válida. Uma atualização grava o progresso persistente e ajusta os caches correspondentes. O versionamento de `Leitura` verifica conflitos entre transações que atualizam o mesmo progresso. Quando esse conflito ocorre, a API retorna HTTP 409. A página de [transações e consistência](acid-base-cap-pacelc.md) descreve a relação entre `@Transactional`, `@Version` e a gravação do progresso. O ciclo de vida das cópias é tratado na página de [cache-aside](cache-aside.md).

## Percursos de leitura

Para estudar a organização dos dados, siga [MongoDB](mongodb.md) e [RLS](rls.md). Para estudar o caminho de uma requisição, siga [cache-aside](cache-aside.md) e [Object Store](object-store.md).

A [pesquisa sobre escalabilidade](escalabilidade.md) apresenta estratégias gerais de crescimento de sistemas. Os fundamentos de BASE, CAP e PACELC complementam o estudo de [transações e consistência](acid-base-cap-pacelc.md).

[Fontes do acervo](../docs/origens.md) · [Índice](../index.md)
