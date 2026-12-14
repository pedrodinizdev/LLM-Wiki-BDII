---
title: Cache-aside com Redis e Spring
description: Como as consultas individuais e por usuário reaproveitam o progresso de leitura e quando o cache é atualizado.
type: laboratorio
sources:
  - resource: ../raw/implementacao/acid-dd677c0/LeituraService.java
  - resource: ../raw/implementacao/cache-expiracao.properties
  - resource: ../raw/atividades-classroom.txt
---

# Cache-aside com Redis e Spring

O laboratório de 23 de setembro aborda cache-aside. Pense em um leitor que parou na página 42. Na primeira consulta, se a chave estiver ausente do Redis, o Spring executa a consulta ao PostgreSQL e guarda uma cópia da resposta. Enquanto a entrada estiver válida, uma nova consulta com a mesma chave pode devolver essa cópia. O PostgreSQL mantém o progresso persistente.

## Aplicação na API

| Operação em Leitura | Comportamento implementado |
|---|---|
| Buscar um progresso | Consulta o cache individual pela combinação de usuário e livro. |
| Listar os progressos | Usa outro cache, identificado pelo usuário. |
| Iniciar leitura | Invalida a lista do usuário para que seja reconstruída. |
| Atualizar a página | Atualiza o item individual e invalida a lista. |
| Excluir pela rota de leitura | Invalida o item e a lista. |

A configuração de exemplo define um prazo de 60 segundos para a entrada no Redis. Depois da expiração, a próxima consulta busca o progresso no PostgreSQL e volta a preencher o cache.

O laboratório de 23 de setembro propõe aplicar cache-aside a um caso de uso de um endpoint. No serviço de leitura, o cache atende às consultas de progresso, que podem se repetir entre duas atualizações. Reaproveitar a resposta reduz as consultas repetidas ao PostgreSQL.

## Chaves e ciclo de vida

`leituraUnica` usa a combinação de usuário e livro; `leiturasPorUsuario` usa o identificador do usuário. As anotações `@Cacheable`, `@CachePut` e `@CacheEvict` coordenam a consulta, a atualização e a invalidação dessas entradas no Spring.

Reaproveitar uma resposta em memória contribui para a baixa latência do endpoint. O TTL e a invalidação determinam por quanto tempo uma cópia pode ser reutilizada. Esse ciclo de vida relaciona a reutilização das respostas à atualização dos dados persistentes.

## Relação com o controle de concorrência

Na atualização do progresso, `atualizarProgresso` executa `saveAndFlush` dentro de `@Transactional`. O campo `@Version` da entidade `Leitura` participa da verificação de conflitos de escrita, e o tratamento da API responde com HTTP 409 quando ocorre um conflito de versão. O [bloqueio otimista](acid-base-cap-pacelc.md#bloqueio-otimista-do-progresso-de-leitura) coordena a gravação no banco; as anotações de cache controlam as cópias de consulta.

## Referências

[Serviço de leitura](../raw/implementacao/acid-dd677c0/LeituraService.java), revisão `dd677c0` do BearShelf. [Configuração de expiração](../raw/implementacao/cache-expiracao.properties).

[Enunciado do laboratório da disciplina](../raw/atividades-classroom.txt)

[Índice](../index.md)
