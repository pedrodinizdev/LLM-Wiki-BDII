# Fontes do acervo

## Enunciados e registros do projeto

O [registro dos enunciados do Classroom](../raw/atividades-classroom.txt) reúne os objetivos das nove atividades consultadas na turma de Banco de Dados II em 11 de dezembro de 2026. O [registro inicial dos laboratórios](../raw/atividades.txt) integra o acervo original.

A [modelagem do BearShelf no MongoDB](../raw/modelagem-bearshelf-mongodb.txt) registra a organização do banco `bearShelf` e os campos consultados no Data Explorer do Atlas. As sínteses usam esse modelo para relacionar catálogo, biblioteca e leituras.

## Materiais de aula e pesquisa

| Material | Autoria e conteúdo |
|---|---|
| [MongoDB](../raw/mongodb.pdf) | Hugo Feitosa de Figueirêdo; 24 páginas. Estrutura de documentos e critérios de incorporação e referência. |
| [Object Store](../raw/objectstore.pdf) | Hugo Feitosa de Figueirêdo; 32 páginas. Modelos de armazenamento, buckets, chaves e relação com o banco. |
| [ACID, BASE, CAP e PACELC](../raw/acid-base-cap-pacelc.pdf) | Hugo Feitosa de Figueirêdo; 131 páginas, incluindo etapas de animação. Transações, concorrência, replicação e consistência. |
| [Escalabilidade](../raw/escalabilidade.pptx) | Pedro Emanuel; 12 slides. Pesquisa sobre diagnóstico, otimização e estratégias de distribuição de bancos de dados. |

## Código do BearShelf

Os serviços abaixo preservam os fluxos de implementação do [BearShelf-Project](https://github.com/pedrodinizdev/BearShelf-Project) nas revisões indicadas.

| Arquivo preservado | Origem |
|---|---|
| [LeituraService.java](../raw/implementacao/LeituraService.java) | [46d0e277fc92c91d5ecd158c4b1e8304f4761229](https://github.com/pedrodinizdev/BearShelf-Project/blob/46d0e277fc92c91d5ecd158c4b1e8304f4761229/src/main/java/com/BearShelf/projeto/service/LeituraService.java) |
| [CapaService.java](../raw/implementacao/CapaService.java) | [30ba61846d88def29c9f161d0d4e8361fa0ae4ec](https://github.com/pedrodinizdev/BearShelf-Project/blob/30ba61846d88def29c9f161d0d4e8361fa0ae4ec/src/main/java/com/BearShelf/projeto/service/CapaService.java) |
| [LivroService.java](../raw/implementacao/LivroService.java) | [30ba61846d88def29c9f161d0d4e8361fa0ae4ec](https://github.com/pedrodinizdev/BearShelf-Project/blob/30ba61846d88def29c9f161d0d4e8361fa0ae4ec/src/main/java/com/BearShelf/projeto/service/LivroService.java) |
| [cache-expiracao.properties](../raw/implementacao/cache-expiracao.properties) | Trecho do [application.example.properties em 46d0e27](https://github.com/pedrodinizdev/BearShelf-Project/blob/46d0e277fc92c91d5ecd158c4b1e8304f4761229/src/main/resources/application.example.properties), com TTL de 60000 ms. |
| [rls.sql](../raw/implementacao/rls.sql) | Políticas de usuário e biblioteca associadas ao laboratório de controle de acesso. |
| [ativar-rls.sql](../raw/implementacao/ativar-rls.sql) | Consulta compartilhada `ativar_RLS_todas_tabelas`, no SQL Editor do projeto BearShelf no Supabase; oito instruções de ativação de RLS. Registro consultado em 11 de dezembro de 2026. |


## Transações e concorrência no BearShelf

A revisão [dd677c06fcf3dc1d2c3f28de6971e71767915572](https://github.com/pedrodinizdev/BearShelf-Project/commit/dd677c06fcf3dc1d2c3f28de6971e71767915572), da branch `dev`, reúne os serviços transacionais, a entidade de leitura versionada e o tratamento HTTP dos conflitos. As fontes dessa revisão estão preservadas em `raw/implementacao/acid-dd677c0/`.

| Arquivo preservado | Origem na revisão |
|---|---|
| [Leitura.java](../raw/implementacao/acid-dd677c0/Leitura.java) | [Fonte no BearShelf](https://github.com/pedrodinizdev/BearShelf-Project/blob/dd677c06fcf3dc1d2c3f28de6971e71767915572/src/main/java/com/BearShelf/projeto/entity/Leitura.java) |
| [TratadorDeErros.java](../raw/implementacao/acid-dd677c0/TratadorDeErros.java) | [Fonte no BearShelf](https://github.com/pedrodinizdev/BearShelf-Project/blob/dd677c06fcf3dc1d2c3f28de6971e71767915572/src/main/java/com/BearShelf/projeto/config/TratadorDeErros.java) |
| [LeituraService.java](../raw/implementacao/acid-dd677c0/LeituraService.java) | [Fonte no BearShelf](https://github.com/pedrodinizdev/BearShelf-Project/blob/dd677c06fcf3dc1d2c3f28de6971e71767915572/src/main/java/com/BearShelf/projeto/service/LeituraService.java) |
| [AutorService.java](../raw/implementacao/acid-dd677c0/AutorService.java) | [Fonte no BearShelf](https://github.com/pedrodinizdev/BearShelf-Project/blob/dd677c06fcf3dc1d2c3f28de6971e71767915572/src/main/java/com/BearShelf/projeto/service/AutorService.java) |
| [CategoriaService.java](../raw/implementacao/acid-dd677c0/CategoriaService.java) | [Fonte no BearShelf](https://github.com/pedrodinizdev/BearShelf-Project/blob/dd677c06fcf3dc1d2c3f28de6971e71767915572/src/main/java/com/BearShelf/projeto/service/CategoriaService.java) |
| [LivroService.java](../raw/implementacao/acid-dd677c0/LivroService.java) | [Fonte no BearShelf](https://github.com/pedrodinizdev/BearShelf-Project/blob/dd677c06fcf3dc1d2c3f28de6971e71767915572/src/main/java/com/BearShelf/projeto/service/LivroService.java) |
| [LeituraController.java](../raw/implementacao/acid-dd677c0/LeituraController.java) | [Fonte no BearShelf](https://github.com/pedrodinizdev/BearShelf-Project/blob/dd677c06fcf3dc1d2c3f28de6971e71767915572/src/main/java/com/BearShelf/projeto/controller/LeituraController.java) |
| [schema.sql](../raw/implementacao/acid-dd677c0/schema.sql) | [Fonte no BearShelf](https://github.com/pedrodinizdev/BearShelf-Project/blob/dd677c06fcf3dc1d2c3f28de6971e71767915572/database/schema.sql) |

## Referências de organização

A [proposta LLM Wiki](https://gist.github.com/karpathy/442a6bf555914893e9891c11519de94f), de Andrej Karpathy, orienta a relação entre fontes, sínteses e manutenção. O [Open Knowledge Format 0.3](https://github.com/open-knowledge-format/open-knowledge-format/blob/main/SPEC.md) define as convenções de Markdown, frontmatter e navegação utilizadas nas páginas.

[Índice temático](../index.md) · [Histórico](../log.md)
