package com.secure.service;

import com.secure.client.FileGrpcClient;
import com.secure.dto.FileRequestDto;
import com.secure.dto.FileResponseDto;
import com.secure.fileservice.grpc.FileMetadataResponse;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.List;
import java.util.UUID;

@Service
public class ApiGatewayService {

    private final FileGrpcClient fileGrpcClient;

    public ApiGatewayService(FileGrpcClient fileGrpcClient) {
        this.fileGrpcClient = fileGrpcClient;
    }

    public String getFileId(UUID fileId ){

         return fileGrpcClient.getDownloadUrl(
                    "TestUser",
                    fileId
                );

    }

    public List<FileResponseDto> getAll(){

        return convertGrpcToResponceDto(
                fileGrpcClient.getAllFiles( "TestUser", 0L, 0L )
        );
    }

    public List<FileResponseDto> convertGrpcToResponceDto(List<FileMetadataResponse> protoList){
        if (protoList == null || protoList.isEmpty()){
            return List.of();
        }

        return protoList
                .stream()
                .map(
                        proto -> new FileResponseDto(
                                UUID.fromString(proto.getId()),
                                proto.getFileName(),
                                proto.getContentType(),
                                proto.getSizeBytes(),
                                LocalDate.ofInstant(
                                        Instant.ofEpochSecond(
                                                proto.getCreatedAt().getSeconds(),
                                                proto.getCreatedAt().getNanos()
                                        ),
                                        ZoneOffset.UTC )
                        )
                )
                .toList();
    }
}
