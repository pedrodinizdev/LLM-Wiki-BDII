package com.BearShelf.projeto.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

import java.io.IOException;
import java.util.Set;

@Service
public class CapaService {

    private final S3Client s3Client;
    private final String bucket;

    public CapaService(S3Client s3Client, @Value("${storage.s3.bucket}") String bucket) {
        this.s3Client = s3Client;
        this.bucket = bucket;
    }

    //multipartfile é o que recebe arquivo da requisção
    public String salvarCapa(Integer livroId, MultipartFile arquivo) {
        validarArquivo(arquivo);
        String caminho = "livros/" + livroId + "/capa";

        //monta a objeto com dados da requisicao
        PutObjectRequest requisicao = PutObjectRequest.builder()
                .bucket(bucket)
                .key(caminho)
                .contentType(arquivo.getContentType())
                .build();

        try {
            s3Client.putObject(requisicao, RequestBody.fromBytes(arquivo.getBytes())
            );
        } catch (IOException erro) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "Não foi possível ler o arquivo da capa"
            );
        }

        return caminho;
    }

    private void validarArquivo(MultipartFile arquivo) {
        if (arquivo == null || arquivo.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "A imagem da capa é obrigatória"
            );
        }

        String tipo = arquivo.getContentType();
        Set<String> tiposPermitidos = Set.of(
                "image/jpeg",
                "image/png",
                "image/webp"
        );

        if (tipo == null || !tiposPermitidos.contains(tipo)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "A capa deve ser JPEG, PNG ou WebP"
            );
        }

        if (arquivo.getSize() > 5 * 1024 * 1024) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "A capa deve ter no máximo 5 MB"
            );
        }
    }
}