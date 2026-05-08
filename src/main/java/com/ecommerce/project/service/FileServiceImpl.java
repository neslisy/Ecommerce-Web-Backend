package com.ecommerce.project.service;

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

        // mevcut / orjinal dosya adi
        String originalFileName = file.getOriginalFilename();

        // unique dosya adi olustur
        String randomId = UUID.randomUUID().toString();
        String fileName = randomId.concat(originalFileName.substring(originalFileName.lastIndexOf('.')));
        String filePath = path + File.separator + fileName;

        // path var mı kontrol et, yarat
        File folder = new File(path);
        if(!folder.exists())
            folder.mkdir();

        // sunucuya yukle
        Files.copy(file.getInputStream(), Paths.get(filePath));

        // dosya adini dondur
        return fileName;
    }
}
