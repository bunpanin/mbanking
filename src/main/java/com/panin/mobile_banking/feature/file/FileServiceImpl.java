package com.panin.mobile_banking.feature.file;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import com.panin.mobile_banking.feature.file.dto.FileRespone;
import com.panin.mobile_banking.util.FileUtil;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class FileServiceImpl implements FileService{
    
    @Value("${file-server-server-path}")
    private String serverPath;

    @Value("${file-server-base-uri}")
    private String baseUri;

    @Override
    public FileRespone upload(MultipartFile file) throws IOException{

        String newName = FileUtil.generateFileName(file.getOriginalFilename());
        String extention = FileUtil.extractExtention(file.getOriginalFilename());

        Path path = Path.of( serverPath + newName);

        Files.copy(file.getInputStream(), path);
        return FileRespone.builder()
            .name(newName)
            .size(file.getSize())
            .contentType(file.getContentType())
            .extension(extention)
            .uri(baseUri + newName)
        .build();
    }

    @Override
    public List<FileRespone> uploadMultiple(List<MultipartFile> files) throws IOException {

        List<FileRespone> respones = new ArrayList<>();
        for(MultipartFile file : files){
            respones.add(upload(file));
        }
        return respones; 
    }
    
}
