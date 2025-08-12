package com.chs.rxhms.global.service;

import com.chs.rxhms.global.dto.FileMasterDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

import java.io.IOException;
import java.nio.file.Files;
import java.util.UUID;

@Service
public class FileMasterService {

    private final S3Client s3Client;

    @Value("${aws.s3BucketRootName}")
    private String bucketName;

    @Value("${aws.url}")
    private String s3BaseUrl; // https://rxhms-dev.s3.ap-south-1.amazonaws.com

    public FileMasterService(S3Client s3Client) {
        this.s3Client = s3Client;
    }

    public FileMasterDTO create(MultipartFile file, FileMasterDTO dto) {
        try {
            String uniqueFileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
            String fullPath = dto.getDirectoryName() + "/" + uniqueFileName;

            PutObjectRequest putObjectRequest = PutObjectRequest.builder()
                    .bucket(bucketName)
                    .key(fullPath)
                    .contentType(file.getContentType())
                    .build();

            s3Client.putObject(putObjectRequest, software.amazon.awssdk.core.sync.RequestBody.fromBytes(file.getBytes()));

            String fileUrl = s3BaseUrl + "/" + fullPath;
            dto.setFileUrl(fileUrl);
            return dto;

        } catch (IOException e) {
            throw new RuntimeException("Failed to upload file to S3", e);
        }
    }
}
