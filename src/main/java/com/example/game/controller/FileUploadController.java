package com.example.game.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.game.service.FileUploadService;

import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/upload")
@CrossOrigin(origins = "http://127.0.0.1:5500", allowCredentials = "true")
public class FileUploadController {
    private FileUploadService fileUploadService;

    @PostMapping
    public ResponseEntity<String> uploadZip(@RequestParam("file") MultipartFile file) {
        String indexPath = fileUploadService.uploadZip(file);
        return ResponseEntity.ok(indexPath);
    }
}
