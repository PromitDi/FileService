package com.secure.server;

import com.secure.StorageService;
import com.secure.fileservice.grpc.*;
import com.secure.service.FileService;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;

@GrpcService
public class FileGrpcServer extends FileQueryServiceGrpc.FileQueryServiceImplBase {

    private final FileService fileService;

    public FileGrpcServer(FileService fileService) {
        this.fileService = fileService;
    }

    @Override
    public void getAllFiles(GetAllFilesRequest request, StreamObserver<FileListResponse> responseObserver) {

    }

    @Override
    public void getDownloadUrl(GetDownloadUrlRequest request, StreamObserver<DownloadUrlResponse> responseObserver) {

    }
}
