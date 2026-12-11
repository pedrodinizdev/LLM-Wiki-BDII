/*
Aqui primeiramente adicionei uma nova coluna para conseguir usar a coluna interna do supabase
Assim, poderei pegar o uuid fornecido pelo sistema e usar no RLS
*/

alter table usuario
add column auth_id uuid REFERENCES auth.users(id);

Alter table "usuario" enable row level security;

/*Criação de políticas de usuários*/

/*Lendo dados da tabela usuário*/
create policy "Visualizando_usuarios"
on usuario for select to authenticated
using ( (auth.uid()) = auth_id );

/*Apagando dados de banco (Usuario)*/
create policy "Deletando_do_banco"
on usuario for delete to authenticated
using ((auth.uid()) = auth_id);

/*Inserindo novos usuários*/
create policy "adicionando_novos_usuario"
on usuario for insert to authenticated
with check((auth.uid()) = auth_id);

/*Atualizando os dados*/
create policy "atualizando_dados_usuario"
on usuario for update to authenticated
using ((auth.uid()) = auth_id)
with check((auth.uid()) = auth_id);

/*Adicionando os usuários existentes ao RLS  (OBS: EXECUTAR APENAS UMA VEZ)*/
UPDATE public.usuario AS u
SET auth_id = a.id
FROM auth.users AS a
WHERE u.email = a.email;

/* A tabela biblioteca registra quais livros foram adicionados
na biblioteca pessoal de usuário. Usa o auth.uid()
do Supabase e compara com o auth_id da tabela usuario
*/

CREATE POLICY "Ver minha biblioteca"
ON biblioteca
FOR SELECT
TO authenticated
USING (
  EXISTS (
    SELECT 1
    FROM usuario u
    WHERE u.id_usuario = biblioteca.id_usuario
      AND u.auth_id = auth.uid()
  )
);

/*
Permite que o usuário adicione livros somente
à sua própria biblioteca. WITH CHECK verifica os dados que estão sendo
inseridos antes */

CREATE POLICY "Adicionar livro a minha biblioteca"
ON biblioteca
FOR INSERT
TO authenticated
WITH CHECK (
  EXISTS (
    SELECT 1
    FROM usuario u
    WHERE u.id_usuario = biblioteca.id_usuario
      AND u.auth_id = auth.uid()
  )
);

/*
usuário remove somente os livros
que pertencem à sua própria biblioteca
*/

CREATE POLICY "Removendo livro da minha biblioteca"
ON biblioteca
FOR DELETE
TO authenticated
USING (
  EXISTS (
    SELECT 1
    FROM usuario u
    WHERE u.id_usuario = biblioteca.id_usuario
      AND u.auth_id = auth.uid()
  )
);
