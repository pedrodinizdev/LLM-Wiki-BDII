---
title: Object Store no projeto
description: Como a API envia a capa ao bucket e grava a chave no cadastro do livro.
type: laboratorio
sources:
  - resource: ../raw/objectstore.pdf
  - resource: ../raw/implementacao/CapaService.java
  - resource: ../raw/implementacao/LivroService.java
  - resource: ../raw/atividades-classroom.txt
---

# Object Store no projeto

**Laboratório de 26 de outubro.** O enunciado pede adicionar um Object Store ao projeto e usar S3 para a comunicação. O professor sugeriu o serviço de armazenamento do Supabase.

O armazenamento de objetos organiza arquivos em um bucket. Cada objeto recebe uma chave que permite localizá-lo. No BearShelf, a imagem da capa é enviada ao bucket configurado para capas, definido pela propriedade `storage.s3.bucket`, e o PostgreSQL mantém a chave em `livro.caminho_capa`. A API compatível com S3 é a interface usada pelo cliente para enviar o objeto ao serviço do Supabase.

## Caminho de uma capa

1. A API recebe o arquivo correspondente ao livro.
2. O `LivroService` procura o cadastro e chama o `CapaService`.
3. O `CapaService` monta um pedido com bucket e chave e envia o conteúdo usando `putObject`.
4. O serviço devolve a chave. O `LivroService` associa essa chave ao livro e salva o cadastro.

## Como a aula fundamenta a escolha

O material de Hugo Feitosa de Figueirêdo, *Object store: onde os sistemas guardam seus arquivos*, compara três destinos para uma imagem (p. 5–9). Armazenar os bytes no PostgreSQL permite que arquivo e cadastro participem da mesma transação, mas aumenta o volume dos backups. Uma pasta local é simples para uma instância da API, porém outra instância pode não enxergar a imagem. Um bucket compartilhado permite que ambas localizem a capa pela mesma chave. No BearShelf, isso também significa que um upload bem-sucedido e a gravação da chave são duas operações distintas. As páginas 28–29 tratam dessa separação entre sistemas e apresentam estratégias como estados de processamento, filas de exclusão e reconciliação. A relação entre essas operações e o conceito de atomicidade é discutida em [transações e consistência](acid-base-cap-pacelc.md).

[Como essa escolha se relaciona à escalabilidade](escalabilidade.md)

## Referências

[Material de aula](../raw/objectstore.pdf), [serviço de capas](../raw/implementacao/CapaService.java) e [serviço de livros](../raw/implementacao/LivroService.java), ambos da revisão `30ba618` do BearShelf, conforme o [registro de origens](../docs/origens.md).

[Enunciado do laboratório da disciplina](../raw/atividades.txt)

[Índice](../index.md)
