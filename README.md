# LLM Wiki — Banco de Dados II

Base de conhecimento dos laboratórios de Banco de Dados II do curso de Análise e Desenvolvimento de Sistemas do IFPB Campus Esperança. A wiki conecta os conceitos da disciplina às decisões de dados do [BearShelf](https://github.com/pedrodinizdev/BearShelf-Project).

**[Explorar o índice](index.md)** · **[Conhecer o BearShelf](wiki/bearshelf.md)**

## Temas

- [Modelagem MongoDB](wiki/mongodb.md): catálogo, documentos do leitor, incorporação e referências.
- [Row Level Security](wiki/rls.md): identidade da sessão e políticas da biblioteca pessoal.
- [Escalabilidade](wiki/escalabilidade.md): diagnóstico e estratégias para o crescimento da carga.
- [Cache-aside](wiki/cache-aside.md): consultas de progresso com Redis e Spring.
- [Object Store](wiki/object-store.md): capas em buckets e chaves no cadastro dos livros.
- [Transações e consistência](wiki/acid-base-cap-pacelc.md): ACID, bloqueio otimista, BASE, CAP e PACELC.

## Organização da LLM Wiki

A organização segue a [ideia de LLM Wiki de Andrej Karpathy](https://gist.github.com/karpathy/442a6bf555914893e9891c11519de94f): preservar as fontes e construir uma síntese permanente, interligada e atualizada por um agente LLM. O [Open Knowledge Format 0.3](https://github.com/open-knowledge-format/open-knowledge-format/blob/main/SPEC.md) orienta a estrutura em Markdown e os metadados YAML.

| Caminho | Conteúdo |
|---|---|
| [index.md](index.md) | Entrada para os temas e metadados do acervo. |
| [wiki/](wiki/) | Conceitos, aplicações e relações entre os laboratórios. |
| [raw/](raw/) | Enunciados, aulas, registros de modelagem e referências de código. |
| [AGENTS.md](AGENTS.md) | Fluxos de ingestão, consulta e manutenção. |
| [log.md](log.md) | Histórico de incorporação e atualização do conhecimento. |
| [Fontes do acervo](docs/origens.md) | Autoria, materiais e revisões de implementação. |

## Consulta e atualização

Comece pelo índice ou pela visão geral do BearShelf. Cada página relaciona conceitos, exemplos e fontes. Para adicionar conhecimento, preserve o material em `raw/`, siga as instruções de `AGENTS.md`, atualize as páginas relacionadas e registre a incorporação no histórico.

Os materiais de aula são do professor Hugo Feitosa de Figueirêdo. A pesquisa de escalabilidade foi preparada por Pedro Emanuel, Lauro Gabriel e Ebert Criswel. Os serviços Java preservam referências do projeto BearShelf para consulta dos fluxos de cache e armazenamento de capas.
