---
title: Transações e consistência em sistemas distribuídos
description: ACID, bloqueio otimista e escolhas entre consistência, disponibilidade e latência em sistemas distribuídos.
type: aula
sources:
  - resource: ../raw/acid-base-cap-pacelc.pdf
  - resource: ../raw/atividades-classroom.txt
---

# Transações e consistência em sistemas distribuídos

## ACID e BASE

ACID descreve garantias de uma transação. A **atomicidade** mantém juntas as operações que devem ser confirmadas ou desfeitas. A **consistência** exige que a transação preserve as regras de integridade. O **isolamento** controla a interferência entre transações concorrentes. A **durabilidade** preserva os efeitos de uma transação confirmada diante das falhas cobertas pelo banco.

BASE reúne disponibilidade básica, estado flexível e consistência eventual. Em um sistema replicado, duas leituras podem observar valores diferentes enquanto uma atualização se propaga. Na ausência de novas escritas, as réplicas tendem a convergir.

## Bloqueio otimista

O bloqueio otimista detecta conflitos no momento da atualização. A operação lê uma versão do registro e só grava se essa versão continuar sendo a atual. Se outra transação já alterou o registro, a condição deixa de ser satisfeita e a aplicação trata o conflito em vez de sobrescrever silenciosamente a alteração anterior.

Em um exemplo didático do domínio de leitura, duas sessões consultam o mesmo progresso na versão 7. A primeira confirma uma atualização e produz a versão 8. A segunda precisa considerar esse novo estado antes de confirmar sua própria edição. O material de aula compara esse mecanismo com bloqueio pessimista nas páginas 30–36.

Em um modelo com coluna `versao`, a atualização condicional pode ser expressa assim:

```sql
-- Exemplo didático de versionamento para uma leitura.
UPDATE leitura
SET pagina_atual = :nova_pagina,
    versao = versao + 1
WHERE id_usuario = :usuario_id
  AND id_livro = :livro_id
  AND versao = :versao_lida;
```

Uma linha atualizada indica que a versão esperada coincidiu. Nenhuma linha atualizada exige distinguir um conflito de versão de um registro inexistente. O controle de versão trata concorrência entre edições; a [invalidação do cache](cache-aside.md) cuida das cópias usadas nas consultas.

## CAP e PACELC

Durante uma partição de rede, dois nós podem continuar funcionando sem conseguir trocar mensagens. Pelo teorema CAP, um sistema distribuído não consegue garantir simultaneamente uma visão linearizável dos dados e uma resposta a toda requisição feita a um nó operacional nessa condição. A consistência em CAP diz respeito ao que os clientes observam entre nós, enquanto a consistência em ACID trata das regras de integridade de uma transação.

PACELC amplia essa análise. Durante a partição (**P**), considera-se a escolha entre disponibilidade (**A**) e consistência (**C**). Em operação normal (**E**, de *else*), considera-se o custo de coordenar réplicas para oferecer consistência (**C**) diante da latência (**L**) dessa coordenação.

## Relação com escalabilidade

Uma réplica de leitura pode responder com um valor anterior enquanto recebe as alterações feitas no primário. Exigir que a leitura observe a última escrita pode exigir coordenação adicional e aumentar a latência. Esse é um caso da escolha descrita pelo PACELC.

## Disponibilidade e baixa latência

O laboratório de 4 de novembro associa bloqueio otimista a uma estratégia de disponibilidade e baixa latência para um endpoint. No domínio do BearShelf, o [cache de leituras](cache-aside.md) permite discutir como atender consultas repetidas com menos acessos ao PostgreSQL. Réplicas, filas e coordenação entre nós ampliam essa análise na [pesquisa de escalabilidade](escalabilidade.md).

Uma resposta rápida a partir de uma cópia exige definir sua atualização e expiração. A disponibilidade de um endpoint também depende de suas dependências e de como ele responde a falhas; a classificação de CAP exige considerar o comportamento durante partições de rede.

## Referências

[ACID, BASE, CAP e PACELC — material de aula](../raw/acid-base-cap-pacelc.pdf): páginas 10–45 sobre ACID, 52–76 sobre CAP, 77–94 sobre BASE e modelos de consistência, e 95–100 sobre PACELC. A numeração corresponde às páginas do PDF, incluindo as etapas de animação.

[Enunciado de ACID, CAP](../raw/atividades-classroom.txt) · [Escalabilidade de bancos de dados](escalabilidade.md)

[Índice](../index.md)
