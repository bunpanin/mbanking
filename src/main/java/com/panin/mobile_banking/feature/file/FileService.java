package com.panin.mobile_banking.feature.file;

import java.io.IOException;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.panin.mobile_banking.feature.file.dto.FileRespone;

public interface FileService {

    FileRespone upload(MultipartFile file) throws IOException;
    List<FileRespone> uploadMultiple(List<MultipartFile> files) throws IOException;
}
