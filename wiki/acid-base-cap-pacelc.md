---
title: Transações e consistência em sistemas distribuídos
description: Fundamentos de ACID, BASE, CAP e PACELC e introdução ao controle de concorrência.
type: aula
sources:
  - resource: ../raw/acid-base-cap-pacelc.pdf
  - resource: ../raw/atividades-classroom.txt
---

# Transações e consistência em sistemas distribuídos

Transações agrupam operações sobre dados e definem as garantias de sua execução. Em sistemas distribuídos, a comunicação entre nós acrescenta questões sobre replicação, falhas de rede e tempo de resposta. ACID, BASE, CAP e PACELC permitem estudar essas garantias e as escolhas envolvidas.

## ACID

ACID reúne quatro propriedades de uma transação:

| Propriedade | Significado |
|---|---|
| Atomicidade | As operações da transação são confirmadas ou desfeitas como uma unidade. |
| Consistência | A transação preserva as regras de integridade definidas para os dados. |
| Isolamento | O nível de isolamento determina quais interferências entre transações concorrentes são permitidas. |
| Durabilidade | Os efeitos de uma transação confirmada são preservados diante das falhas cobertas pelo banco. |

## Controle de concorrência

Transações concorrentes podem consultar e alterar os mesmos dados. O controle de concorrência organiza essa interação para preservar as garantias exigidas pela operação.

O **bloqueio pessimista** coordena o acesso por meio de bloqueios. O **bloqueio otimista** verifica se o dado mudou desde sua leitura, frequentemente por meio de uma versão. Quando detecta uma alteração concorrente, a aplicação trata o conflito antes de confirmar uma edição baseada no estado anterior.

## BASE e consistência eventual

BASE reúne disponibilidade básica, estado flexível e consistência eventual. Enquanto uma atualização se propaga, as réplicas podem apresentar valores diferentes. Na ausência de novas escritas e com a propagação das alterações, elas convergem.

Consistência eventual descreve essa convergência; ela não estabelece, por si só, um prazo fixo para que todas as réplicas apresentem o mesmo estado.

## CAP

Uma partição de rede ocorre quando grupos de nós deixam de se comunicar. Nessa condição, o teorema CAP estabelece que um sistema distribuído não pode garantir simultaneamente consistência linearizável e disponibilidade para toda requisição feita a um nó operacional.

A consistência de CAP trata da visão dos dados observada pelos clientes. A consistência de ACID trata da preservação das regras de integridade de uma transação. Embora compartilhem o nome, essas propriedades descrevem garantias diferentes.

## PACELC

PACELC amplia a análise das escolhas em sistemas replicados:

- Durante uma partição (**P**), considera-se a relação entre disponibilidade (**A**) e consistência (**C**).
- Em operação normal (**E**, de *else*), considera-se a relação entre latência (**L**) e consistência (**C**).

Coordenar réplicas para garantir uma visão consistente pode aumentar o tempo de resposta. A análise dessas escolhas depende da configuração do sistema e das garantias exigidas por cada operação.

## Referências

[ACID, BASE, CAP e PACELC — material de aula](../raw/acid-base-cap-pacelc.pdf): páginas 10–45 sobre ACID e concorrência, 52–76 sobre CAP, 77–94 sobre BASE e modelos de consistência, e 95–100 sobre PACELC. A numeração corresponde às páginas do PDF, incluindo as etapas de animação.

[Índice](../index.md)
