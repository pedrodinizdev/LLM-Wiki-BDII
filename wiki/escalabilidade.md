---
title: Escalabilidade de bancos de dados
description: Estratégias de otimização e distribuição de bancos de dados estudadas na pesquisa Escalando BD.
type: pesquisa
sources:
  - resource: ../raw/escalabilidade.pptx
  - resource: ../raw/atividades-classroom.txt
---

# Escalabilidade de bancos de dados

Escalabilidade é a capacidade de um sistema acompanhar o crescimento da carga, do volume de dados ou do número de usuários mantendo o desempenho esperado. A atividade *Pesquisa Escalando BD*, de 9 de setembro, reúne um estudo dessas estratégias e uma apresentação sobre o tema.

A análise começa pelo gargalo: uma consulta lenta, muitas leituras repetidas e falta de capacidade de escrita têm causas diferentes.

| Situação investigada | Estratégia estudada | Custo ou limite |
|---|---|---|
| Uma consulta percorre registros demais | Inspecionar o plano e avaliar um índice nas colunas usadas para filtrar | Índices ocupam espaço e aumentam o custo das escritas. |
| Muitas requisições abrem conexões | Reaproveitar conexões em um pool | O limite do pool precisa caber na capacidade do banco. |
| O mesmo dado é lido muitas vezes | Usar [cache-aside](cache-aside.md) | A cópia exige expiração e invalidação. |
| O volume de leituras supera a capacidade do primário | Encaminhar consultas a réplicas | Uma réplica atrasada pode mostrar o valor anterior. |
| Consultas por período acessam uma tabela muito grande | Particionar por faixa para consultar apenas os períodos relevantes | O benefício depende dos filtros usados. |
| A carga precisa ser dividida entre máquinas | Distribuir registros entre shards | A chave de distribuição pode concentrar tráfego e dificultar consultas entre nós. |

Aumentar memória ou CPU de uma máquina é escala vertical. Distribuir a carga entre máquinas é escala horizontal. A apresentação também discute filas para processar tarefas que podem terminar depois da resposta e armazenamento especializado para cada tipo de dado.

## Referências

[Apresentação da pesquisa](../raw/escalabilidade.pptx), slides 2–4 sobre diagnóstico e otimização, 5–8 sobre cache, réplicas e distribuição, 9–11 sobre filas e armazenamento, e 12 para as referências.

[Índice](../index.md)
