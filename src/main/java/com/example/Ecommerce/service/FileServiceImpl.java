package com.example.Ecommerce.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.UUID;

@Service
public class FileServiceImpl implements FileService{
    @Override
    public String uploadImage(String path, MultipartFile file) throws IOException {

        // Original file name
        String originalFileName = file.getOriginalFilename();

        // Generate unique file name
        String randomId = UUID.randomUUID().toString();

        String fileName = randomId.concat(
                originalFileName.substring(originalFileName.lastIndexOf("."))
        );

        // Create folder if it doesn't exist
        File folder = new File(path);

        if (!folder.exists()) {
            folder.mkdir();
        }

        // Complete file path
        String filePath = path + File.separator + fileName;

        // Save file
        Files.copy(
                file.getInputStream(),
                Paths.get(filePath)
        );

        return fileName;
    }
}
