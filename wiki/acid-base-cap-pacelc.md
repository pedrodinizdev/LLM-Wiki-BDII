---
title: Transações e consistência em sistemas distribuídos
description: Garantias transacionais e bloqueio otimista no BearShelf, com fundamentos de ACID, BASE, CAP e PACELC.
type: laboratorio
sources:
  - resource: ../raw/acid-base-cap-pacelc.pdf
  - resource: ../raw/atividades-classroom.txt
  - id: leitura-versionada
    resource: ../raw/implementacao/acid-dd677c0/Leitura.java
  - id: servico-leitura
    resource: ../raw/implementacao/acid-dd677c0/LeituraService.java
  - id: conflitos-http
    resource: ../raw/implementacao/acid-dd677c0/TratadorDeErros.java
  - id: servico-autor
    resource: ../raw/implementacao/acid-dd677c0/AutorService.java
  - id: servico-categoria
    resource: ../raw/implementacao/acid-dd677c0/CategoriaService.java
  - id: servico-livro
    resource: ../raw/implementacao/acid-dd677c0/LivroService.java
  - id: esquema-relacional
    resource: ../raw/implementacao/acid-dd677c0/schema.sql
  - id: rota-leitura
    resource: ../raw/implementacao/acid-dd677c0/LeituraController.java
  - id: jpa-version
    resource: https://jakarta.ee/specifications/persistence/3.2/apidocs/jakarta.persistence/jakarta/persistence/Version.html
  - id: spring-transacoes
    resource: https://docs.spring.io/spring-framework/reference/data-access/transaction/declarative/rolling-back.html
  - id: jpa-flush
    resource: https://docs.spring.io/spring-data/jpa/reference/api/java/org/springframework/data/jpa/repository/JpaRepository.html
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

## Aplicação no BearShelf

A implementação de referência é a revisão `dd677c0` da branch `dev`, que reúne as operações transacionais dos serviços e o bloqueio otimista do progresso de leitura. Os serviços de autores e categorias delimitam cadastros, atualizações e exclusões com `@Transactional`; a exclusão de livros também possui essa fronteira. No serviço de leitura, a atualização de progresso executa a consulta, a validação e a gravação dentro de uma transação.[^servico-autor][^servico-categoria][^servico-livro][^servico-leitura]

| Propriedade | Relação com a implementação |
|---|---|
| Atomicidade | As operações sobre o banco executadas dentro do método transacional compõem uma unidade. Uma exceção de execução que se propaga pela fronteira transacional aciona o rollback pelas regras padrão do Spring. |
| Consistência | As validações do serviço verificam o intervalo da página atual. Chaves primárias e estrangeiras do modelo relacional definem a identidade dos registros e suas relações. |
| Isolamento | A execução concorrente é coordenada pelo banco, e o versionamento da entidade acrescenta a detecção de conflitos ao atualizar o mesmo progresso. |
| Durabilidade | A confirmação da transação é realizada pelo PostgreSQL; a preservação dos dados após o commit pertence às garantias de persistência do SGBD. |

O limite de `paginaAtual` é validado entre zero e o total de páginas do livro. O esquema relacional identifica uma leitura pela combinação de usuário e livro e referencia seus respectivos cadastros.[^servico-leitura][^esquema-relacional] As regras de rollback pertencem ao gerenciamento de transações do Spring.[^spring-transacoes]

## Bloqueio otimista do progresso de leitura

A entidade `Leitura` possui um atributo `Long versao`, mapeado para a coluna `versao` e anotado com `@Version`.[^leitura-versionada]

```java
@Version
@Column(name = "versao", nullable = false)
private Long versao;
```

A persistência utiliza essa versão para verificar se a entidade foi modificada entre sua leitura e a tentativa de gravação. Se a versão no banco já mudou, ocorre um conflito de bloqueio otimista.[^jpa-version]

Na rota `PATCH /leitura/usuario/{usuarioId}/livro/{livroId}`, o fluxo é:

1. Localizar a leitura pela combinação de usuário e livro.
2. Validar a página solicitada conforme o total de páginas do livro.
3. Alterar a página atual e o instante de último acesso.
4. Executar `leituraRepository.saveAndFlush(leitura)`.
5. Devolver a representação do progresso quando a operação é concluída.

O controller encaminha a requisição a `atualizarProgresso`.[^rota-leitura] O `saveAndFlush` salva a entidade e sincroniza as alterações pendentes com o banco dentro da transação; a confirmação da transação ocorre no commit.[^servico-leitura][^jpa-flush]

### Duas atualizações concorrentes

Considere duas transações, A e B, que carregam a mesma leitura na versão 7. A grava sua atualização e confirma a versão seguinte. Quando B tenta gravar com a versão que havia carregado, a verificação detecta que o registro mudou. Assim, uma edição baseada no estado anterior é tratada como conflito.[^jpa-version]

O `TratadorDeErros`, anotado com `@RestControllerAdvice`, converte `ObjectOptimisticLockingFailureException` em **HTTP 409 Conflict**, com uma mensagem para atualizar os dados e tentar novamente. O mesmo componente trata violações de integridade do banco com HTTP 409.[^conflitos-http]

## Relação com o cache de leituras

O bloqueio otimista verifica as escritas concorrentes no registro persistente. O [cache-aside](cache-aside.md) atende às consultas repetidas do progresso. Na atualização, `@CachePut` usa a chave de usuário e livro em `leituraUnica`, e `@CacheEvict` invalida a lista em `leiturasPorUsuario`.[^servico-leitura]

Versionamento e cache atuam em responsabilidades complementares: a versão participa da verificação da gravação, enquanto as anotações de cache coordenam as cópias usadas nas consultas. Essa relação conecta o controle de concorrência ao ciclo de consulta e atualização do BearShelf.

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

[^leitura-versionada]: [Entidade Leitura](../raw/implementacao/acid-dd677c0/Leitura.java), revisão `dd677c0` do BearShelf.
[^servico-leitura]: [LeituraService](../raw/implementacao/acid-dd677c0/LeituraService.java), revisão `dd677c0`.
[^conflitos-http]: [TratadorDeErros](../raw/implementacao/acid-dd677c0/TratadorDeErros.java), revisão `dd677c0`.
[^servico-autor]: [AutorService](../raw/implementacao/acid-dd677c0/AutorService.java), revisão `dd677c0`.
[^servico-categoria]: [CategoriaService](../raw/implementacao/acid-dd677c0/CategoriaService.java), revisão `dd677c0`.
[^servico-livro]: [LivroService](../raw/implementacao/acid-dd677c0/LivroService.java), revisão `dd677c0`.
[^esquema-relacional]: [Esquema relacional](../raw/implementacao/acid-dd677c0/schema.sql), revisão `dd677c0`.
[^rota-leitura]: [LeituraController](../raw/implementacao/acid-dd677c0/LeituraController.java), revisão `dd677c0`.
[^jpa-version]: [Jakarta Persistence — Version](https://jakarta.ee/specifications/persistence/3.2/apidocs/jakarta.persistence/jakarta/persistence/Version.html).
[^spring-transacoes]: [Spring Framework — rollback de transações declarativas](https://docs.spring.io/spring-framework/reference/data-access/transaction/declarative/rolling-back.html).
[^jpa-flush]: [Spring Data JPA — JpaRepository](https://docs.spring.io/spring-data/jpa/reference/api/java/org/springframework/data/jpa/repository/JpaRepository.html).

[Índice](../index.md)
