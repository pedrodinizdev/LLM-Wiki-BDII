---
title: Row Level Security
description: Como as políticas de usuario e biblioteca vinculam o acesso ao leitor autenticado.
type: laboratorio
sources:
  - resource: ../raw/implementacao/ativar-rls.sql
  - resource: ../raw/implementacao/rls.sql
  - resource: ../raw/atividades-classroom.txt
---

# Row Level Security

Uma tabela pode reunir dados de várias pessoas. Row Level Security (RLS) permite que o PostgreSQL avalie uma política para cada linha, considerando a operação e o papel que executa a consulta. Uma política de SELECT usa a expressão `USING` para decidir quais linhas ficam visíveis. Em uma inserção, `WITH CHECK` verifica se a nova linha satisfaz a regra.

## Aplicação no BearShelf

O laboratório de 12 de agosto relaciona as políticas de acesso às regras de negócio do projeto. No BearShelf, o [script de ativação](../raw/implementacao/ativar-rls.sql) habilita RLS em `usuario`, `autor`, `categoria`, `livro`, `livro_autor`, `livro_categoria`, `biblioteca` e `leitura`. O [script de políticas](../raw/implementacao/rls.sql) define as sete regras de `usuario` e `biblioteca` descritas nesta página. A ativação e as políticas compõem etapas complementares do controle de acesso.

O projeto identifica cada leitor por `usuario.id_usuario`. O Supabase Auth identifica quem entrou por um UUID. Para ligar as duas identidades, a equipe acrescentou `usuario.auth_id`, uma chave estrangeira que referencia `auth.users(id)`. Uma atualização inicial vincula os cadastros existentes às contas do Supabase Auth pelo e-mail. O vínculo permite comparar o cadastro do leitor com o UUID da sessão, retornado por `auth.uid()`.

| Tabela e operação | Política | Regra |
|---|---|---|
| usuario · SELECT | Visualizando_usuarios | A sessão pode ler as linhas com seu próprio auth_id. |
| usuario · INSERT | adicionando_novos_usuario | A nova linha deve ter o auth_id da sessão. |
| usuario · UPDATE | atualizando_dados_usuario | A linha atual deve pertencer à sessão e continuar com esse auth_id após a edição. |
| usuario · DELETE | Deletando_do_banco | A sessão pode excluir suas próprias linhas. |
| biblioteca · SELECT | Ver minha biblioteca | Só entram na consulta os vínculos de biblioteca associados ao leitor da sessão. |
| biblioteca · INSERT | Adicionar livro a minha biblioteca | A inclusão deve apontar para um cadastro do leitor autenticado. |
| biblioteca · DELETE | Removendo livro da minha biblioteca | A exclusão depende do mesmo vínculo de titularidade. |

Todas as sete políticas se destinam ao papel `authenticated`. Em biblioteca, o predicado `EXISTS` procura em usuario uma linha que satisfaça duas condições ao mesmo tempo: seu id_usuario coincide com o da linha da biblioteca e seu auth_id coincide com auth.uid(). Isso protege o vínculo pessoal com o livro. A exclusão desse vínculo é diferente da exclusão do livro no catálogo.

Por exemplo, quando Ana abre sua biblioteca, a política seleciona os vínculos associados ao cadastro dela. Bruno pode ter o mesmo livro em sua coleção e manter um vínculo próprio.

## Identidade e operações

O papel `authenticated` representa as requisições autenticadas do Supabase. `auth.uid()` fornece a identidade que as expressões comparam ao campo `auth_id`. Na biblioteca, as políticas correspondem às operações de listar, adicionar e remover livros da coleção pessoal.

RLS considera o papel que executa a consulta. Conexões administrativas, proprietários das tabelas e papéis com `BYPASSRLS` têm regras próprias de avaliação. Por isso, a identidade da sessão e o papel da conexão fazem parte do desenho de autorização, conforme as referências do PostgreSQL e do Supabase.

## Referências

- [Ativação de RLS nas tabelas do BearShelf](../raw/implementacao/ativar-rls.sql).
- [Políticas de usuário e biblioteca](../raw/implementacao/rls.sql).
- [Enunciado de Row Level Security](../raw/atividades-classroom.txt).
- [Supabase — Row Level Security](https://supabase.com/docs/guides/database/postgres/row-level-security). Aplicação de políticas a tabelas acessadas por usuários autenticados.
- [PostgreSQL — Row Security Policies](https://www.postgresql.org/docs/current/ddl-rowsecurity.html). Ativação de RLS e avaliação das políticas por linha.
- [PostgreSQL — CREATE POLICY](https://www.postgresql.org/docs/current/sql-createpolicy.html). Definição de papéis, operações e expressões USING e WITH CHECK.
- [PostgREST — Authentication](https://docs.postgrest.org/en/stable/references/auth.html). Autenticação da requisição e papel usado para executar a operação no banco.
- [Supabase](https://supabase.com/). Plataforma utilizada no laboratório.

[Cache de leituras](cache-aside.md)

[Índice](../index.md)
