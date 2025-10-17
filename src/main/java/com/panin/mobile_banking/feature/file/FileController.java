package com.panin.mobile_banking.feature.file;
import java.io.IOException;
import java.util.List;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.panin.mobile_banking.feature.file.dto.FileRespone;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@Slf4j
@RequiredArgsConstructor
@RequestMapping("/api/v1/files")
public class FileController {

    private final FileService fileService;

    @PostMapping
    FileRespone upload(@RequestPart MultipartFile file) throws IOException{
        return fileService.upload(file);
    }

    @PostMapping("/multiple")
    List<FileRespone> uploadMultiple(@RequestPart List<MultipartFile> files) throws IOException{
        return fileService.uploadMultiple(files);
    }
}
