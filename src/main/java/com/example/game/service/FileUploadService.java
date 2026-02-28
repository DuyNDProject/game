package com.example.game.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class FileUploadService {
    private static Path UPLOAD_DIR = Paths.get(System.getProperty("user.dir"), "uploads");

    public String uploadZip(MultipartFile file) {
        if (file.isEmpty()) {
            throw new RuntimeException("Empty file");
        }

        if (!file.getOriginalFilename().endsWith(".zip")) {
            throw new RuntimeException("Only allow upload zip file");
        }

        Path indexPath = null;

        try {
            if (!Files.exists(UPLOAD_DIR)) {
                Files.createDirectories(UPLOAD_DIR);
            }

            try (ZipInputStream zis = new ZipInputStream(file.getInputStream())) {
                ZipEntry entry;
                while ((entry = zis.getNextEntry()) != null) {

                    Path filePath = Paths.get(UPLOAD_DIR.toString(), entry.getName());

                    if (!filePath.startsWith(UPLOAD_DIR)) {
                        throw new RuntimeException("Invalid zip entry");
                    }

                    if (!entry.isDirectory()) {
                        Files.createDirectories(filePath.getParent());
                        Files.copy(zis, filePath, StandardCopyOption.REPLACE_EXISTING);

                        if (filePath.getFileName().toString().equalsIgnoreCase("index.html")) {
                            indexPath = UPLOAD_DIR.relativize(filePath);
                        }
                    }

                    zis.closeEntry();
                }
            }

            if (indexPath == null) {
                throw new RuntimeException("index.html not found in zip");
            }

            return indexPath.toString();
        } catch (IOException e) {
            throw new RuntimeException("File uploaded false", e);
        }
    }
}