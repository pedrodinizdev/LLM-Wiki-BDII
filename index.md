---
okf_version: "0.3"
title: Laboratórios de Banco de Dados II
description: Conceitos estudados em BDII e aplicações no BearShelf.
---

# Laboratórios de Banco de Dados II

- [BearShelf e os laboratórios de Banco de Dados II](wiki/bearshelf.md) - Relações entre o domínio de biblioteca digital e as decisões de modelagem, acesso, cache, armazenamento e consistência.
- [Row Level Security](wiki/rls.md) - Como as políticas de usuario e biblioteca vinculam o acesso ao leitor autenticado.
- [Modelagem orientada a documentos](wiki/mongodb.md) - Coleções, documentos incorporados e referências do catálogo e da biblioteca pessoal do BearShelf no MongoDB.
- [Escalabilidade de bancos de dados](wiki/escalabilidade.md) - Como escolher entre índices, cache, réplicas, particionamento e sharding conforme o gargalo.
- [Cache-aside com Redis e Spring](wiki/cache-aside.md) - Como as consultas individuais e por usuário reaproveitam o progresso de leitura e quando o cache é atualizado.
- [Object Store no projeto](wiki/object-store.md) - Como a API envia a capa ao bucket e grava a chave no cadastro do livro.
- [Transações e consistência em sistemas distribuídos](wiki/acid-base-cap-pacelc.md) - ACID, bloqueio otimista e escolhas entre consistência, disponibilidade e latência em sistemas distribuídos.
