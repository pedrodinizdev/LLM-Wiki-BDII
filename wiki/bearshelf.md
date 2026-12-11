---
title: BearShelf e os laboratórios de Banco de Dados II
description: Relações entre o domínio de biblioteca digital e as decisões de modelagem, acesso, cache, armazenamento e consistência.
type: projeto
sources:
  - resource: ../raw/atividades-classroom.txt
  - resource: ../raw/modelagem-bearshelf-mongodb.txt
  - resource: ../raw/implementacao/LeituraService.java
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
| Sustentar o crescimento de consultas e dados | Diagnóstico, índices, cache, réplicas e distribuição | [Escalabilidade](escalabilidade.md) |
| Analisar atualizações concorrentes e sistemas distribuídos | ACID, bloqueio otimista, BASE, CAP e PACELC | [Transações e consistência](acid-base-cap-pacelc.md) |

## Um livro, diferentes responsabilidades

O catálogo descreve o livro; a biblioteca expressa o vínculo pessoal com ele. No MongoDB, `livroId` relaciona os objetos do leitor à ficha do catálogo. No SQL de RLS, o vínculo da biblioteca é selecionado pelo usuário da sessão. A imagem da capa tem outra responsabilidade: seus bytes ficam no armazenamento de objetos, enquanto o cadastro mantém a chave usada para localizá-la.

## Consulta e atualização

A consulta de progresso pode ser atendida pelo cache enquanto a entrada estiver válida. Uma atualização grava o progresso persistente e ajusta os caches correspondentes. Esse fluxo conecta o estudo de desempenho às garantias de consistência: reduzir consultas repetidas exige definir o ciclo de vida das cópias.

O bloqueio otimista acrescenta outra perspectiva ao domínio: detectar quando duas edições partem da mesma versão de um dado. Sua mecânica é apresentada na página de [transações e consistência](acid-base-cap-pacelc.md#bloqueio-otimista).

## Percursos de leitura

Para estudar a organização dos dados, siga [MongoDB](mongodb.md) e [RLS](rls.md). Para estudar o caminho de uma requisição, siga [cache-aside](cache-aside.md) e [Object Store](object-store.md). Para comparar estratégias e garantias, siga [escalabilidade](escalabilidade.md) e [ACID, BASE, CAP e PACELC](acid-base-cap-pacelc.md).

[Fontes do acervo](../docs/origens.md) · [Índice](../index.md)
