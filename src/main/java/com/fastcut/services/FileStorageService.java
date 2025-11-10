package com.fastcut.services;

import com.fastcut.exceptions.BusinessRuleException;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

@Service
public class FileStorageService {

    private final Path baseUploadDir = Paths.get(System.getProperty("user.dir"), "uploads");

    public String saveServicoImage(UUID servicoId, MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new BusinessRuleException("Arquivo de imagem é obrigatório");
        }

        String contentType = file.getContentType();
        if (contentType == null || !contentType.toLowerCase().startsWith("image/")) {
            throw new BusinessRuleException("Arquivo deve ser uma imagem válida");
        }

        try {
            Path dir = baseUploadDir.resolve(Paths.get("servicos", servicoId.toString()));
            Files.createDirectories(dir);

            String original = file.getOriginalFilename();
            String safeName = (original == null ? "imagem" : original).replaceAll("[^a-zA-Z0-9._-]", "_");
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmssSSS"));
            String filename = timestamp + "_" + safeName;

            Path target = dir.resolve(filename);
            file.transferTo(target.toFile());

            // URL pública mapeada pelo ResourceHandler em /uploads/**
            String publicUrl = "/uploads/servicos/" + servicoId + "/" + filename;
            return publicUrl;
        } catch (IOException e) {
            throw new BusinessRuleException("Falha ao salvar imagem: " + e.getMessage());
        }
    }

    public String saveBarbeariaImage(UUID barbeariaId, MultipartFile file) {
        return saveImageInCategory("barbearias", barbeariaId, file);
    }

    public String saveBarbeiroImage(UUID barbeiroId, MultipartFile file) {
        return saveImageInCategory("barbeiros", barbeiroId, file);
    }

    public String saveUsuarioProfileImage(UUID usuarioId, MultipartFile file) {
        return saveImageInCategory("usuarios", usuarioId, file);
    }

    private String saveImageInCategory(String category, UUID entityId, MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new BusinessRuleException("Arquivo de imagem é obrigatório");
        }

        String contentType = file.getContentType();
        if (contentType == null || !contentType.toLowerCase().startsWith("image/")) {
            throw new BusinessRuleException("Arquivo deve ser uma imagem válida");
        }

        try {
            Path dir = baseUploadDir.resolve(Paths.get(category, entityId.toString()));
            Files.createDirectories(dir);

            String original = file.getOriginalFilename();
            String safeName = (original == null ? "imagem" : original).replaceAll("[^a-zA-Z0-9._-]", "_");
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmssSSS"));
            String filename = timestamp + "_" + safeName;

            Path target = dir.resolve(filename);
            file.transferTo(target.toFile());

            return "/uploads/" + category + "/" + entityId + "/" + filename;
        } catch (IOException e) {
            throw new BusinessRuleException("Falha ao salvar imagem: " + e.getMessage());
        }
    }

    /**
     * Deleta um arquivo físico baseado na URL pública
     * @param publicUrl URL pública do arquivo (ex: /uploads/barbearias/uuid/arquivo.jpg)
     */
    public void deleteFile(String publicUrl) {
        if (publicUrl == null || publicUrl.isEmpty()) {
            return; // Não há arquivo para deletar
        }

        try {
            String relativePath = null;

            // Caso 1: URL relativa começando com /uploads/
            if (publicUrl.startsWith("/uploads/")) {
                relativePath = publicUrl.substring("/uploads/".length());
            }
            // Caso 2: URL absoluta (http/https). Extraímos somente o path
            else if (publicUrl.startsWith("http://") || publicUrl.startsWith("https://")) {
                try {
                    URI uri = URI.create(publicUrl);
                    String path = uri.getPath();
                    if (path != null && path.startsWith("/uploads/")) {
                        relativePath = path.substring("/uploads/".length());
                    } else {
                        // URL externa sem mapeamento local: ignorar deleção física
                        return;
                    }
                } catch (Exception ex) {
                    // URL inválida: não tentamos deletar
                    return;
                }
            }
            // Caso 3: string já é um caminho relativo
            else {
                relativePath = publicUrl;
            }

            if (relativePath == null || relativePath.isBlank()) {
                return;
            }

            Path filePath = baseUploadDir.resolve(Paths.get(relativePath));

            Files.deleteIfExists(filePath);
        } catch (Exception e) {
            // Captura IOException e InvalidPathException (entre outras)
            System.err.println("Erro ao deletar arquivo físico: " + e.getMessage());
        }
    }
}